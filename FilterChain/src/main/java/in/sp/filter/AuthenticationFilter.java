package in.sp.filter;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
@Order(1)
public class AuthenticationFilter implements Filter {

	private static final Logger logger = LoggerFactory.getLogger(AuthenticationFilter.class);

	private static final String AUTH_KEY_HEADER = "X-Auth-Key";
	private static final String SECRET_KEY_HEADER = "X-Secret-Key";

	@Value("${app.auth.key}")
	private String expectedAuthKey;

	@Value("${app.secret.key}")
	private String expectedSecretKey;

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest httpRequest = (HttpServletRequest) request;
		HttpServletResponse httpResponse = (HttpServletResponse) response;

		logger.info("AuthenticationFilter -> Validating request for: {}", httpRequest.getRequestURI());

		String authKey = httpRequest.getHeader(AUTH_KEY_HEADER);
		String secretKey = httpRequest.getHeader(SECRET_KEY_HEADER);

		if (authKey == null || !authKey.equals(expectedAuthKey)) {
			logger.warn("Authentication failed: Invalid or missing {}", AUTH_KEY_HEADER);
			sendUnauthorized(httpResponse, "Invalid or missing Authentication Key");
			return;
		}

		if (secretKey == null || !secretKey.equals(expectedSecretKey)) {
			logger.warn("Authentication failed: Invalid or missing {}", SECRET_KEY_HEADER);
			sendUnauthorized(httpResponse, "Invalid or missing Secret Key");
			return;
		}

		logger.info("AuthenticationFilter -> Authentication successful");
		chain.doFilter(request, response);
	}

	private void sendUnauthorized(HttpServletResponse response, String message) throws IOException {
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json");
		response.getWriter().write("{\"error\": \"" + message + "\"}");
	}

}

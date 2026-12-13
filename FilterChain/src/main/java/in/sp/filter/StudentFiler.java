package in.sp.filter;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
@Order(2)
public class StudentFiler implements Filter {

	private static final Logger logger = LoggerFactory.getLogger(StudentFiler.class);

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest httpServletRequest = (HttpServletRequest) request;
		HttpServletResponse httpServletResponse = (HttpServletResponse) response;

		long startTime = System.currentTimeMillis();
		String method = httpServletRequest.getMethod();
		String url = httpServletRequest.getRequestURL().toString();
		logger.info("Incoming Request -> Method: {}, URL: {}", method, url);

		try {
			chain.doFilter(request, response);
		} finally {
			long totalTime = System.currentTimeMillis() - startTime;
			logger.info("Outgoing Response -> Method: {}, URL: {}, Status: {}, Total Time: {} ms",
					method, url, httpServletResponse.getStatus(), totalTime);
		}

	}

}

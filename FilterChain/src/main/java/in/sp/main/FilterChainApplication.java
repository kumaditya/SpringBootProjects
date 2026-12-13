package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "in.sp")
public class FilterChainApplication {

	public static void main(String[] args) {
		SpringApplication.run(FilterChainApplication.class, args);
	}

}

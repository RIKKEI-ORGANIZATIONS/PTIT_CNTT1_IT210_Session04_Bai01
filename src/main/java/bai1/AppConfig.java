package bai1;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebMvc   // 🔥 BẮT BUỘC
@ComponentScan(basePackages = "bai1")
public class AppConfig {
}
package vn.iostar.springsecurity.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcJspConfig implements WebMvcConfigurer {
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/jsp").setViewName("jsp-index");
        registry.addViewController("/jsp-login").setViewName("jsp-login");
        registry.addViewController("/admin/jsp").setViewName("jsp-admin");
    }
}

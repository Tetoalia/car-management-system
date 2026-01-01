package com.carmanagement.config;

import com.carmanagement.servlet.FuelStatsServlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServletConfig {

    @Bean
    public ServletRegistrationBean<FuelStatsServlet> fuelStatsServletRegistration(FuelStatsServlet servlet) {
        return new ServletRegistrationBean<>(servlet, "/servlet/fuel-stats");
    }
}
package project.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * WebConfig
 */
@Configuration
@ComponentScan(basePackages = {
        "project.controller"
})
public class WebConfig {

}


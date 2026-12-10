package com.fic.framework.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Root context：Service / Repository 等非 Web 層元件。
 */
@Configuration
@ComponentScan(basePackages = "com.fic.framework.service")
public class RootConfig {
}

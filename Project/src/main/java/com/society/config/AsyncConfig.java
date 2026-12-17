package com.society.config;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// CONCEPT: Asynchronous task configuration - provides a managed executor for background work.
@Configuration
public class AsyncConfig {

	// CONCEPT: Executor service bean - creates a fixed-size pool and shuts it down with the application context.
	@Bean(destroyMethod = "shutdown")
	public ExecutorService executorService() {
		return Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
	}
}

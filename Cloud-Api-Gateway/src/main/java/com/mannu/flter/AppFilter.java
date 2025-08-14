package com.mannu.flter;

import java.util.List;
import java.util.Set;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class AppFilter implements GlobalFilter {

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		System.out.println("AppFilter.filter() called..");
		ServerHttpRequest request = exchange.getRequest();
		
		HttpHeaders headers = request.getHeaders();
		Set<String> keySet = headers.keySet();
		
		if(!keySet.contains("headers")) {
			throw new RuntimeException("Invalid request...");
		}
		List<String> list = headers.get("headers");
		if(!list.get(0).equals("manish@1997"))
			throw new RuntimeException("Invalid token");
		
		keySet.forEach(key->{
			List<String> values = headers.get(key);
			System.out.println(key);
			System.out.println(values);
			System.out.println("=================================");
		});
		
		return chain.filter(exchange);
	}

}

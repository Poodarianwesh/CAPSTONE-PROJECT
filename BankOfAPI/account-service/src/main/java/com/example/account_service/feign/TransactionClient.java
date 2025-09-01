package com.example.account_service.feign;


import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.account_service.dto.TransactionDTO;

@FeignClient(
	    name = "transaction-service",
	    url = "http://localhost:3333/api/transfers",
	    configuration = com.example.account_service.config.FeignConfig.class
	)
public interface TransactionClient {
	
	 @GetMapping("/account/{accountId}")
	    List<TransactionDTO> getTransactionsByAccountId(@PathVariable("accountId") Long accountId);
	}
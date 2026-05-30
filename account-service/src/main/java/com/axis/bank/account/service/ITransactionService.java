package com.axis.bank.account.service;

import java.util.List;

import com.axis.bank.account.dto.TransactionDto;

public interface ITransactionService {


	String deposit(String accountNumber, double amount);

	String withdraw(String accountNumber, double amount);

	List<TransactionDto> getTransactionsByAccount(String accountNumber);


}

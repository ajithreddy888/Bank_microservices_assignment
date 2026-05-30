package com.axis.bank.account.mapper;

import com.axis.bank.account.dto.AccountDto;
import com.axis.bank.account.entity.Account;

public class AccountMapper {

	public static AccountDto toDto(Account acc) {

	    AccountDto dto = new AccountDto();

	    dto.setAccountId(acc.getAccountId());
	    dto.setAccountNumber(acc.getAccountNumber());
	    dto.setAccountType(acc.getAccountType());
	    dto.setBalance(acc.getBalance());
	    dto.setBranchName(acc.getBranchName());

	    dto.setCustomerId(acc.getCustomerId()); 

	    return dto;
	}

	public static Account toEntity(AccountDto dto) {
	   
		Account acc = new Account();
	    
	    acc.setCustomerId(dto.getCustomerId());
	   
	    acc.setAccountType(dto.getAccountType());
	    acc.setBalance(dto.getBalance());
	    acc.setBranchName(dto.getBranchName());
	    
	    acc.setStatus("ACTIVE");
	    
	    return acc;
	}
}

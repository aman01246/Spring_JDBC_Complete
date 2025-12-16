package com.bank_account.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.bank_account.module.Bank_Account;

public class BankRowMapper implements RowMapper<Bank_Account> {

	@Override
	public Bank_Account mapRow(ResultSet rs, int rowNum) throws SQLException {
		return new Bank_Account(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDouble(5));
	}

}

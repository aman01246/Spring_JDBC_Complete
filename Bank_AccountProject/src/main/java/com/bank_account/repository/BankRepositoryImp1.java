package com.bank_account.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.bank_account.module.Bank_Account;

@Repository
public class BankRepositoryImp1 implements BankRepository {

	private NamedParameterJdbcTemplate jdbcTemplate;

	public BankRepositoryImp1(NamedParameterJdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public int save(Bank_Account account) {
		String query = """
				INSERT INTO bank_account
				(accountNo,name,accountType,phone,balance)
				VALUES(:accNo,:name,:type,:phone,:balance)
				""";
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("accNo", account.getAccountNo());
		paramMap.put("name", account.getName());
		paramMap.put("type", account.getAccountType());
		paramMap.put("phone", account.getPhone());
		paramMap.put("balance", account.getBalance());
		return jdbcTemplate.update(query, paramMap);
	}

	@Override
	public int update(String accountNo, double amount) {
		String query = "UPDATE bank_account set balance = balance + :balance where accountNo = :accNo";
		Map<String, Object> map = Map.of("balance", amount, "accNo", accountNo);
		return jdbcTemplate.update(query, map);
	}

	@Override
	public int delete(String accountNo) {
		String query = "DELETE FROM bank_account where accountNo = :accNo";
		Map<String, Object> map = Map.of("accNo", accountNo);
		return jdbcTemplate.update(query, map);
	}

	@Override
	public Bank_Account viewAccById(String accountNo) {
		String query = """
				SELECT accountNo,name,accountType,phone,balance FROM bank_account
				WHERE accountno = :accNo
				""";
		Map<String, Object> map = Map.of("accNo", accountNo);
		return jdbcTemplate.queryForObject(query, map, new BankRowMapper());
	}

	@Override
	public List<Bank_Account> viewAll() {
		String query = "SELECT * FROM bank_account";

		return jdbcTemplate.query(query, new BankRowMapper());
	}

	@Override
	@Transactional
	public void transferAmount(String senderAcc, String recieverAcc, double amount) {
		String senderSQL = "SELECT * FROM bank_account WHERE accountNo = :accNo";
		String recieverSQL = "SELECT * FROM bank_account WHERE accountNo = :accNo";
		Bank_Account sender = jdbcTemplate.queryForObject(senderSQL, Map.of("accNo", senderAcc), new BankRowMapper());
		jdbcTemplate.queryForObject(recieverSQL, Map.of("accNo", recieverAcc), new BankRowMapper());

		if (sender.getBalance() < amount) {
			throw new RuntimeException("INSUFFICIENT_AMOUNT");
		}

		jdbcTemplate.update("UPDATE bank_account SET balance = balance - :amt WHERE accountNo = :accNo ",
				Map.of("amt", amount, "accNo", senderAcc));
		jdbcTemplate.update("UPDATE bank_account SET balance = balance + :amt WHERE accountNo = :accNo",
				Map.of("amt", amount, "accNo", recieverAcc));

	}

}

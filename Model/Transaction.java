package com.aurionpro.Model;

import java.sql.Timestamp;

public class Transaction {
	private int transactionId;
	private int userId;
	private Integer recipientId; // nullable for deposits/withdrawals
	private String type; // CREDIT, DEBIT, TRANSFER
	private double amount;
	private String transactionNote;
	private Timestamp timestamp;

	// Full constructor
	public Transaction(int transactionId, int userId, Integer recipientId, String type, double amount,
			String transactionNote, Timestamp timestamp) {
		this.transactionId = transactionId;
		this.userId = userId;
		this.recipientId = recipientId;
		this.type = type;
		this.amount = amount;
		this.transactionNote = transactionNote;
		this.timestamp = timestamp;
	}

	// Empty constructor
	public Transaction() {
	}

	// Getters and Setters
	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public Integer getRecipientId() {
		return recipientId;
	}

	public void setRecipientId(Integer recipientId) {
		this.recipientId = recipientId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getTransactionNote() {
		return transactionNote;
	}

	public void setTransactionNote(String transactionNote) {
		this.transactionNote = transactionNote;
	}

	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
}

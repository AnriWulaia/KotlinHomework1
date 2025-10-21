package com.example.davaleba

open class Account(
    val accountNumber: String,
    var ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $amount to account $accountNumber. New balance: $balance")
        } else {
            println("Invalid deposit amount.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrew $amount from account $accountNumber. New balance: $balance")
        } else {
            println("Withdrawal failed")
        }
    }

    fun printInfo() {
        println("Account Number: $accountNumber, Owner: $ownerName, Balance: $balance")
    }
}


class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Withdrawal limit exceeded.")
            return
        }
        super.withdraw(amount)
    }
}

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    private val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            println("Withdrawing total $totalAmount with fee $transactionFee")
            super.withdraw(totalAmount)
        } else {
            println("Withdrawal failed:not enough balance.")
        }
    }
}

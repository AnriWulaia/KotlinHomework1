package com.example.davaleba

fun main() {
    val acc1 = SavingsAccount("S101", "giorgi")
    val acc2 = VIPAccount("V202", "mariami")

    println("Test")
    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    println("VIP")
    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()

    println("Polymorphism")
    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    }
}

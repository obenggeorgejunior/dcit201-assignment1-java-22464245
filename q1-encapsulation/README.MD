# Question 1: Encapsulation – MoMo Wallet

## 1. Introduction

This program demonstrates the OOP principle of encapsulation in Java by implementing a Mobile Money Wallet system called `MoMoWallet`.

Encapsulation is the process of combining data and methods into a single class while restricting direct access to the data using access modifiers such as `private`.

## 2. Implementation

The `MoMoWallet` class contains private attributes:

- `ownerName`
- `phoneNumber`
- `pin`
- `balance`
- `withdrawnToday`
- `transactionCount`

These attributes are protected from direct access outside the class.

Public methods are provided to perform wallet operations, including:

- `deposit()` – Adds money to the wallet.
- `withdraw()` – Withdraws money after validating the PIN and daily limit.
- `transfer()` – Transfers money to another wallet.
- `changePin()` – Changes the wallet PIN.
- Getter methods – Provide controlled access to selected wallet information.
- `toString()` – Displays the wallet details with a masked phone number.

The program also validates phone numbers and PINs during wallet creation.

## 3. How to Compile and Run

Open the terminal in the `q1-encapsulation` folder.

Compile the program:

```bash
javac MoMoWallet.java WalletTest.java
```

Run the test program:

```bash
java WalletTest
```

## 4. Testing

The `WalletTest` class creates wallet objects and tests the following:

- Successful and unsuccessful deposits.
- Successful and unsuccessful withdrawals.
- Incorrect PIN attempts.
- Insufficient balance.
- Daily withdrawal limit.
- Successful and unsuccessful transfers.
- PIN changes and validation.
- Getter methods and masked phone numbers.
- Invalid phone number and PIN during construction.

The program was compiled and executed successfully. The test results showed that the wallet operations and validation checks worked as expected.

## 5. Conclusion

The program demonstrates encapsulation by protecting the wallet's sensitive information through private attributes and allowing access only through controlled public methods. This helps maintain data security and prevents unauthorized modification of wallet information.

## 6. Use of AI Tools

ChatGPT was used to assist with understanding the assignment requirements, explaining Java concepts, developing the program structure, and identifying test cases. I reviewed and tested the code to understand how the implementation works.
## 3. Explanation of Encapsulation

**Why is there no `setBalance()` method?**

There is no `setBalance()` method because the balance should not be changed directly. It should only be modified through controlled operations such as `deposit()`, `withdraw()` and `transfer()`. This prevents unauthorized changes and ensures that the wallet rules are followed.

**Why is there no `getPin()` method?**

There is no `getPin()` method because the PIN is confidential information. Making it accessible could expose the wallet owner's security details and allow unauthorized access.

**What could go wrong if balance were public?**

If the balance were public, anyone could directly change it without making a deposit or following withdrawal rules. For example, someone could increase the balance without actually depositing money or reduce it without a valid transaction. This would make the wallet insecure and unreliable.
package com.klu.sbs.template;

import com.klu.sbs.model.Account;
import com.klu.sbs.service.BankService;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class BankMonthEndProcessor extends MonthEndProcessor {

    private BankService bank;
    private String accNo;

    public BankMonthEndProcessor(BankService bank, String accNo) {
        this.bank = bank;
        this.accNo = accNo;
    }

    @Override
    protected Account fetchAccount() {
        return bank.getAccount(accNo);
    }

    @Override
    protected void applyInterest(Account acc) {
        acc.applyMonthlyInterest();
        System.out.println("Interest applied for account: " + accNo);
    }

    @Override
    protected void generateStatement(Account acc) {

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter("statements.txt", true))) {

            bw.write("===== MONTH-END STATEMENT =====\n");
            bw.write("Date       : " + LocalDate.now() + "\n");
            bw.write("Account No : " + acc.getAccountNo() + "\n");
            bw.write("Holder     : " + acc.getHolderName() + "\n");
            bw.write("Balance    : " + acc.getBalance() + "\n");
            bw.write("==============================\n\n");

            System.out.println("Statement generated for account: " + accNo);

        } catch (IOException e) {
            System.out.println("Error writing statement: " + e.getMessage());
        }
    }
}

package com.klu.sbs.template;

import com.klu.sbs.model.Account;

public abstract class MonthEndProcessor {

    // TEMPLATE METHOD
    public final void process() {

        Account acc = fetchAccount();
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        applyInterest(acc);
        generateStatement(acc);
    }

    protected abstract Account fetchAccount();
    protected abstract void applyInterest(Account acc);
    protected abstract void generateStatement(Account acc);
}

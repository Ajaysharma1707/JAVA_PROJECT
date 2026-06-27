package com.wipro.bank.service;

import com.wipro.bank.exception.BankValidationException;
import com.wipro.bank.acc.Account;
import com.wipro.bank.acc.RDAccount;

public class bankService {

    public boolean validateData(float principal, int tenure, int age, String gender) {
        try {
            if (principal < 500) {
                throw new BankValidationException();
            }
            
            if (tenure != 5 && tenure != 10) {
                throw new BankValidationException();
            }
            
            if (gender == null || (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female"))) {
                throw new BankValidationException();
            }
            
            if (age < 1 || age > 100) {
                throw new BankValidationException();
            }
            
            return true;

        } catch (BankValidationException e) {
            System.out.println(e.toString());
            return false;
        }
    }

    public void calculate(float principal, int tenure, int age, String gender) {
        if (validateData(principal, tenure, age, gender)) {
            Account rd = new RDAccount(tenure, principal);
            
            rd.setInterest(age, gender);
            
            System.out.println(rd.calculateInterest());
            System.out.println(rd.calculateAmountDepsoited());
            System.out.println(rd.calculateMaturityAmount());
        }
    }
}
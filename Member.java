package com.mycompany.librarysystem;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String memberId;
    private String name;
    private List<Loan> loans = new ArrayList<>();

    // Constructor
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    // Getters
    public String getName() { return name; }
    public List<Loan> getLoans() { return loans; }

    // Methods to manage loans
    public void addLoan(Loan loan) { loans.add(loan); }
    public void removeLoan(Loan loan) { loans.remove(loan); }

    @Override
    public String toString() {
        return "Member[ID=" + memberId + ", Name=" + name + ", Loans=" + loans.size() + "]";
    }
}

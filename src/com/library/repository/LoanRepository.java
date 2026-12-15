
package com.library.repository;
import com.library.entity.Loan;
import java.util.ArrayList;
import java.util.List;

public class LoanRepository {

    private List<Loan> loans = new ArrayList<>();

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public List<Loan> getAllLoans() {
        return loans;
    }

    public Loan findLoanById(int loanId) {
        for (Loan loan : loans) {
            if (loan.getLoanId() == loanId) {
                return loan;
            }
        }
        return null;
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }
}


package services.rules.impl;

import java.util.Optional;
import models.Expense;
import services.rules.ExpenseRule;
import services.rules.Violation;

public class MaxAmountRule implements ExpenseRule{

    private final double maxAmount;
    public MaxAmountRule(double maxAmount) {
        this.maxAmount=maxAmount;
    }

    @Override
    public Optional<Violation> check(Expense expense) {
         if(expense.getAmountUsd()>maxAmount){
             return Optional.of(Violation.of("Expense amount " +
              expense.getAmountUsd() + " exceeds maximum allowed amount of " 
              + maxAmount + ". for expense id "+expense.getExpenseId()    ));
         }
         return Optional.empty();
    }
    
}

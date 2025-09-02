package services.rules.impl;

import models.Expense;
import services.rules.ExpenseRule;
import services.rules.Violation;

import java.util.Optional;

public class DisallowRule implements ExpenseRule {
    
    @Override
    public Optional<Violation> check(Expense expense) {
         return Optional.of(Violation.of("Expense type " + expense.getExpenseType() + " is not allowed."));
    }
    
}

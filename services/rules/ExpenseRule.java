package services.rules;

import models.Expense;
import java.util.Optional;
//This method will apply some algorithm to check if the expense is passes or not.
public interface ExpenseRule {
    Optional<Violation> check(Expense expense);
}

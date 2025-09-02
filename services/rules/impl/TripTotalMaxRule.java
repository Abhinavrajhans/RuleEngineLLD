package services.rules.impl;

import java.util.Optional;
import java.util.List;

import utils.ExpenseUtils;
import models.Expense;
import services.rules.TripRule;
import services.rules.Violation;

public class TripTotalMaxRule implements TripRule{

    private final double maxAmount;

    public TripTotalMaxRule(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    @Override
    public Optional<Violation> check(List<Expense> expense) {
        if(!ExpenseUtils.areAllExpensesOfSameTrip(expense))
        {
            return Optional.of(Violation.of("All expenses are not of the same trip"));
        }
        double total = 0;
        for(Expense e:expense) total+=e.getAmountUsd();
        if(total>maxAmount){
            return Optional.of(Violation.of("Trip total amount "+total+" exceeds maximum allowed "+maxAmount));
        }
        return Optional.empty();
    }
}

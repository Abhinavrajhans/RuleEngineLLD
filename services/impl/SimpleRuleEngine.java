package services.impl;
import services.RuleEngine;
import java.util.*;
import services.rules.Violation;
import services.rules.TripRule;
import services.rules.ExpenseRule;
import models.Expense;
import models.ExpenseType;

public class SimpleRuleEngine implements RuleEngine{
    
    @Override
    public List<Violation> evaluate(
        List<Expense> expenses, //all expenses in the trip
        Map<ExpenseType,List<ExpenseRule>> expenseRuleRegistry, //map of expense type to rules that apply to that expense type
        List<ExpenseRule> globalExpenseRulesRegistry ,// all expense rules registry
        List<TripRule> tripRulesRegistry //trip rules registry
    ){
        List<Violation> violationsResult = new ArrayList<>();

        // 1. Check all the expenses against all the expense rules
        for(Expense expense:expenses){
            //fetch all the rules for the expense type , if no rules are found , then we have empty list.
            List<ExpenseRule> rules = expenseRuleRegistry.getOrDefault(expense.getExpenseType(),List.of());

            checkExpenseAgainstRule(expense, rules, violationsResult);
            checkExpenseAgainstRule(expense, globalExpenseRulesRegistry, violationsResult);
           
        }

        // 2. Check the trip level rules
        for(TripRule rule: tripRulesRegistry)
        {
            Optional<Violation> violation = rule.check(expenses);
            if(violation.isPresent()){
                violationsResult.add(violation.get());
            }
        }
        
        return violationsResult;
    }

    private void checkExpenseAgainstRule(Expense expense, List<ExpenseRule> rules , List<Violation> violationsResult){
        for(ExpenseRule rule:rules){
            Optional<Violation> violation = rule.check(expense);
            if(violation.isPresent()){
                violationsResult.add(violation.get());
            }
        }
    }

}

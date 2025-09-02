

import registry.RuleRegistry;
import services.RuleEngine;
import java.util.Map;
import models.ExpenseType;
import java.util.List;
import services.rules.ExpenseRule;
import models.Expense;
import services.rules.TripRule;
import services.rules.Violation;

public class RuleManagerRunner {
    private final RuleEngine ruleEngine;

    public RuleManagerRunner(RuleEngine ruleEngine)
    {
        this.ruleEngine = ruleEngine;
    }

    public void run(
        List<Expense> expenses
    ){
        Map<ExpenseType,List<ExpenseRule>> expenseRuleRegistry= RuleRegistry.getExpenseRuleRegistry();
        List<ExpenseRule> globaExpenseRules = RuleRegistry.getAllExpenseRulesRegistry();
        List<TripRule> tripRulesRegistry = RuleRegistry.getAllTripRulesRegistry();

        List<Violation> violations = ruleEngine.evaluate(
            expenses, 
            expenseRuleRegistry, 
            globaExpenseRules, 
            tripRulesRegistry
        );

        for(Violation violation:violations )
        {
            System.out.println(violation.getMessage());
        }
    }
}
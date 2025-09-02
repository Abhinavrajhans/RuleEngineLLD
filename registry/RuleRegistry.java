package registry;

import models.ExpenseType;
import services.rules.ExpenseRule;
import services.rules.impl.DisallowRule;
import services.rules.impl.MaxAmountRule;
import services.rules.impl.TripTotalMaxRule;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import services.rules.TripRule;

public class RuleRegistry {
    public static Map<ExpenseType,List<ExpenseRule>> getExpenseRuleRegistry(){
        Map<ExpenseType,List<ExpenseRule>> registry = new HashMap<>();


        registry.put(ExpenseType.RESTAURANT,List.of(
            new MaxAmountRule(75)
        ));

        registry.put(ExpenseType.AIRFARE,List.of(
            new DisallowRule()
        ));
        return registry;
    }
    public static List<ExpenseRule> getAllExpenseRulesRegistry(){
        return List.of(
            new MaxAmountRule(200)
        );

    }

    public static List<TripRule> getAllTripRulesRegistry(){
        return List.of(
            new TripTotalMaxRule(1000)
        );
    }
}

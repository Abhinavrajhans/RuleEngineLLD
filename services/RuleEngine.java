package services;
import java.util.List;
import services.rules.Violation;
import services.rules.TripRule;
import services.rules.ExpenseRule;
import models.Expense;
import java.util.Map;
import models.ExpenseType;

public interface RuleEngine {
    public List<Violation> evaluate(
        List<Expense> expenses, //all expenses in the trip
        Map<ExpenseType,List<ExpenseRule>> expenseRuleRegistry, //map of expense type to rules that apply to that expense type
        List<ExpenseRule> globalExpenseRulesRegistry ,// global expense rules registry
        List<TripRule> tripRulesRegistry //trip rules registry
    );
}

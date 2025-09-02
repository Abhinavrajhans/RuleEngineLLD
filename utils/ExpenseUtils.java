package utils;
import java.util.List;
import models.Expense;

public class ExpenseUtils {

    public static boolean areAllExpensesOfSameTrip(List<Expense> expenses)
    {
        if(expenses==null || expenses.size()==0) return true;
        String tripId=expenses.get(0).getTripId();
        for(Expense e:expenses)
        {
            if(!e.getTripId().equals(tripId)) return false;
        }
        return true;
    }
    
}

package FinanceManagment;

import authentication.Logger;
import usermanagement.Employee;

import java.io.Serializable;

public class FinanceOffice implements Serializable {
    private static final long serialVersionUID = 1L;
    // Singleton pattern for finance office
    private static FinanceOffice instance = null;

    private FinanceOffice() {}

    public static FinanceOffice getInstance() {
        if (instance == null) {
            instance = new FinanceOffice();
        }
        return instance;
    }

    public void processSalary(Employee e) {
        System.out.println("Processing salary for: " + e.getUsername());
        Logger.getInstance().log("Processed salary for employee " + e.getUsername());
    }
}


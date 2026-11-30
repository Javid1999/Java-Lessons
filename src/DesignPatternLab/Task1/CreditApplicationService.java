package DesignPatternLab.Task1;

import java.util.ArrayList;
import java.util.List;

public class CreditApplicationService {
    private List<CreditCheck> handlers = new ArrayList<>();

    public void addCreditCheck(CreditCheck creditCheck){
        handlers.add(creditCheck);
    }

    public boolean processApplication(Customer customer){
      for (CreditCheck handler : handlers){
          if (!handler.check(customer)){
              return false;
          }
      }
      return true;
    }
}

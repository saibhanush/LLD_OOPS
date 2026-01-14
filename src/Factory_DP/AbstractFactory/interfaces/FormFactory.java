package Factory_DP.AbstractFactory.interfaces;

import Factory_DP.Interfaces.Button;
import Factory_DP.Interfaces.CheckBox;

// Step 3 create abstract Factory interface
public interface FormFactory {
    //Step 3.5 add factory methods for products
    Button createButton();
    CheckBox createCheckBox();
}

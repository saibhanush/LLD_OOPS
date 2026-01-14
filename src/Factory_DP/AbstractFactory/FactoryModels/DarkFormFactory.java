package Factory_DP.AbstractFactory.FactoryModels;

import Factory_DP.AbstractFactory.interfaces.FormFactory;
import Factory_DP.Interfaces.Button;
import Factory_DP.Interfaces.CheckBox;
import Factory_DP.models.DarkButton;
import Factory_DP.models.DarkCheckBox;

public class DarkFormFactory implements FormFactory {
    @Override
    public Button createButton() {
        return new DarkButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new DarkCheckBox();
    }
}

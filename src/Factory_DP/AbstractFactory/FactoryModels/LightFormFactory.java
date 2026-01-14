package Factory_DP.AbstractFactory.FactoryModels;

import Factory_DP.AbstractFactory.interfaces.FormFactory;
import Factory_DP.Interfaces.Button;
import Factory_DP.Interfaces.CheckBox;
import Factory_DP.models.LightButton;
import Factory_DP.models.LightCheckBox;

public class LightFormFactory implements FormFactory {
    @Override
    public Button createButton() {
        return new LightButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new LightCheckBox() ;
    }
}

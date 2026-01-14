package Factory_DP.simple;

import Factory_DP.AbstractFactory.FactoryModels.DarkFormFactory;
import Factory_DP.AbstractFactory.FactoryModels.LightFormFactory;
import Factory_DP.AbstractFactory.interfaces.FormFactory;

public class FormProvider {
    private FormType type;
    public static FormFactory getFactory(FormType type) {
        switch (type) {
            case DARK:
                return new DarkFormFactory();
            case LIGHT:
                return new LightFormFactory();
        }
        throw new RuntimeException("Unknown form type");
    }
}

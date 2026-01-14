package FactoryTest;

import Factory_DP.AbstractFactory.FactoryModels.LightFormFactory;
import Factory_DP.AbstractFactory.interfaces.FormFactory;
import Factory_DP.Interfaces.Button;
import Factory_DP.Interfaces.CheckBox;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FormFactoryTest {
    private FormFactory factory;
    private Object assertTrue;


    @BeforeAll
    public  void setUpClass() {
    factory = new LightFormFactory();
    }
    @Test
    public void testCreateForm() {
//        Button drkbtn = factory.createButton();
//        CheckBox drkchk = factory.createCheckBox();
//
//        assert(drkbtn instanceof Button);
//        assert(drkchk instanceof CheckBox);

    }

}

package imbutelieriTests;

import imbutHooks.Hooks;
import imbutModels.UserModel;
import imbutPages.LoginPageImbut;
import imbutUtils.JsonUtils;
import imbutUtils.LoggerUtil;
import org.testng.annotations.Test;

public class LoginPageTest extends Hooks {

    @Test(groups = {SuiteType.SMOKE, SuiteType.LOGIN, SuiteType.REGRESSION})
    public void loginValidUser() {

        LoggerUtil.infoLog("Loading user data from JSON");
        UserModel user = JsonUtils.getTestData().getValidUser();
        acceptCookiesIfPresent();

        LoginPageImbut loginPage = new LoginPageImbut(driver);
        loginPage.login(user.getEmail(), user.getPassword());
    }
}

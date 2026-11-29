import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class loginPage {

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp(){

        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
    }

    @Test
    public void tryLogin(){
        page.getByLabel("Email").fill("savitabargir@gmail.com");
        page.getByLabel("Password").fill("Savita@1234");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
        page.waitForURL("https://eventhub.rahulshettyacademy.com/");
        if (page.url().equals("https://eventhub.rahulshettyacademy.com/")) {
            System.out.println("Login successful");
        } else {
            System.out.println("Login failed");
        }

    }

}

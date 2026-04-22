package Forms;

import com.microsoft.playwright.*;
import java.nio.file.Paths;
import java.util.Arrays;

public class EITB1 {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false).setArgs(Arrays.asList("--start-maximized"))
        		);

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setUserAgent("QA-Team-STG")
                        .setViewportSize(null)      );

        Page page = context.newPage();

        page.navigate("https://www.elephantintheboardroom.com.au/contact-us");

        page.waitForLoadState();

        // Screenshot Before Fill
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("EITB-Before-Fill.png"))
                .setFullPage(true));
        
        
        page.mouse().wheel(0, 700);


        // Fill Form Fields

        page.getByLabel("First Name *").fill("Test");

        page.getByLabel("Last Name *").fill("User"); 

        page.getByLabel("Email Address *").fill("qatest@gmail.com");

        page.locator("#contactnumber").fill("0498765432");
        
        page.locator("#bestTime").fill("12:56");
        
        page.getByLabel("Project Information *").fill("Testing Purpose");

        page.waitForTimeout(6000);

        // Submit Form
        page.getByText("Send Message").click();
        
        page.waitForTimeout(6000);


        browser.close();
        playwright.close();
    }
}
package Forms;

import com.microsoft.playwright.*;
import java.nio.file.Paths;
import java.util.Arrays;

public class Brighton {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false).setArgs(Arrays.asList("--start-maximized"))
        		
        );

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setUserAgent("QA-Team-STG")
                        .setViewportSize(null)
        );

        Page page = context.newPage();

        page.navigate("https://brightonpaintingstg.elephantintheboardroom.org/contact-us/?qa-test=qa_akash");

        page.waitForSelector(".cfpage form.wpcf7-form");

        // Screenshot Before Fill
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("Contact-Before-Fill.png"))
                .setFullPage(true));

        page.locator(".cfpage input[name='your-name']").fill("Test User");

        page.locator(".cfpage input[name='your-email']").fill("testuser@gmail.com");

        page.mouse().wheel(0, 500);

        page.locator(".cfpage input[name='your-phone']").fill("9876543210");

        page.locator(".cfpage input[name='your-address']").fill("Chennai, Tamil Nadu");

        page.locator(".cfpage textarea[name='your-message']")
                .fill("This is an automated test submission for QA validation.");

        page.waitForTimeout(2000);

        // Screenshot After Fill
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("Contact-After-Fill.png"))
                .setFullPage(true));

       // page.locator(".cfpage input[type='submit'][value='Send Message']").click();

        page.waitForSelector(".cfpage .wpcf7-response-output",
                new Page.WaitForSelectorOptions().setTimeout(10000));

        String response = page.locator(".cfpage .wpcf7-response-output").innerText();
        System.out.println("Form Response: " + response);

        page.waitForTimeout(2000);

        // Screenshot After Submit
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("Contact-After-Submit.png"))
                .setFullPage(true));

        page.waitForTimeout(2000);

        browser.close();
        playwright.close();
    }
}
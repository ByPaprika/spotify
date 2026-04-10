package src.bot;

import com.twocaptcha.TwoCaptcha;
import com.twocaptcha.captcha.ReCaptcha;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import src.bot.model.Account;


import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;


public class Robot {
    ChromeDriver driver;
    Account account;

    public static final String URL = "https://www.spotify.com/tr-tr/signup?forward_url=https%3A%2F%2Fwww.spotify.com%2Fin-en%2Faccount%2Foverview%2F%3Fflow_ctx%3D12eb2ee3-85eb-4995-8d39-e83947482422%253A1698525084&flow_id=12eb2ee3-85eb-4995-8d39-e83947482422%3A1698525084&flow_ctx=3230b6d2-cf5b-43c7-b18e-be6544ed32f2%3A1775845460&ubi=CAIQqN6du9czGiRlNzIwMzdjZC0zZjEwLTQ3OWUtYjk2ZS05MWRlNzAwMzdkMmYiJDllZmRhYjNlLThmOGQtNDBhMy05YjcwLTZjODAyZGUzYzQxYzokOWVmZGFiM2UtOGY4ZC00MGEzLTliNzAtNmM4MDJkZTNjNDFjQhB1c2VyX2ludGVyYWN0aW9u";

    public Robot(Account account) {
        this.account = account;
    }

    void registration() {
        System.clearProperty(ChromeDriverService.CHROME_DRIVER_LOG_LEVEL_PROPERTY);
        ChromeOptions options = new ChromeOptions();
        Proxy proxy = new Proxy();
        proxy.setHttpProxy("185.239.139.58:8000");
        proxy.setSslProxy("185.239.139.58:8000");
        //options.addArguments("--load-extension=путь_к_папке");
        options.setCapability("proxy", proxy);
        driver = new ChromeDriver(options);
        driver.get(URL);


        WebElement login = driver.findElement(By.id("username"));
        login.sendKeys(account.getLogin());
        step("step=1");

        WebElement password = driver.findElement(By.id("new-password"));
        password.sendKeys(account.getPassword());
        step("step=2");

        WebElement displayName = driver.findElement(By.id("displayName"));
        displayName.sendKeys(account.getPassword());


        WebElement day = driver.findElement(By.id("day"));
        day.sendKeys(account.getPassword());

        WebElement days = driver.findElement(By.id("day"));
        days.sendKeys(account.getPassword());

        WebElement monthDropdown = driver.findElement(By.id("month"));
        Select select = new Select(monthDropdown);
        select.selectByVisibleText("Май");

        WebElement year = driver.findElement(By.id("year"));
        year.sendKeys("2000");

        WebElement radioButton = driver.findElement(By.xpath("//label[.//span[text()='Не хочу отвечать']]")); // например
        radioButton.click();

        step("step=3");
        step("recaptcha");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

        WebElement siteKey = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("g-recaptcha"))
        );


        System.out.println(siteKey.getAttribute("data-sitekey"));

        capha(siteKey.getAttribute("data-sitekey"));


    }

    void capha(String sitekey) {
        String keyAPI = "d501d89bb0b9169b3677525f2ac59b6e";

        TwoCaptcha solver = new TwoCaptcha(keyAPI);
        ReCaptcha captcha = new ReCaptcha();
        captcha.setSiteKey(sitekey);
        captcha.setUrl(driver.getCurrentUrl());
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "document.getElementById('g-recaptcha-response').removeAttribute('style');"
        );
        while (true) {
            try {
                Thread.sleep(1000);
                solver.solve(captcha);
                WebElement idCaptha = driver.findElement(By.cssSelector("textarea[id='g-recaptcha-response']"));
                idCaptha.sendKeys(captcha.getCode());
                WebElement button = driver.findElement(By.id("buttonPrimary"));
                button.click();
                System.out.println("Captcha solved: " + captcha.getCode());
                break;
            } catch (Exception e) {
                System.out.println("Error occurred: " + e.getMessage());
            }
        }


/*        String url = "http://rucaptcha.com/in.php?key=API_KEY"
                + "&key=" + keyAPI
                + "&method=userrecaptcha"
                + "&googlekey=" + sitekey
                + "&pageurl=http://mysite.com/page/with/recaptcha";*/


    /*    try {


            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            StringBuffer stringBuffer = new StringBuffer(response.body());
            stringBuffer.delete(0, 3);
            System.out.println(stringBuffer);
            String url2 = "http://rucaptcha.com/res.php?key=API_KEY"
                    + "&key=" + keyAPI
                    + "&action=get"
                    + "&id=" + stringBuffer;
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }


            while (true) {
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                HttpClient client2 = HttpClient.newHttpClient();

                HttpRequest request2 = HttpRequest.newBuilder()
                        .uri(URI.create(url2))
                        .GET()
                        .build();

                HttpResponse<String> response2 =
                        client2.send(request2, HttpResponse.BodyHandlers.ofString());


                if (response2.body().equals("CAPCHA_NOT_READY")){
                    System.out.println(response2.body());
                }else if(response2.body().equals("ERROR_CAPTCHA_UNSOLVABLE")){
                    System.out.println(response2.body());
                }
                else System.out.println(response2.body());;


            }

        } catch (Exception e) {
            e.printStackTrace();
        }*/

    }


    void step(String urlStep) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement button = driver.findElement(By.cssSelector("button[data-testid='submit']"));
        // ждём изменение URL и кликаем
        try {
            button.click();
            wait.until(ExpectedConditions.urlContains(urlStep));
        } catch (TimeoutException e) {
            button.click();
            System.out.println("❌ Не дождались загрузки страницы");
        }
    }

}

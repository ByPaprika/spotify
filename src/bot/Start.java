package src.bot;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import src.bot.model.Account;
import src.bot.plagins.Reader;

import java.util.List;

public class Start {
    public void task(int sessionNumber) {

        for (int i = 0; i < sessionNumber; i++) {
            Reader reader = new Reader("src/data/accounts.json");
            List<Account> accounts = reader.getAccounts();
            for (Account acc : accounts) {
                System.out.println(acc.getLogin());
                Robot robot = new Robot(acc);
                robot.registration();

            }

        }
    }


}

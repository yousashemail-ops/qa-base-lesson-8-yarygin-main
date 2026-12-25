import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import com.codeborne.selenide.junit5.ScreenShooterExtension;
import org.junit.jupiter.api.extension.RegisterExtension;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class InzhenerkaLoginTest {
    @RegisterExtension
    static ScreenShooterExtension screenShooter =
            new ScreenShooterExtension(true); // true = скриншоты даже для успешных тестов

    @BeforeAll
    public static void setUp() {
        Properties properties = new Properties();
        try {
            properties.load(new FileInputStream("src/test/resources/selenide.properties"));
            Configuration.browser = properties.getProperty("selenide.browser");
            Configuration.browserSize = "1920x1080";
            Configuration.headless = Boolean.parseBoolean(properties.getProperty("selenide.headless"));
            Configuration.remote = properties.getProperty("selenide.remote");


        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void loginTest() {

        // Открыть страницу входа
        Selenide.open("http://qa-stand-login.inzhenerka.tech/login");
        $("#reyu").exists();
        // Ввод логина
        $("#username").setValue("admin");

        // Ввод пароля
        $(By.name("password")).setValue("admin1234");
        $("button[type='submit']").shouldHave(text("Войти"));
        // Нажатие кнопки входа
        $("button[type='submit1']").click();

        // Выход из системы
        $(By.xpath("//a[text()=\"gdfhd\"]")).exists();
        if ($(By.xpath("//a[text()=\"Выйти1\"]")).exists()) {
            $(By.xpath("//a[text()=\"Выйти\"]")).click();

        }
    }
}
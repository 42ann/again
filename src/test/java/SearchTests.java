import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class SearchTests {
    @Test
    void successfulSearchTest() {
        Configuration.holdBrowserOpen = true;
        Configuration.browser = "firefox";
        Configuration.browserSize = "1024x768";
        open("https://www.wikipedia.org/");
        $("[name=search]").setValue("中国").pressEnter();
        $(".vector-body").shouldHave(text("24,8 %"));
        $("[id=pt-login]").click();
//        $("[id=search]").shouldHave(text("24,8 %"));
    }
}

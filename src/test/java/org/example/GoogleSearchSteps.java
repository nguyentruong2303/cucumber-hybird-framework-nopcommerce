package org.example;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.testng.Assert.assertTrue;

public class GoogleSearchSteps {

    private WebDriver driver;

    @Before
    public void setUp() {
        // Selenium Manager (built-in từ Selenium 4.6+) tự tải đúng ChromeDriver, không cần WebDriverManager
        driver = new ChromeDriver();
    }

    @Given("tôi mở trình duyệt")
    public void toi_mo_trinh_duyet() {
        // Trình duyệt đã được khởi tạo trong @Before, bước này chỉ để mô tả kịch bản
    }

    @When("tôi truy cập trang {string}")
    public void toi_truy_cap_trang(String url) {
        driver.get(url);
    }

    @Then("tiêu đề trang phải chứa {string}")
    public void tieu_de_trang_phai_chua(String expectedTitle) {
        String actualTitle = driver.getTitle();
        assertTrue(
                actualTitle.contains(expectedTitle),
                "Expected title to contain '" + expectedTitle + "' but was '" + actualTitle + "'"
        );
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
package stepDefinitions;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.StudentPage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import utilities.DriverManager;
import utilities.ExcelReader;
public class StudentSteps {
    WebDriver driver = DriverManager.getDriver();
    StudentPage page = new StudentPage(driver);

    @Given("user opens the registration page")
    public void openPage(){

        driver.get("https://demoqa.com/automation-practice-form");

    }

    @When("user enters student details from excel")
    public void enterDetails(){
        page.enterFirstName(ExcelReader.getData(1,0));
        page.enterLastName(ExcelReader.getData(1,1));
        page.enterEmail(ExcelReader.getData(1,2));
        page.enterMobile(ExcelReader.getData(1,3));
        page.enterDOB(ExcelReader.getData(1,4));
        page.selectGender(ExcelReader.getData(1,5));
        page.enterAddress(ExcelReader.getData(1,7));
        page.selectStateCity(
                ExcelReader.getData(1,8),
                ExcelReader.getData(1,9)
        );
    }

    @And("user uploads profile photo")
    public void uploadPhoto(){

        page.uploadPhoto("C:/Users/photo.png");

    }

    @And("user selects subjects")
    public void selectSubjects() {
        driver.findElement(By.id("subjectsInput")).sendKeys("Maths");
        driver.findElement(By.id("subjectsInput")).sendKeys(Keys.ENTER);
    }

    @And("user selects hobbies")
    public void selectHobbies(){
        page.selectHobbies(ExcelReader.getData(1,6));
    }

    @And("user submits the form")
    public void submitForm(){

        page.submitForm();

    }

    @Then("user should see confirmation message")
    public void verifyMessage(){

        if(driver.getPageSource().contains("Thanks for submitting the form")){
            System.out.println("Test Passed");
        }

    }
}

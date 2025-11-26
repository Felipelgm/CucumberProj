package steps;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.CommonMethods;
import java.time.Duration;

public class AddAndSearchEmployee  extends CommonMethods {


    @When("user clicks on PIM option")
    public void user_clicks_on_pim_option() {
       click(dashboardPage.pimOption);
    }
    @When("user clicks on Add Employee button")
    public void user_clicks_on_add_employee_button() throws InterruptedException {
        click(dashboardPage.addEmpOption);
    }
    @When("user enters firstname and middle name and lastname")
    public void user_enters_firstname_and_middle_name_and_lastname() throws InterruptedException {
        sendText("Aleks", addEmployeePage.firstNameloc);
        sendText("Vasic", addEmployeePage.middleNameloc);
        sendText("Marques", addEmployeePage.lastNameloc);

    }
    @When("copy and store the new employee ID")
    public void copy_and_store_the_new_employee_id() throws InterruptedException {
        WebElement employeeIdField = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
        String empId = employeeIdField.getAttribute("value");
        CommonMethods.newEmployeeID = empId;
        System.out.println("Stored Employee ID: " + empId);

    }



    @When("user clicks on save button")
    public void user_clicks_on_save_button() throws InterruptedException {
       click(addEmployeePage.saveButton);
    }
    @Then("employee is added succesfully")
    public void employee_is_added_succesfully() throws InterruptedException {
        System.out.println("Employee added");

    }
    @When("user clicks on PIM list option")
    public void user_clicks_on_PIM_option() throws InterruptedException {
        click(dashboardPage.pimOption);
    }

    @When("user clicks on employee list option")
    public void user_clicks_on_employee_list_option() throws InterruptedException {
         click(dashboardPage.empListOption);
    }

    @When("user clicks on Employee Id")
    public void user_clicks_on_employee_id() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement empIdField = wait.until(
                ExpectedConditions.elementToBeClickable(employeeSearchPage.empListEmployeeIdField)
        );
        empIdField.click();
    }

    @When("user enters valid employee id")
    public void user_enters_valid_employee_id() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement empIdField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(employeeSearchPage.empListEmployeeIdField)
        );

        empIdField.clear();
        empIdField.sendKeys(CommonMethods.newEmployeeID);
    }

    @When("user clicks on search button")
    public void user_clicks_on_search_button() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchBtn = wait.until(
                ExpectedConditions.elementToBeClickable(employeeSearchPage.empListSearchButton)
        );
        searchBtn.click();
    }

    @Then("user is able to see the employee details")
    public void user_is_able_to_see_the_employee_details() throws InterruptedException {
        System.out.println("Employee Founded");


    }
}

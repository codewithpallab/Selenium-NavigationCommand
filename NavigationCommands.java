package Commands;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class NavigationCommands {

    @Test(priority = 0)
    public void Navigation() {
        
        WebDriver driver = new EdgeDriver();
        
       
        driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
        
     
        String Title = driver.getTitle();
        System.out.println("Title: " + Title);
       
        String URL = driver.getCurrentUrl();
        System.out.println("URL: " + URL);
        
       //driver.quit();
    }
    @Test(priority = 1)
    public void NavigationBackDemo() {
    	
    	WebDriver driver = new EdgeDriver();
    	driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
        
        
        String Title = driver.getTitle();
        System.out.println("Title: " + Title);
       
        String URL = driver.getCurrentUrl();
        System.out.println("URL: " + URL);
        
        driver.navigate().to("http://www.bing.com/");
        URL = driver.getCurrentUrl();
        System.out.println(URL);
        driver.navigate().back();
        URL = driver.getCurrentUrl();
        System.out.println(URL);
        
    }
    @Test(priority = 2)
    public void RefreshMethod() {
    	WebDriver driver = new EdgeDriver();
    	driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
        
        
        String Title = driver.getTitle();
        System.out.println("Title: " + Title);
       
        String URL = driver.getCurrentUrl();
        System.out.println("URL: " + URL);
        
        driver.navigate().to("http://www.bing.com/");
        URL = driver.getCurrentUrl();
        System.out.println(URL);
        driver.navigate().refresh();
        URL = driver.getCurrentUrl();
        System.out.println(URL);
    }
    @Test(priority = 3)
    public void NavigateForward() {
    	WebDriver driver = new EdgeDriver();
    	driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
        
        
        String Title = driver.getTitle();
        System.out.println("Title: " + Title);
       
        String URL = driver.getCurrentUrl();
        System.out.println("URL: " + URL);
        
        driver.navigate().to("http://www.bing.com/");
        URL = driver.getCurrentUrl();
        System.out.println(URL);
        driver.navigate().back();
        URL = driver.getCurrentUrl();
        System.out.println(URL);
        driver.navigate().forward();
        URL = driver.getCurrentUrl();
        System.out.println(URL);
    }
     
}

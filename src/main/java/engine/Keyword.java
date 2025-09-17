package engine;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.NoSuchElementException;
import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Keyword {

	public static RemoteWebDriver driver = null;
	public static FluentWait<RemoteWebDriver> wait = null;

	public void launchBrowser(String browserName) {
		if (browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();

		} else if (browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		} else {
			System.out.println("You have entered invalid browser so bydefault openning chrome browser");
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		
		wait = new FluentWait<>(Keyword.driver);
		wait.withTimeout(Duration.ofSeconds(40));
		wait.pollingEvery(Duration.ofNanos(500));
		wait.ignoring(NoSuchElementException.class);
	}

	public void launchURL(String url) {
		driver.get(url);

	}

	public String getCurrentTimeDate() {
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy_MM_dd_hh_mm_ss");
		String formattedNow = now.format(formatter);
		System.out.println(formattedNow);
		return formattedNow;
	}

	public void waitElementTobePresent(String locatorType, String locatorValue) {
		if (locatorType.equalsIgnoreCase("xpath")) {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("css")) {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("className")) {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.className(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("id")) {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.id(locatorValue)));
	    }else if (locatorType.equalsIgnoreCase("name")) {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.name(locatorValue)));
        }else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText(locatorValue)));
        }else if (locatorType.equalsIgnoreCase("tagName")) {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName(locatorValue)));
        }else if(locatorType.equalsIgnoreCase("linkText")) {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText(locatorValue)));
	    }
	} 
	public void waitTillVisibilityOfExpectedCondition(WebElement Webelemnt) {
		wait.until(ExpectedConditions.visibilityOf(Webelemnt));
	}

	public void waitForElmntToBeClickable(WebElement Webelemnt) {
		wait.until(ExpectedConditions.elementToBeClickable(Webelemnt));
	}

	public void waitForVisibilityOfElementLocated(String locatorType, String locatorValue) {
		if (locatorType.equalsIgnoreCase("xpath")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("css")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("className")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("tagName")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("id")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("linkText")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText(locatorValue)));
		}else if (locatorType.equalsIgnoreCase("name")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(locatorValue)));
		}
	}

	public void enterText(String locatorType, String locatorValue, String text) {
		if (locatorType.equalsIgnoreCase("xpath")) {
			driver.findElement(By.xpath(locatorValue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("id")) {
			driver.findElement(By.id(locatorValue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("css")) {
			driver.findElement(By.cssSelector(locatorValue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("name")) {
			driver.findElement(By.name(locatorValue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("className")) {
			driver.findElement(By.className(locatorValue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("linkText")) {
			driver.findElement(By.linkText(locatorValue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			driver.findElement(By.xpath(locatorValue)).sendKeys(text);

		} else if (locatorType.equalsIgnoreCase("tagName")) {
			driver.findElement(By.tagName(locatorValue)).sendKeys(text);

		} else {
			System.err.println("Invalid Locator type");
		}

	}

	public void performClick(String locatorType, String locatorValue) {
		if (locatorType.equalsIgnoreCase("xpath")) {
			driver.findElement(By.xpath(locatorValue)).click();

		} else if (locatorType.equalsIgnoreCase("id")) {
			driver.findElement(By.id(locatorValue)).click();

		} else if (locatorType.equalsIgnoreCase("css")) {
			driver.findElement(By.cssSelector(locatorValue)).click();

		} else if (locatorType.equalsIgnoreCase("name")) {
			driver.findElement(By.name(locatorValue)).click();

		} else if (locatorType.equalsIgnoreCase("className")) {
			driver.findElement(By.className(locatorValue)).click();

		} else if (locatorType.equalsIgnoreCase("linkText")) {
			driver.findElement(By.linkText(locatorValue)).click();

		} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			driver.findElement(By.partialLinkText(locatorValue)).click();

		} else if (locatorType.equalsIgnoreCase("tagName")) {
			driver.findElement(By.tagName(locatorValue)).click();

		} else {
			System.err.println("Invalid Locator type");
		}
	}

	public String getActualText(String locatorType, String locatorValue) {

		String actualText = null;
		if (locatorType.equalsIgnoreCase("xpath")) {
			actualText = driver.findElement(By.xpath(locatorValue)).getText();

		} else if (locatorType.equalsIgnoreCase("id")) {
			actualText = driver.findElement(By.id(locatorValue)).getText();

		} else if (locatorType.equalsIgnoreCase("css")) {
			actualText = driver.findElement(By.cssSelector(locatorValue)).getText();

		} else if (locatorType.equalsIgnoreCase("name")) {
			actualText = driver.findElement(By.name(locatorValue)).getText();

		} else if (locatorType.equalsIgnoreCase("className")) {
			actualText = driver.findElement(By.className(locatorValue)).getText();

		} else if (locatorType.equalsIgnoreCase("linkText")) {
			actualText = driver.findElement(By.linkText(locatorValue)).getText();

		} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
			actualText = driver.findElement(By.partialLinkText(locatorValue)).getText();

		} else if (locatorType.equalsIgnoreCase("tagName")) {
			actualText = driver.findElement(By.tagName(locatorValue)).getText();

		} else {
			System.err.println("Invalid Locator type");
		}

		return actualText;
	}

	public void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	public String randomString() {
		String randomSting = RandomStringUtils.randomAlphabetic(12).toUpperCase();
		return randomSting;
	}

	public String randomNumber() {
		Random ran = new Random();
		String randomNumber = Integer.toString(ran.nextInt(7));
		return randomNumber;

	}

	public boolean isElementDisplayed(String locatorType, String locatorValue) {
			
			if (locatorType.equalsIgnoreCase("xpath")) {
				WebElement element= driver.findElement(By.xpath(locatorValue));
				 element.isDisplayed();
			} else if (locatorType.equalsIgnoreCase("id")) {
				WebElement element = driver.findElement(By.id(locatorValue));
				element.isDisplayed();

			} else if (locatorType.equalsIgnoreCase("css")) {
				WebElement element = driver.findElement(By.cssSelector(locatorValue));
				element.isDisplayed();

			} else if (locatorType.equalsIgnoreCase("name")) {
				WebElement element = driver.findElement(By.name(locatorValue));
				element.isDisplayed();

			} else if (locatorType.equalsIgnoreCase("className")) {
				WebElement element = driver.findElement(By.className(locatorValue));
				element.isDisplayed();

			} else if (locatorType.equalsIgnoreCase("linkText")) {
				WebElement element = driver.findElement(By.linkText(locatorValue));
				element.isDisplayed();

			} else if (locatorType.equalsIgnoreCase("partialLinkText")) {
				WebElement element = driver.findElement(By.partialLinkText(locatorValue));
				element.isDisplayed();

			} else if (locatorType.equalsIgnoreCase("tagName")) {
				WebElement element = driver.findElement(By.tagName(locatorValue));
				element.isDisplayed();

			} else {
				System.err.println("Invalid Locator type");
			}
			return false;
			
//		    try {
//		        By locator = getBy(locatorType, locatorValue);
//		        WebElement element = driver.findElement(locator);
//		        return element.isDisplayed();
//		    } catch (NoSuchElementException | StaleElementReferenceException e) {
//		        return false;
//		    } catch (Exception e) {
//		        e.printStackTrace();
//		        return false;
//		    }
		}

	private By getBy(String locatorType, String locatorValue) {
		// TODO Auto-generated method stub
		return null;
	}

}

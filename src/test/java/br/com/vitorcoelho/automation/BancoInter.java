package br.com.vitorcoelho.automation;

import static org.junit.Assert.assertEquals;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BancoInter {
    WebDriver driver;
    WebDriverWait wait;

    @Before
    public void setUp() throws Exception {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://inter.co/");

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@title='Abra sua conta grátis']")
        )).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));

        driver.findElement(By.name("name")).sendKeys("Vitor Coelho");
        driver.findElement(By.id("phone")).sendKeys("48998344074");
        driver.findElement(By.id("email")).sendKeys("meuteste@gmail.com");
        driver.findElement(By.id("socialId")).sendKeys("09348962914");
        driver.findElement(By.id("dateOfBirth")).sendKeys("22112001");
        driver.findElement(By.cssSelector("label[for='conta-digital-pf']")).click();
        driver.findElement(By.cssSelector("button[title='Continuar']")).click();
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void test() throws Exception {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//p[contains(text(),'Recebemos os seus dados')]")
        ));

        String texto = driver.findElement(
            By.xpath("//p[contains(text(),'Recebemos os seus dados')]")
        ).getText();

        System.out.println("esse foi o texto encontrado " + texto);

        assertEquals("Prontinho! Recebemos os seus dados.", texto);
    }
}
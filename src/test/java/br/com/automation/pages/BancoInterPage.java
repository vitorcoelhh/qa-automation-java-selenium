package br.com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BancoInterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public BancoInterPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private By botaoAbrirConta = By.xpath("//button[@title='Abra sua conta grátis']");
    private By campoNome = By.name("name");
    private By campoTelefone = By.id("phone");
    private By campoEmail = By.id("email");
    private By campoCpf = By.id("socialId");
    private By campoDataNascimento = By.id("dateOfBirth");
    private By opcaoContaDigital = By.cssSelector("label[for='conta-digital-pf']");
    private By botaoContinuar = By.cssSelector("button[title='Continuar']");
    private By mensagemSucesso = By.xpath("//p[contains(text(),'Recebemos os seus dados')]");

    public void acessarSite() {
        driver.get("https://inter.co/");
    }

    public void clicarEmAbrirConta() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoAbrirConta)).click();
    }

    public void preencherFormulario(String nome, String telefone, String email, String cpf, String dataNascimento) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(campoNome));
        driver.findElement(campoNome).sendKeys(nome);
        driver.findElement(campoTelefone).sendKeys(telefone);
        driver.findElement(campoEmail).sendKeys(email);
        driver.findElement(campoCpf).sendKeys(cpf);
        driver.findElement(campoDataNascimento).sendKeys(dataNascimento);
    }

    public void selecionarContaDigital() {
        driver.findElement(opcaoContaDigital).click();
    }

    public void clicarContinuar() {
        driver.findElement(botaoContinuar).click();
    }

    public String obterMensagemSucesso() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(mensagemSucesso));
        return driver.findElement(mensagemSucesso).getText();
    }
}
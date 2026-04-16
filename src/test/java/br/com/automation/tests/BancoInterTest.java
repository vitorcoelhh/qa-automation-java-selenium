package br.com.automation.tests;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import br.com.automation.base.BaseTest;
import br.com.automation.pages.BancoInterPage;

public class BancoInterTest extends BaseTest {

    @Test
    public void deveValidarCadastroComSucesso() {
        BancoInterPage bancoInterPage = new BancoInterPage(driver, wait);

        bancoInterPage.acessarSite();
        bancoInterPage.clicarEmAbrirConta();
        bancoInterPage.preencherFormulario(
            "Vitor Coelho",
            "48998344074",
            "meuteste@gmail.com",
            "09348962914",
            "22112001"
        );
        bancoInterPage.selecionarContaDigital();
        bancoInterPage.clicarContinuar();

        String texto = bancoInterPage.obterMensagemSucesso();

        System.out.println("esse foi o texto encontrado " + texto);
        assertEquals("Prontinho! Recebemos os seus dados.", texto);
    }
}
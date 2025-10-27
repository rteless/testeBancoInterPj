package Steps;

import Elemento.Elemento;
import Metodo.Metodo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps {
	
	Elemento e = new Elemento();
	Metodo m = new Metodo();
	
	@Given("que acesse o banco inter")
	public void que_acesse_o_banco_inter() {
		m.abrirNavegador("https://inter.co/");
	    
	}
	@Given("que acesse o ambiente de testes {string}")
	public void que_acesse_o_ambiente_de_testes(String url) {
		m.abrirNavegador(url);
	    
	}

	@When("clicar no botão abra sua conta")
	public void clicar_no_botão_abra_sua_conta() throws InterruptedException {
		m.pausa(15000);
		m.clicar(e.getBtnAbraSuaConta());
		m.pausa(3000);
		m.clicar(e.getClickCoocke());
	   
	}

	
	@When("preencher o formulario de abertura de conta {string} {string} {string} {string} {string}")
	public void preencher_o_formulario_de_abertura_de_conta(String nome, String telefone, String email, String cpf, String DataNascimento) throws InterruptedException {
		m.pausa(3000);
	    m.preencherCampo(nome,e.getCampoNome());
	    m.pausa(3000);
	    m.preencherCampo(telefone,e.getCampoTelefone());
	    m.pausa(3000);
	    m.preencherCampo(email, e.getCampoEmail());
	    m.pausa(3000);
	    m.preencherCampo(cpf, e.getCampoCpf());
	    m.pausa(3000);
	    m.preencherCampo(DataNascimento, e.getCampoDataNascimento());
	    
	}

	@When("clicar no checkbox autorizando")
	public void clicar_no_checkbox_autorizando() {
		m.clicar(e.getCheckBoxAutorizo());
	    
	}

	@When("clicar no botao continuar")
	public void clicar_no_botao_continuar() {
		m.clicar(e.getBtnContinuar());
	    
	}

	@Then("valido o texto Prontinho recebemos os seus dados")
	public void valido_o_texto_prontinho_recebemos_os_seus_dados() {
		e.getValidarTexto();
	    
	}
	
	


  //cenario pj
	
	@Given("que acesse o ambiente de testes {string}")
	public void que_acesse_o_ambiente_de_testes1(String string) {
		m.abrirNavegador(string);
	   
	}

	@When("clicar no botão abra sua conta")
	public void clicar_no_botão_abra_sua_conta1() throws InterruptedException {
		m.pausa(5000);
		m.clicar(e.getCampoNomeEmpresa());
	    
	}

	@When("preencher o formulario de abertura de conta {string} {string}")
	public void preencher_o_formulario_de_abertura_de_conta(String nomeEmpresa, String cnpj) throws InterruptedException {
		m.pausa(5000);
		m.preencherCampo(nomeEmpresa,e.getCampoNomeEmpresa());
		m.preencherCampo(cnpj, e.getCnpj());
		m.pausa(5000);
	 
	}
		
	

	@When("clicar no checkbox autorizando")
	public void clicar_no_checkbox_autorizando1() throws InterruptedException {
		
		m.clicar(e.getCheckBoxAutorizo2());			
		m.pausa(5000);
	}

	@When("clicar no botao continuar")
	public void clicar_no_botao_continuar1() throws InterruptedException {
		m.pausa(5000);
		m.clicar(e.getBtnContinuar2());
		m.pausa(5000);
	
	}

	
	

	
	




	

}

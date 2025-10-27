package Elemento;

import org.openqa.selenium.By;

public class Elemento {
	private By btnAbraSuaConta = By.xpath("//button[@title='Abra sua conta']");
	private By clickCoocke = By.xpath("//button[@id='onetrust-accept-btn-handler']");
	private By campoNome = By.id("nome");
	private By campoTelefone = By.id("celular");
	private By campoEmail = By.id("email");
	private By campoCpf = By.id("cpf");
	private By campoDataNascimento = By.id("dataNascimento");
	private By checkBoxAutorizo = By.xpath("//label[@for='conta-digital-pf']");
	private By btnContinuar = By.xpath("//button[@type='submit']");
	private By validarTexto = By.xpath("body > div.sc-fqkvVR.eMDHOt > div.sc-dtBdUo.eMbyIA > div > p.sc-cPiKLX.egBLiq");
	
	private By campoEmpresa = By.xpath("#root > div > div.styles__TextContainer-sc-13f7eh6-2.etKItE > div.sc-aXZVg.eUmHpo > div > button:nth-child(1)");
	private By campoNomeEmpresa = By.id("nome");
	private By cnpj = By.id("cnpj");
	private By checkBoxAutorizo2 = By.id("checkbox-terms");
	private By btnContinuar2 = By.xpath("//button[@class='Continuar cadastro']");
	private By emailEmpresa = By.id("email");
	private By btnContinuar3 = By.xpath("body > div.styles__ModalHomeStyle-sc-1u4f4ed-0.khbVdG > form > div.styles__Container-sc-fs5otj-0.gvqxxS > button");
	
	public By getBtnAbraSuaConta() {
		return btnAbraSuaConta;
	}
	public By getClickCoocke() {
		return clickCoocke;
	}
	public By getCampoNome() {
		return campoNome;
	}
	public By getCampoTelefone() {
		return campoTelefone;
	}
	public By getCampoEmail() {
		return campoEmail;
	}
	public By getCampoCpf() {
		return campoCpf;
	}
	public By getCampoDataNascimento() {
		return campoDataNascimento;
	}
	public By getCheckBoxAutorizo() {
		return checkBoxAutorizo;
	}
	public By getBtnContinuar() {
		return btnContinuar;
	}
	public By getValidarTexto() {
		return validarTexto;
	}
	public By getCampoEmpresa() {
		return campoEmpresa;
	}
	public By getCampoNomeEmpresa() {
		return campoNomeEmpresa;
	}
	public By getCnpj() {
		return cnpj;
	}
	public By getCheckBoxAutorizo2() {
		return checkBoxAutorizo2;
	}
	public By getBtnContinuar2() {
		return btnContinuar2;
	}
	public By getEmailEmpres() {
		return emailEmpresa;
	}
	public By getBtnContinuar3() {
		return btnContinuar3;
	}
	
	
	
	

}

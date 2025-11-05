#Author: Rodrigo Teles Gherkin

@tag
Feature: Abertura de conta PF

	@tag1
	Scenario:
		Given que acesse o banco inter
		When clicar no botao abra sua conta
		And preencher o formulario 
		And clicar no checkbox autorizando 
		And clicar no botao continuar 
		Then valido o texto. Prontinho reebemos os seus dados
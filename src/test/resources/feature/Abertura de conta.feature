# Autor: Rodrigo Teles
@tag
Feature: Abertura de conta no Banco Inter

  @formularioaberturadecontapf
  Scenario Outline:: Abertura de conta PF
  Cenario outLine:Validando fluxo de cadastro de abertura de conta


Given que acesse o ambiente de testes "https://inter.co/"
When clicar no botão abra sua conta
And preencher o formulario de abertura de conta <nome> <telefone> <email> <cpf> <Data Nascimento>
And clicar no checkbox autorizando 
And clicar no botao continuar
Then valido o texto Prontinho recebemos os seus dados 

Examples:
|nome		    |telefone	  |email		    |cpf		  |Data Nascimento|
|"Rodrigo Teles"|"11960303789"|"rteles@gmai.com"|"35713303829"|"28/10/1987"	  |
|"Rodrigo Teles"|"11960303789"|"rteles@gmai.com"|"35713303829"|"28/10/2015"	  |

@aberturadecontapj
Scenario Outline:: Abertura de conta PJ
   Cenario outLine:Validando fluxo de cadastro de abertura de conta pj

Given que acesse o ambiente de testes "https://conta-digital-pj.inter.co/login?campanha=LP%20Pj%20Pro"
When clicar no botão abra sua conta
And preencher o formulario de abertura de conta <nome empresa> <cnpj> 
And clicar no checkbox autorizando 
And clicar no botao continuar
And informe seu email
Then valido o texto Autenticacao via e-mail. 

Examples:
|nome empresa		    |cnpj	         |	       
|"Rodrigo Teles"        |"18837785000117"|
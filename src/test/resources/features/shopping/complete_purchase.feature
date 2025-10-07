@compra
Feature: Compra de productos en SauceDemo

  Background:
    Given el actor abre la página de SauceDemo

  @happyPath
  Scenario: Compra exitosa de dos productos
    When se autentica como cliente
    And agrega dos productos al carrito
    And visualiza el carrito
    And completa la compra con nombre "QA", apellido "Automatizador" y codigo postal "EC13026"
    Then debe ver el mensaje de confirmación
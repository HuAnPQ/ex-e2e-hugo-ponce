@compra
Feature: Compra de productos en SauceDemo

  Background:
    Given el actor abre la página de SauceDemo

  @happyPath
  Scenario Outline: Compra exitosa de dos productos
    When se autentica como cliente
    And agrega los productos "<producto1>" y "<producto2>" al carrito
    And visualiza el carrito
    And completa la compra con nombre "QA", apellido "Automatizador" y codigo postal "EC13026"
    Then debe ver el mensaje de confirmación
    Examples:
      | producto1                         | producto2                         |
      | Sauce Labs Backpack               | Sauce Labs Bike Light             |
      | Sauce Labs Backpack               | Sauce Labs Fleece Jacket          |
      | Sauce Labs Bolt T-Shirt           | Sauce Labs Onesie                 |
      | Sauce Labs Onesie                 | Sauce Labs Backpack               |
      | Test.allTheThings() T-Shirt (Red) | Sauce Labs Fleece Jacket          |
      | Sauce Labs Bike Light             | Test.allTheThings() T-Shirt (Red) |

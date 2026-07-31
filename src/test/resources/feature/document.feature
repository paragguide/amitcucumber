Feature: Amazon Shopping
  I want to use this template to test amazon shopping

  @shop @uid
  Scenario: Testing userid
    Given I open browser "chrome" with url "https://www.amazon.in"
    And click on signin link
    When I enter valid userid "paragguide@yahoo.co.in"
    And click submit button
    Then I should get password textbox
  
  @shop @pwd  
  Scenario: Testing password
    Given userid is valid
    When entered valid passord "GaneshShreshth12#&"  
    Then i should login
  
  @shop @search  
  Scenario Outline: Search Products
    Given i am logged in
    When i search for <product> in <price>
    Then shows result
  
  @shop @data1  
  Examples:
   | product | price |
   | Shirt | 500 |
   | Pant | 1700 |
   | Coat | 3000 |
   
   @shop @data2
   Examples:
   | product | price |
   | Mobile | 45000 |
   | Laptop | 120000 |
   
  
Feature: Login functionality

  @login"Testing
  Scenario Outline: Login with valid credentials
    Given user is on login page
    When user logs in with username "<username>" and password "<password>"
    Then user should be directed to the product page.
    And user adds product to cart
    Then user goes to cart


    Examples:
      | username      | password     |
      | standard_user | secret_sauce |

  @addproduct@Testing
  Scenario Outline: User add a product page
    Given user is on login page
    When user logs in with username "<username>" and password "<password>"
    Then user should be directed to the product page.
    And user adds product to cart




    Examples:
      | username      | password     |
      | standard_user | secret_sauce |


 @cart@Regression
  Scenario Outline: User add to cart
    Given user is on login page
    When user logs in with username "<username>" and password "<password>"
    Then user should be directed to the product page.
    And user adds product to cart
    Then user goes to cart



    Examples:
      | username      | password     |
      | standard_user | secret_sauce |











# @Regression
 # Scenario Outline: invalid login


  #  Given user is on login page
   # When user logs in with username "<username>" and password "<password>"
   # Then user should be directed to the product page.

  #Then user should see an error message"<error Message> "


   # Examples:
     # | username        | password     | error Message                                                             |
#      | standard_user   | secret_sauce |                                                                           |
#| invalid_user    | wrong_pass   | Epic sadface: Username and password do not match any user in this service |
 #     |                 | secret_sauce | Epic sadface: Username is required                                        |
  #    | standard_user   |              | Epic sadface: Password is required                                        |
   #   | locked_out_user | secret_sauce | Epic sadface: Username and password do not match any user in this service |
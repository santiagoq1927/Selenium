Feature: Login

    Background: Precondition login
        Given The user navigate to login page

    @regression
    Scenario Outline: Invalid credentials
        When The user fill the credentials <username> with password <password>
        Then Show a message <message>
    Examples:
        | username              |       password     |                                  message                                    |   
        | "locked_out_user"     | "secret_sauce"     | "Epic sadface: Sorry, this user has been locked out."                       |
        | "locked_out_user3"    | "secret_sauce"     | "Epic sadface: Username and password do not match any user in this service" |


    @regression
    Scenario: Verify UI
        Then The user verify that UI contains the correct elements

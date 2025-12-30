Scenario: Test Login page


Scenario01: Login Sucess
    Given I acess the homepage login
    When I put username and password
    And click in login button
    Then I should logged into secure area

Scenario02: Login Without Sucess
    Given I acess the homepage login
    When I put username and wrong password
    And click in login button
    Then I not should logged into secure area
    And I should validate the message of invalid password

Scenario03: Login Without Sucess
    Given I acess the homepage login
    When I put wrong username and password
    And click in login button
    Then I not should logged into secure area
    And I should validate the message of invalid username

Scenario04: Login Without Sucess
    Given I acess the homepage login
    When I put wrong username and wrong password
    And click in login button
    Then I not should logged into secure area


BUG REPORT


Title: The button login it not works when insert username and passeord correctely

Severity: Critical

Steps to reproduce:

    Expected result:

        Given I acess the homepage login
        When I put username and password correctly
        And click in login button
        Then I should logged into secure area

    Actual result:
        The user not logged into in secure area
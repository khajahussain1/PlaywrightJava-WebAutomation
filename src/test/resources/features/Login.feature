Feature: login functionality

#  Background: Login to the app
#    Given User is on login page
#
#
#    @Login_Smoke_Test
#    Scenario Outline: Verify login with different credentials
#      Given User is on login page
#      When User enter username "<username>" and password "<password>"
#      And User clicks on Login button
#      Then User should see "<result>"
#
#      Examples:
#        |username|password|result            |
#        |admin    admin123  Login Successfull
#        |user1    wrong123  Login Faild
#        |test1    test123   Login Successfull



  @Login_Smoke_Test
  Scenario: Create Multiple Users
    When User creates following users
      | username | password |
      | admin    | Admin    |
      | jhon     | User     |
      | david    | User     |
      | admin    | admin123 |

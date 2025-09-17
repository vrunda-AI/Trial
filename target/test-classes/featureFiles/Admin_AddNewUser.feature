Feature: Admin-Adding new user
Scenario: to varify Admin can add new user successfully With all field data

When user should be logged in
And Click on Admin Module
And User Click on Add Btn to add user
When The user selects user role "ESS"
And The user enters employee name "Aparna P S"
And The user enters username "Narendra"
And The user selects status "Enabled"
And The user enters password "Password123!"
And The user confirms password "Password123!"
And The user clicks the Save button
#Then A success message should be displayed
Then The new user "Narendra" should appear in the user list
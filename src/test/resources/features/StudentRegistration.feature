Feature: Student Registration Form

Scenario: Fill student registration form

Given user opens the registration page
When user enters student details from excel
And user uploads profile photo
And user selects subjects
And user selects hobbies
And user submits the form
Then user should see confirmation message
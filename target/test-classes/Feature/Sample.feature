Feature: Validate  the Reques website

Scenario: validate the GET Request
Given User as a given baseUri
When User enter with queryparameter
And User creates the response object
Then User validate from statuscode and jsonbody

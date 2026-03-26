Feature: Amazon End-to-End Product Search and UI Validation
  As a user
  I want to verify Amazon's homepage, search for a product,
  Check the search results, and validate the product page
  So that the UI and functionality are correct

  Scenario: Full user journey on Amazon
    # ---------- Step 1: Home Page ----------
    Given I am on the Amazon homepage
    Then I should see all homepage UI elements are displayed

    # ---------- Step 2: Search ----------
    When I search for "Toy"
    Then I should see search results page UI elements
    And I should see search results containing "Toy"

    # ---------- Step 3: Click on first product ----------
    When I click on the first product from search results
    Then I should see the Product Page UI elements
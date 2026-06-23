/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.specs

import org.scalatest.BeforeAndAfterAll
import uk.gov.hmrc.selenium.webdriver.Driver
import uk.gov.hmrc.ui.pages.{ AuthChoicePage, AuthStubPage, FormTemplatesPage, StrideStubPage, UnauthorisedPage }
import uk.gov.hmrc.ui.utils.{ AllTests, Configuration, SeededForm, TestDataSetup }

class StrideAuthSpec extends BaseSpec with BeforeAndAfterAll {

  private var seededForms: Seq[SeededForm] = Seq.empty

  private val formsUrl = s"${Configuration.adminFrontendBaseUrl}/forms"

  override def beforeAll(): Unit =
    seededForms = TestDataSetup.seedForms()

  Feature("Stride authentication") {

    Scenario("A user can sign in via Stride and access the Form Templates page", AllTests) {
      Given("the user navigates to the forms page without an active session")
      Driver.instance.get(formsUrl)

      Then("the user is redirected to the auth choice page")
      AuthChoicePage.pageHeading should be("Sign in")

      When("the user clicks 'Sign in with Stride'")
      AuthChoicePage.clickStride()

      Then("the user is redirected to the Stride IdP stub login form")
      StrideStubPage.pageHeading should be("Stride Identity Provider Login Stub")

      When("the user fills in the login form with the correct role")
      StrideStubPage.fillAndSubmit(
        givenName = "Test",
        surname   = "User",
        pid       = "test-pid",
        role      = "gform-stats-user"
      )

      Then("the user is redirected to the Form Templates page")
      FormTemplatesPage.pageHeading should be("Form Templates")
    }

    Scenario("A user signing in via Stride with an incorrect role sees an error page", AllTests) {
      Given("the user navigates to the forms page without an active session")
      Driver.instance.get(formsUrl)

      Then("the user is redirected to the auth choice page")
      AuthChoicePage.pageHeading should be("Sign in")

      When("the user clicks 'Sign in with Stride'")
      AuthChoicePage.clickStride()

      Then("the user is redirected to the Stride IdP stub login form")
      StrideStubPage.pageHeading should be("Stride Identity Provider Login Stub")

      When("the user fills in the login form with an unrecognised role")
      StrideStubPage.fillAndSubmit(
        givenName = "Test",
        surname   = "User",
        pid       = "test-pid",
        role      = "wrong-role"
      )

      Then("the user sees the unauthorised page")
      UnauthorisedPage.pageHeading should be("You can't access this service with this account")
    }

    Scenario("A user can sign in via Internal Auth (HMRC account) from the choice page", AllTests) {
      Given("the user navigates to the forms page without an active session")
      Driver.instance.get(formsUrl)

      Then("the user is redirected to the auth choice page")
      AuthChoicePage.pageHeading should be("Sign in")

      When("the user clicks 'Sign in with your HMRC account'")
      AuthChoicePage.clickInternalAuth()

      Then("the user is redirected to the internal-auth sign-in stub")
      AuthStubPage.fillAndSubmit(principal = "test-user")

      Then("the user is redirected to the Form Templates page")
      FormTemplatesPage.pageHeading should be("Form Templates")
    }
  }
}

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
import uk.gov.hmrc.ui.pages.{AuthStubPage, FormStatsPage, FormTemplatesPage}
import uk.gov.hmrc.ui.utils.{AllTests, Configuration, SeededForm, TestDataSetup}
import java.util.UUID

class GformStatsSpec extends BaseSpec with BeforeAndAfterAll {

  private var seededForms: Seq[SeededForm] = Seq.empty

  override def beforeAll(): Unit =
    seededForms = TestDataSetup.seedForms()

  Feature("Form Templates page") {

    Scenario("The page heading and filter are displayed", AllTests) {
      Given("a user signs in with the service permission and is redirected to the forms page")
      AuthStubPage.signIn(principal = "test-user", redirectUrl = Configuration.internalAuthCallbackUrl)

      Then("the page heading is 'Form Templates'")
      FormTemplatesPage.pageHeading should be("Form Templates")

      And("the filter input is visible")
      FormTemplatesPage.filterInputIsDisplayed should be(true)
    }

    Scenario("All seeded form templates appear in the table", AllTests) {
      Given("a user signs in with the service permission and is redirected to the forms page")
      AuthStubPage.signIn(principal = "test-user", redirectUrl = Configuration.internalAuthCallbackUrl)

      Then("all three seeded template IDs are listed in the table")
      val ids = FormTemplatesPage.templateIds
      seededForms.foreach { form =>
        ids should contain(form.formTemplateId)
      }

      And("all three seeded template names are listed in the table")
      val names = FormTemplatesPage.templateNames
      seededForms.foreach { form =>
        names should contain(form.formTemplateName)
      }
    }
  }

  Feature("Form Stats page") {

    Scenario("The stats page shows correct aggregate data for a seeded form template", AllTests) {
      val formA = seededForms.head

      Given(s"a user signs in and navigates to the forms list")
      AuthStubPage.signIn(principal = "test-user", redirectUrl = Configuration.internalAuthCallbackUrl)

      When(s"the user clicks the link for '${formA.formTemplateId}'")
      FormTemplatesPage.clickTemplate(formA.formTemplateId)

      Then("the page heading is the form template name")
      FormStatsPage.pageHeading should be(formA.formTemplateName)

      And("the template ID is shown in the page body")
      FormStatsPage.templateIdText should include(formA.formTemplateId)

      And("the '90 days' badge is shown")
      FormStatsPage.periodBadgeText should be("Last 90 days")

      And("the created count matches the seeded value")
      FormStatsPage.createdCount should be(formA.createdCount.toString)

      And("the in-progress count matches the seeded value")
      FormStatsPage.inProgressCount should be(formA.inProgressCount.toString)

      And("the submissions-by-destination table matches the seeded values")
      val table = FormStatsPage.submissionsTable
      formA.submissionsByDestination.foreach { case (dest, count) =>
        table.get(dest) should be(Some(count.toString))
      }
    }
  }

  Feature("404 error page") {

    Scenario("Navigating to a stats page for a non-existent template shows an error page", AllTests) {
      val nonExistentId  = s"ui-test-nonexistent-${UUID.randomUUID().toString.take(8)}"
      val nonExistentUrl = s"${Configuration.adminFrontendBaseUrl}/stats/$nonExistentId"

      Given(s"a user signs in and is redirected to a stats page for a template that has no data")
      AuthStubPage.signIn(principal = "test-user", redirectUrl = Configuration.internalAuthCallbackUrl)
      Driver.instance.get(nonExistentUrl)

      Then("the stats summary list is not present")
      FormStatsPage.statsContentMissing should be(true)
    }
  }
}

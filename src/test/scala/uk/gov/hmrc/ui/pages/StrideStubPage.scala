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

package uk.gov.hmrc.ui.pages

import org.openqa.selenium.By
import uk.gov.hmrc.ui.utils.Configuration

object StrideStubPage extends BasePage {

  def pageHeading: String =
    textWhenVisible(By.cssSelector("h1.govuk-heading-l"))

  def signIn(
    givenName: String = "Test",
    surname: String = "User",
    pid: String = "test-pid",
    role: String = "gform-stats-user"
  ): Unit =
    get(Configuration.strideIdpStubUrl + "/auth-request")

    // Wait for the page to load - the stub renders after SAML processing
    // Instead navigate via the auth flow: get the service, which redirects through stride

  /** Signs in via Stride by going through the full auth redirect flow.
    *
    * Call this after [[AuthChoicePage.clickStride()]] has redirected the browser to the stride-idp-stub login form.
    * This method fills in the form on the already-loaded stub page.
    */
  def fillAndSubmit(
    givenName: String = "Test",
    surname: String = "User",
    pid: String = "test-pid",
    role: String = "gform-stats-user"
  ): Unit = {
    textWhenVisible(By.cssSelector("h1.govuk-heading-l"))
    sendKeys(By.id("usersGivenName"), givenName)
    sendKeys(By.id("usersSurname"), surname)
    sendKeys(By.id("pid"), pid)
    sendKeys(By.id("roles"), role)
    clickWhenClickable(By.id("continue-button"))
  }
}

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

object AuthStubPage extends BasePage {

  def signIn(principal: String, redirectUrl: String, withPermission: Boolean = true): Unit = {
    get(Configuration.authStubUrl)

    sendKeys(By.id("principal"), principal)
    sendKeys(By.id("redirectUrl"), redirectUrl)

    if (withPermission) {
      sendKeys(By.id("permissions_0_resourceTypes"), "gform-stats-admin-frontend")
      sendKeys(By.id("permissions_0_resourceLocations"), "*")
      sendKeys(By.id("permissions_0_actions"), "*")
    }

    click(By.cssSelector("[name='fake-sign-in-btn']"))
  }

  /** Fill in and submit the auth stub form when already on the page (redirectUrl is pre-filled from the continue
    * param).
    */
  def fillAndSubmit(principal: String, withPermission: Boolean = true): Unit = {
    sendKeys(By.id("principal"), principal)
    sendKeys(By.id("redirectUrl"), Configuration.internalAuthCallbackUrl)

    if (withPermission) {
      sendKeys(By.id("permissions_0_resourceTypes"), "gform-stats-admin-frontend")
      sendKeys(By.id("permissions_0_resourceLocations"), "*")
      sendKeys(By.id("permissions_0_actions"), "*")
    }

    click(By.cssSelector("[name='fake-sign-in-btn']"))
  }
}

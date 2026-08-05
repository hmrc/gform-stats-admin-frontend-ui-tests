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

object AuthChoicePage extends BasePage {

  def pageHeading: String =
    textWhenVisible(By.cssSelector("h1.govuk-heading-xl"))

  def clickStride(): Unit =
    clickWhenClickable(By.id("stride-sign-in-btn"))

  def clickInternalAuth(): Unit =
    clickWhenClickable(By.id("internal-auth-sign-in-btn"))
}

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

import java.time.Duration
import org.openqa.selenium.By
import org.openqa.selenium.support.ui.{ExpectedConditions, WebDriverWait}
import uk.gov.hmrc.selenium.webdriver.Driver
import scala.jdk.CollectionConverters.*

object FormTemplatesPage extends BasePage {

  private val waitTimeoutSeconds = 10

  private def waitForRows(rowSelector: String): List[String] = {
    val wait        = WebDriverWait(Driver.instance, Duration.ofSeconds(waitTimeoutSeconds))
    val rowsLocator = By.cssSelector(rowSelector)
    wait.until(ExpectedConditions.presenceOfElementLocated(rowsLocator))
    Driver.instance
      .findElements(rowsLocator)
      .asScala
      .map(_.getText.trim)
      .toList
  }

  def pageHeading: String =
    textWhenVisible(By.cssSelector("h1.govuk-heading-xl"))

  def templateIds: List[String] =
    waitForRows("#form-templates-table .form-template-row td:first-child a")

  def templateNames: List[String] =
    waitForRows("#form-templates-table .form-template-row td:nth-child(2)")

  def filterInputIsDisplayed: Boolean =
    WebDriverWait(Driver.instance, Duration.ofSeconds(waitTimeoutSeconds))
      .until(ExpectedConditions.visibilityOfElementLocated(By.id("filter-input")))
      .isDisplayed

  def clickTemplate(formTemplateId: String): Unit =
    clickWhenClickable(By.linkText(formTemplateId))
}

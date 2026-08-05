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
import uk.gov.hmrc.selenium.webdriver.Driver
import scala.jdk.CollectionConverters.*

object FormStatsPage extends BasePage {

  def pageHeading: String =
    textWhenVisible(By.cssSelector("h1.govuk-heading-xl"))

  def templateIdText: String =
    getText(By.cssSelector("p.govuk-body.govuk-\\!-font-weight-bold"))

  def periodBadgeText: String =
    getText(By.cssSelector("strong.govuk-tag"))

  // Returns the value from the summary list row whose key matches the given label text
  private def summaryValue(keyText: String): String = {
    val rows = Driver.instance.findElements(By.cssSelector(".govuk-summary-list__row")).asScala
    rows
      .find(row => row.findElement(By.cssSelector("dt")).getText.trim == keyText)
      .map(row => row.findElement(By.cssSelector("dd")).getText.trim)
      .getOrElse(throw new NoSuchElementException(s"Summary list row not found for key: $keyText"))
  }

  def createdCount: String    = summaryValue("Creations (starts)")
  def inProgressCount: String = summaryValue("Saved in progress")

  // Returns a map of destination → count from the submissions table
  def submissionsTable: Map[String, String] = {
    val rows = Driver.instance
      .findElements(By.cssSelector("table.govuk-table tbody tr"))
      .asScala
    rows.map { row =>
      val cells = row.findElements(By.cssSelector("td")).asScala
      cells(0).getText.trim -> cells(1).getText.trim
    }.toMap
  }

  // True when the stats summary list is absent — used to verify the error page on a 404 response
  def statsContentMissing: Boolean =
    Driver.instance.findElements(By.cssSelector(".govuk-summary-list")).isEmpty
}

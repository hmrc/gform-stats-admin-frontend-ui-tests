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

package uk.gov.hmrc.ui.utils

import java.net.URI
import java.net.http.{ HttpClient, HttpRequest, HttpResponse }
import java.net.http.HttpRequest.BodyPublishers
import java.net.http.HttpResponse.BodyHandlers
import java.util.UUID

// A form template seeded for a single test run
case class SeededForm(
  formTemplateId: String,
  formTemplateName: String,
  createdCount: Int,
  inProgressCount: Int,
  submissionsByDestination: Map[String, Int]
)

object TestDataSetup {

  // Seed 3 uniquely-named form templates and return them
  def seedForms(): Seq[SeededForm] = {
    val suffix = UUID.randomUUID().toString.take(8)
    val client = HttpClient.newHttpClient()

    val formA = SeededForm(
      formTemplateId           = s"ui-test-form-a-$suffix",
      formTemplateName         = s"UI Test Form A $suffix",
      createdCount             = 3,
      inProgressCount          = 0,
      submissionsByDestination = Map("DMS" -> 2)
    )

    val formB = SeededForm(
      formTemplateId           = s"ui-test-form-b-$suffix",
      formTemplateName         = s"UI Test Form B $suffix",
      createdCount             = 5,
      inProgressCount          = 2,
      submissionsByDestination = Map("HMRC email" -> 3)
    )

    val formC = SeededForm(
      formTemplateId           = s"ui-test-form-c-$suffix",
      formTemplateName         = s"UI Test Form C $suffix",
      createdCount             = 2,
      inProgressCount          = 2,
      submissionsByDestination = Map.empty
    )

    seedForm(client, formA)
    seedForm(client, formB)
    seedForm(client, formC)

    Seq(formA, formB, formC)
  }

  private def seedForm(client: HttpClient, form: SeededForm): Unit = {
    // created events
    for (_ <- 1 to form.createdCount)
      postEvent(client, createdEvent(form.formTemplateId, form.formTemplateName))

    // submission events — one per destination per count
    for ((destination, count) <- form.submissionsByDestination; _ <- 1 to count)
      postEvent(client, submittedEvent(form.formTemplateId, form.formTemplateName, destination))

    // deleted events to balance inProgressCount
    val submittedTotal = form.submissionsByDestination.values.sum
    val deletedCount   = form.createdCount - submittedTotal - form.inProgressCount
    for (_ <- 1 to deletedCount)
      postEvent(client, deletedEvent(form.formTemplateId, form.formTemplateName))
  }

  private def postEvent(client: HttpClient, body: String): Unit = {
    val url     = s"${Configuration.gformStatsBaseUrl}/events"
    val request = HttpRequest
      .newBuilder()
      .uri(URI.create(url))
      .header("Content-Type", "application/json")
      .POST(BodyPublishers.ofString(body))
      .build()
    val response: HttpResponse[String] = client.send(request, BodyHandlers.ofString())
    assert(
      response.statusCode() == 201,
      s"Expected 201 from POST $url but got ${response.statusCode()}. Body: ${response.body()}"
    )
  }

  private def createdEvent(id: String, name: String): String =
    s"""{"formTemplateId":"$id","formTemplateName":"$name","eventType":"created"}"""

  private def submittedEvent(id: String, name: String, destination: String): String =
    s"""{"formTemplateId":"$id","formTemplateName":"$name","eventType":"submitted","destinations":["$destination"]}"""

  private def deletedEvent(id: String, name: String): String =
    s"""{"formTemplateId":"$id","formTemplateName":"$name","eventType":"deleted"}"""
}

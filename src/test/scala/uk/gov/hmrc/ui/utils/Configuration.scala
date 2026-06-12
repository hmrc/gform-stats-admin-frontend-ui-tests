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

import com.typesafe.config.ConfigFactory

object Configuration {

  private val config      = ConfigFactory.load()
  private val environment = sys.props.getOrElse("environment", config.getString("environment"))
  private val env         = config.getConfig(environment)

  private def serviceUrl(serviceName: String): String = {
    val servicesConfig = env.getConfig("services")
    val host           = servicesConfig.getString("host")
    val serviceConfig  = servicesConfig.getConfig(serviceName)
    val route          = serviceConfig.getString("productionRoute")
    if (serviceConfig.hasPath("port"))
      s"$host:${serviceConfig.getInt("port")}$route"
    else
      s"$host$route"
  }

  val adminFrontendBaseUrl: String    = serviceUrl("gform-stats-admin-frontend")
  val gformStatsBaseUrl: String       = serviceUrl("gform-stats")
  val authStubUrl: String             = serviceUrl("internal-auth") + "/sign-in"
  val strideIdpStubUrl: String        = serviceUrl("stride-idp-stub")
  val internalAuthCallbackUrl: String = adminFrontendBaseUrl + "/auth/callback/internal-auth"

}

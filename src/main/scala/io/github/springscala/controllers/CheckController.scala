package io.github.springscala.controllers

import io.github.springscala.controllers.CheckController.{CheckBody, CheckResponse}
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping(Array("/api"))
class CheckController {

  @PostMapping(
    path = Array("/check/{company}/{sdo}"),
    produces = Array(MediaType.APPLICATION_JSON_VALUE))
  def check(
             @PathVariable company: String,
             @PathVariable sdo: String,
             @RequestBody body: CheckBody
           ): CheckResponse =
    company match {
      case "freshmag" if sdo == "090" && body.data.nonEmpty =>
        CheckResponse("Check passed", true)
      case _ =>
        CheckResponse("Check failed", false)
    }
}

object CheckController {
  case class CheckResponse(message: String, checkResult: Boolean)

  case class CheckBody(data: String)
}

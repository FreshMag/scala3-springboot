package io.github.springscala.controllers

import io.github.springscala.controllers.CheckController.{CheckBody, CheckResponse}
import io.github.springscala.domain.api.UserResponse
import io.github.springscala.service.UserService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.{MediaType, ResponseEntity}
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping(Array("/api"))
class CheckController @Autowired() (
                                   private val userService: UserService
                                   ) {

  @PostMapping(
    path = Array("/check/{company}/{sdo}"),
    produces = Array(MediaType.APPLICATION_JSON_VALUE))
  def check(
             @PathVariable company: String,
             @PathVariable sdo: String,
             @RequestBody body: CheckBody
           ): CheckResponse =
    company match {
      case "comp1" if sdo == "090" && body.data.nonEmpty =>
        CheckResponse("Check passed", true)
      case _ =>
        CheckResponse("Check failed", false)
    }


  @GetMapping(
    path = Array("/users")
  )
  def getUsers: ResponseEntity[List[UserResponse]] =
    userService.findAll().map(u => UserResponse(u.id, u.name, u.email)) match
      case Nil => ResponseEntity.notFound().build()
      case users => ResponseEntity.ok(users)

}

object CheckController {
  case class CheckResponse(message: String, checkResult: Boolean)

  case class CheckBody(data: String)
}

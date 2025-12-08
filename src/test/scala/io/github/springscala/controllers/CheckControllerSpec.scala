package io.github.springscala.controllers

import io.github.springscala.controllers.CheckController.{CheckBody, CheckResponse}
import io.github.springscala.{Application, ScalaTestSpring}
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers.shouldBe
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.http.MediaType
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import tools.jackson.databind.ObjectMapper

@SpringBootTest(classes = Array(classOf[Application]))
@AutoConfigureMockMvc
@ActiveProfiles(Array("test"))
class CheckControllerSpec extends ScalaTestSpring{
  @Autowired
  val mockMvc: MockMvc = null

  @Autowired
  val objectMapper: ObjectMapper = null

  behavior of "CheckController"
  
  it should "check correctly" in {
    val result = mockMvc.perform(
      post("/api/check/comp1/090")
        .contentType(MediaType.APPLICATION_JSON_VALUE)
        .content(objectMapper.writeValueAsString(CheckBody("example data")))
        .accept(MediaType.APPLICATION_JSON)
    )

    result.andExpect(status().isOk)

    val body = result.andReturn().getResponse.getContentAsString
    val response = objectMapper.readValue(body, classOf[CheckResponse])
    response.checkResult shouldBe true
    response.message shouldBe "Check passed"
  }
}

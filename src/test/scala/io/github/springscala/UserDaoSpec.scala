package io.github.springscala

import io.github.springscala.dao.UserDao
import io.github.springscala.domain.model.User
import org.junit.jupiter.api.Assertions.{assertEquals, assertThrows}
import org.junit.jupiter.api.Test
import org.scalatest.matchers.must.Matchers.be
import org.scalatest.matchers.should.Matchers.{an, shouldBe}
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.dao.IncorrectUpdateSemanticsDataAccessException
import org.springframework.test.context.ActiveProfiles

import java.util.UUID

@SpringBootTest(
  classes = Array(classOf[Application])
)
@AutoConfigureMockMvc
@ActiveProfiles(Array("test"))
class UserDaoSpec extends ScalaTestSpring {
  @Autowired
  val userDao: UserDao = null

  behavior of "UserDao"

  it should "InsertUsersAndFilterByName" in {
    userDao.save(User(name = "John"))
    userDao.save(User(name = "Jane"))
    userDao.save(User(name = "Mary"))

    val user1 = userDao.findByName("John")
    val user2 = userDao.findByName("Jane")
    val user3 = userDao.findByName("Mary")

    user1.head.name shouldBe "John"
    user2.head.name shouldBe "Jane"
    user3.head.name shouldBe "Mary"
  }


  it should "UpdateUser" in {
    val user = userDao.save(User(name = "John"))
    val updatedUser = userDao.save(user.copy(name = "Jane"))

    updatedUser.name shouldBe "Jane"
  }


  it should "FailTryingToUpdateUserThatDoesntExists" in {
    an [IncorrectUpdateSemanticsDataAccessException] should be thrownBy:
      userDao.save(User(id = UUID.randomUUID(), name = "John"))
  }

}
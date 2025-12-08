package io.github.springscala.service

import io.github.springscala.dao.UserDao
import io.github.springscala.domain.model.User
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class UserService @Autowired() (
                                 private val userDao: UserDao
                               ){

  def findAll(): List[User] = {
    userDao.findAll()
  }

}

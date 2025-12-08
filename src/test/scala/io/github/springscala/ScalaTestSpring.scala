package io.github.springscala

import org.scalatest.BeforeAndAfterAll
import org.scalatest.flatspec.AnyFlatSpec
import org.springframework.test.context.TestContextManager

trait ScalaTestSpring extends AnyFlatSpec with BeforeAndAfterAll {
  private val testContextManager = new TestContextManager(this.getClass)

  override def beforeAll(): Unit = {
    super.beforeAll()
    testContextManager.prepareTestInstance(this)
  }
}

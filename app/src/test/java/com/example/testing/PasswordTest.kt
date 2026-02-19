package com.example.testing

import org.junit.Assert.*

import org.junit.Before
import org.junit.Test

 class PasswordTest {

  lateinit var helper:Helper
  @Before
  fun setUp() {
   helper=Helper()
  }

  @Test
  fun isPassword() {
   val result =helper.isPassword("Hello")
   val result1 =helper.isPassword("Passme123")
   val result2 =helper.isPassword("BlackCatBLueDog")
   val result3 =helper.isPassword(null)
   assertEquals(false,result)
   assertEquals(true,result1)
   assertEquals(true,result2)
   assertEquals(false,result3)
  }
 }
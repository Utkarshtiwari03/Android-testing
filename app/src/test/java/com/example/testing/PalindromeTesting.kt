package com.example.testing

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class PalindromeTesting {

    lateinit var helper: Helper

    @Before
    fun setUp(){
        helper = Helper()
        println("Before every test case")
    }

    @Test
    fun tearDown() {
        println("After Every Test Case")
    }

    @Test
    fun isPalindrome(){
        //Arrange

        //Act
        val result=helper.isPalindrome("Hello")
        val result1=helper.isPalindrome("label")
        val result2=helper.isPalindrome("level")
        //Assert
        assertEquals(false,result)
        assertEquals(false,result1)
        assertEquals(true,result2)
    }
}
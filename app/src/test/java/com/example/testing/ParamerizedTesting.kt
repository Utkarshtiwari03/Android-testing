package com.example.testing

import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import org.junit.runners.Parameterized.Parameters

@RunWith(value = Parameterized::class)
class ParamerizedTesting(val inputValue:String?,val expectedValue:Boolean) {

    @Test
    fun paramTesting(){
        val helper=Helper()
        val result=helper.isPassword(inputValue)
        assertEquals(expectedValue,result)
    }

    companion object{
        @JvmStatic
        @Parameters(name=" Is {0} valid password {1}")
        fun data():List<Array<Any?>>{
            return listOf(
                arrayOf("Hello",false),
                arrayOf("Passme@123",true),
                arrayOf(null,false),
                arrayOf("",false),
                arrayOf("abcdefghijklmnopqrstuvwxyz",false)
            )
        }
    }

}
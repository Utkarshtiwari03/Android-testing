package com.example.testing

class Helper {

    fun isPalindrome(str:String):Boolean{
        for(i in 0 until str.length){
            if(str[i]!=str[str.length-i-1]){
                return false
            }
        }
        return true
    }

    fun isPassword(str: String?):Boolean{
        if(str==null || str?.length!! <6 || str?.length!!>15){
            return false
        }
        return true
    }
}
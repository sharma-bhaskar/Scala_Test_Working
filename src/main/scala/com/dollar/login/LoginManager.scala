package com.dollar.login

import sun.security.util.Password

import scala.collection.immutable.HashMap

class LoginManager (val userRepo : HashMap[String,String]) {
  def login(username:String,password: String) : Boolean = {
    if(password.isEmpty) throw new RuntimeException("Password Emtpy")

    if (!userRepo.contains(username) || !userRepo.get(username).contains(password)) {
      throw new RuntimeException("Invalid User")
    } else {
      true
    }
  }

}

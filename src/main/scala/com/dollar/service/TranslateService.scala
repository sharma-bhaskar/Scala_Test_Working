package com.dollar.service

import scala.concurrent.{ExecutionContext, Future}

class TranslateService {

  def call(str:String)(implicit e:ExecutionContext) : Future[String] = Future{
    str match {
      case "hello" => "world"
      case "" => throw new RuntimeException("EmptyString")
    }
  }

}

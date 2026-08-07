object Yapper {

  var greeting: String= ""
  var farewell: String= ""
  def main(args: Array[String]): Unit = {
    println("Hello my fellow memeros")
    say("I love Scala")
  }

  def say(something: String): Unit = {
    println(something)
  }
}
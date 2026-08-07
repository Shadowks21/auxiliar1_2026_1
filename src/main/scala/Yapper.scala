object Yapper {

  var greeting: String= ""
  var farewell: String= ""
  def main(args: Array[String]): Unit = {
    println("Hello my fellow memeros")
    say("How are you today?")
  }

  def say(something: String): Unit = {
    println(something)
  }
}
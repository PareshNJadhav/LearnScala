package lectures.partone

object Functions extends App{

  def aFunction(a:Int,b:String):String = a+" "+b

  def parameterLessFunction():Int = 24

  println(aFunction(1,"string")) // calling a function is also a expression in scala

  parameterLessFunction()// or parameterLessFunction in scala 2 no need of brackets if parameterless
}

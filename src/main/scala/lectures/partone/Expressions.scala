package lectures.partone

object Expressions extends App {

  val x = 1+2 //Expression
  println(x)
  println(x.getClass)

  println(f"math expresion: ${+2+3*4}") //math expression, multiplication first then addition
  // inclues +,-,*,/, << >> >>>

  println(s"boolean expression: ${(1 == x)}")// expression evaluates to boolean
  //== != >= <= > <

  println(s"negate expression: ${!(1 == x)}") // logical negations
  // ! && ||

  var aVariable = 12
  aVariable +=11 // +=, -=, *=, /= so there all are side effects

  println("side effects expression: "+aVariable)

  //instructions vs expressions

  //instruction - we tell computer to do. print,assign variable, compute something ( Do Something)
  //expression - It something that has value or type (Value)

  //IF Expression -  it returns a value
  val aCondition = true
  val aConditionValue = if (aCondition) 5 else 3
  println("IF Expression example")
  println(aCondition)
  println(if (aCondition) 5 else 3)

  //AVOID Looping in Scala, below is just example

  var i = 0
  val aWhile = while (i<10) {
    println(i)
    i+=1
  }

  //Everything in scala is expression, except defination of class or package

  val aWeirdvalue = aVariable=3 //Unit as it does not return anything
  println(aWeirdvalue) // Unit is () in value

  //Side effects : println(), while loop, reassignment, etc are side effects and
  // in scala they are expressions all returning unit


  //code blocks

  // type of code block is defined based on last expression in the block
  val codeBlocks = {
    val a = 10
    val b =20

    if (a>b) "Hi" else "goodbye"
//    val z =100
//    z
  }


  // Exercise

  // returns boolean
  val someValue ={
    2<3
  }

  val someOtherValue = {
    if (someValue) 10 else 20
    55
  }

  println(someOtherValue)



}

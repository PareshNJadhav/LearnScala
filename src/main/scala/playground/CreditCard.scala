package playground

sealed trait CreditCard {
  import CreditCard.*

  def number: String
  final def isValid:Boolean =
    isInstanceOf[Valid]
  

}

object CreditCard {
  final case class Invalid(number:String) extends CreditCard
  final case class Valid(number: String) extends CreditCard

}



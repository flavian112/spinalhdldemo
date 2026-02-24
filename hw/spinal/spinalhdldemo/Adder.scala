package spinalhdldemo

import spinal.core._

case class Adder() extends Component {
  val io = new Bundle {
    val a = in UInt (8 bits)
    val b = in UInt (8 bits)
    val sum = out UInt (9 bits)
  }

  io.sum := io.a +^ io.b
}

object AdderVerilog extends App {
  Config.spinal.generateVerilog(Adder())
}

object AdderVhdl extends App {
  Config.spinal.generateVhdl(Adder())
}

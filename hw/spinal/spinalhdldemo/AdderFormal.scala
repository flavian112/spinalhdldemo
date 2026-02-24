package spinalhdldemo

import spinal.core._
import spinal.core.formal._

object AdderFormal extends App {
  FormalConfig
    .withBMC(1)
    .doVerify(new Component {
      val dut = FormalDut(Adder())

      assumeInitial(clockDomain.isResetActive)
      
      anyseq(dut.io.a)
      anyseq(dut.io.b)

      val expectedSum = dut.io.a + dut.io.b
      assert(dut.io.sum === expectedSum)
    })
}

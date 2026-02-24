package spinalhdldemo

import spinal.core._
import spinal.core.sim._

object AdderSim extends App {
  Config.sim.compile(Adder()).doSim { dut =>
    dut.clockDomain.forkStimulus(period = 10)

    val testCases = Seq(
      (0, 0, 0),
      (5, 3, 8),
      (255, 1, 256),
      (100, 100, 200),
      (255, 255, 510)
    )

    for ((a, b, expected) <- testCases) {
      dut.io.a #= a
      dut.io.b #= b
      dut.clockDomain.waitSampling()
      
      val result = dut.io.sum.toLong
      println(f"$a + $b = $result (expected $expected)")
      assert(result == expected, f"Failed: $a + $b = $result, expected $expected")
    }
    
    println("All tests passed!")
  }
}

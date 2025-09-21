// ADS I Class Project
// Pipelined RISC-V Core with Hazard Detection and Resolution
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 09/21/2025 by Tharindu Samarakoon (gug75kex@rptu.de)

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

import  core_tile._
import ALUOpT._

class ALUTest extends AnyFlatSpec with ChiselScalatestTester {

"ALU_Tester" should "work" in {
    test(new ALU).withAnnotations(Seq(WriteVcdAnnotation)) { dut =>

        dut.clock.setTimeout(0)

        dut.clock.step(5)             // it is important to wait until the first instruction travelled through the entire pipeline

        dut.io.operandA.poke(10.U)
        dut.io.operandB.poke(10.U)
        dut.io.ALUOp.poke(isADD)
        dut.io.aluResult.expect(20.U)
        dut.clock.step(1)

        dut.io.operandA.poke(20.U)
        dut.io.operandB.poke(10.U)
        dut.io.ALUOp.poke(isSUB)
        dut.io.aluResult.expect(10.U)
        dut.clock.step(1)

        // [TODO] Add tests to cover all operation types and corner cases
           
    }
  }
}

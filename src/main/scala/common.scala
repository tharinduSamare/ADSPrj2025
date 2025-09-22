package core_tile

import chisel3._
import chisel3.experimental.ChiselEnum
import chisel3.util._
import chisel3.util.experimental.loadMemoryFromFile

object ALUOpT extends ChiselEnum {

  val isADD   = Value(0x01.U)
  val isSUB   = Value(0x02.U)
  val isOR    = Value(0x04.U)
  val isSLL   = Value(0x06.U)
  val isSRA   = Value(0x08.U)
  val isPASSB = Value(0x0B.U) // aluResult = operandB

  val invalid = Value(0xFF.U)
}


object opcodeT extends  ChiselEnum {
    val L_type  = Value("b0000011".U) // LOAD (I_type)
    val I_type  = Value("b0010011".U)
    val S_type  = Value("b0100011".U)
    val R_type  = Value("b0110011".U)
    val unimp   = Value("b1110011".U) // Unimplemented (finish of simulation)
}

object aluOpBImmMux extends ChiselEnum {
    val forwardMuxB, imme = Value
}

object memWrOpT extends  ChiselEnum {
    val SW, IDLE = Value
}

object memRdOpT extends ChiselEnum {
    val LW, IDLE = Value
}
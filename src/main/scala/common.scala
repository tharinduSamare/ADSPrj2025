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

object Config {
    val DATA_WIDTH: Int = 32
}
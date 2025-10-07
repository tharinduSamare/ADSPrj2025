// ADS I Class Project
// ALU design
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 23/09/2023 by Tharindu Samarakoon (gug75kex@rptu.de)

/* 
This is a simple ALU design

Inputs : 
    - operandA, operandB : DATA_WIDTH.W size UInt type
    - ALUOp : ALU operation of type ALUOpT() (refer to common.scala)
Output : 
    - aluResult : DATA_WIDTH.W size UInt type

This supports following instructions in RISCV Base Instruction Set
    - ADD
    - SUB
    - OR
    - SLL
    - SRA
    - PASS (pass operandB to aluResult)
 */

package core_tile

import chisel3._
import chisel3.experimental.ChiselEnum
import chisel3.util._
import chisel3.util.experimental.loadMemoryFromFile

import ALUOpT._
import Config._

class ALU extends Module {
    val io = IO(new Bundle {
        // TODO: Add inputs and outputs
    })

    // TODO: Implement the functionality. The default output should be 0xFFFF_FFFF
    // Hint: Try to utilize ALUOpT ChiselEnum from common.scala with conditional statements.

}


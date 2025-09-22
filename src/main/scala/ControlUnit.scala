package core_tile

import chisel3._
import chisel3.experimental.ChiselEnum
import chisel3.util._
import chisel3.util.experimental.loadMemoryFromFile


import ALUOpT._

class ControlUnit extends  Module {
    val io = IO(new Bundle {
        val instr = Input(UInt(32.W))
        val wrEn = Output(UInt(1.W)) // Register file write back enable
        val ALUOp  = Output(ALUOpT())
        val ALUSrcB = Output(aluOpBImmMux()) // ALU srcB Mux controller
        val memRd = Output(memRdOpT())
        val memWr = Output(memWrOpT())
        val memtoReg = Output(UInt(1.W))
    })

    val (opcode, opcode_cast)  = opcodeT.safe(io.instr(6, 0))
    assert(opcode_cast, "Opcode must be a valid one, got 0x%x.", io.instr(6,0))
    val funct3  = io.instr(14, 12)

    // R-Type
    val funct7  = io.instr(31, 25)
    
    io.ALUOp := invalid //default case
    switch(opcode){
        is(opcodeT.R_type){
            when     ((funct3 === "b000".U) && (funct7 === "b0000000".U)) {io.ALUOp := isADD}
            .elsewhen((funct3 === "b000".U) && (funct7 === "b0100000".U)) {io.ALUOp := isSUB}
            .elsewhen((funct3 === "b110".U) && (funct7 === "b0000000".U)) {io.ALUOp := isOR}
            .elsewhen((funct3 === "b001".U) && (funct7 === "b0000000".U)) {io.ALUOp := isSLL}
            .otherwise {io.ALUOp := invalid}
        }
        is(opcodeT.I_type){
            when     ((funct3 === "b000".U)                             ) {io.ALUOp := isADD}
            .elsewhen((funct3 === "b110".U)                             ) {io.ALUOp := isOR}
            .elsewhen((funct3 === "b001".U) && (funct7 === "b0000000".U)) {io.ALUOp := isSLL}
            .elsewhen((funct3 === "b101".U) && (funct7 === "b0100000".U)) {io.ALUOp := isSRA}
            .otherwise {io.ALUOp := invalid}
        }
        is(opcodeT.L_type) { io.ALUOp := isADD} // MemAddr = rs1 + imme
        is(opcodeT.S_type) { io.ALUOp := isADD} // MemAddr = rs1 + imme
    }

    val useImmediate = Wire(UInt(1.W))
    useImmediate := (opcode === opcodeT.I_type) || (opcode === opcodeT.L_type) || (opcode === opcodeT.S_type)

    io.wrEn := (opcode === opcodeT.R_type) || (opcode === opcodeT.I_type) || (opcode === opcodeT.L_type)
    io.ALUSrcB := Mux((useImmediate === 1.U), aluOpBImmMux.imme, aluOpBImmMux.forwardMuxB)
    io.memtoReg := (opcode === opcodeT.L_type)

    when((opcode === opcodeT.L_type) && (funct3 === "b010".U)){
        io.memRd := memRdOpT.LW
    }
    .otherwise{io.memRd := memRdOpT.IDLE}

    when((opcode === opcodeT.S_type) && (funct3 === "b010".U)){
        io.memWr := memWrOpT.SW
    }
    .otherwise{io.memWr := memWrOpT.IDLE}

    when(opcode === opcodeT.unimp){
        printf("Unimplemented opcode (0x73): end of test\n")
    }
}

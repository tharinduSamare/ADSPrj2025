package core_tile

import chisel3._
import chisel3.experimental.ChiselEnum
import chisel3.util._
import chisel3.util.experimental.loadMemoryFromFile

import ALUOpT._

class DMEM_IO extends  Bundle{
    val addr = Input(UInt(32.W))
    val wData = Input(UInt(32.W))
    val wrEn = Input(UInt(1.W))
    val rData = Output(UInt(32.W))
}

class IMEM_IO extends Bundle{
    val PC = Input(UInt(32.W))
    val instr = Output(UInt(32.W))
}

// -----------------------------------------
// Main Class
// -----------------------------------------

class PipelinedRV32Icore extends Module {
    val io = IO(new Bundle {
        val check_res = Output(UInt(32.W))
        val dmem = Flipped(new DMEM_IO)
        val imem = Flipped(new IMEM_IO)
    })

    // Pipeline Registers
    val IFBarrier  = Module(new IFBarrier)
    val IDBarrier  = Module(new IDBarrier)
    val EXBarrier  = Module(new EXBarrier)
    val MEMBarrier = Module(new MEMBarrier)
    val WBBarrier  = Module(new WBBarrier)

    // Pipeline Stages
    val IF  = Module(new IF)
    val ID  = Module(new ID)
    val EX  = Module(new EX)
    val MEM = Module(new MEM)
    val WB  = Module(new WB)

    val RegFile_inst = Module(new RegFile)
    val ControlUnit_inst = Module(new ControlUnit)

    IF.io.instrMem  := io.imem.instr
    io.imem.PC   := IF.io.PCMem

    IFBarrier.io.inInstr  := IF.io.instr
    
    ControlUnit_inst.io.instr := IFBarrier.io.outInstr
    
    ID.io.instr               := IFBarrier.io.outInstr
    ID.io.regFileReq_A        <> RegFile_inst.io.req_1
    ID.io.regFileReq_B        <> RegFile_inst.io.req_2
    ID.io.regFileResp_A       <> RegFile_inst.io.resp_1
    ID.io.regFileResp_B       <> RegFile_inst.io.resp_2
    
    IDBarrier.io.inOperandA   := ID.io.operandA
    IDBarrier.io.inOperandB   := ID.io.operandB
    IDBarrier.io.inImme       := ID.io.imme
    IDBarrier.io.inRD         := ID.io.rd
    IDBarrier.io.inWrEn       := ControlUnit_inst.io.wrEn
    IDBarrier.io.inALUOp      := ControlUnit_inst.io.ALUOp
    IDBarrier.io.inAluSrcB    := ControlUnit_inst.io.ALUSrcB
    IDBarrier.io.inMemRd      := ControlUnit_inst.io.memRd
    IDBarrier.io.inMemWr      := ControlUnit_inst.io.memWr
    IDBarrier.io.inMemtoReg   := ControlUnit_inst.io.memtoReg

    EX.io.ALUOp     := IDBarrier.io.outALUOp
    EX.io.ALUSrcB   := IDBarrier.io.outAluSrcB
    EX.io.imme      := IDBarrier.io.outImme
    EX.io.operandA  := IDBarrier.io.outOperandA
    EX.io.operandB  := IDBarrier.io.outOperandB

    EXBarrier.io.inAluResult  := EX.io.aluResult
    EXBarrier.io.inRD         := IDBarrier.io.outRD
    EXBarrier.io.inMemWrData  := EX.io.operandB // output of forward mux
    EXBarrier.io.inMemRd      := IDBarrier.io.outMemRd
    EXBarrier.io.inMemWr      := IDBarrier.io.outMemWr
    EXBarrier.io.inMemtoReg   := IDBarrier.io.outMemtoReg
    EXBarrier.io.inWrEn       := IDBarrier.io.outWrEn

    MEM.io.addr         := EXBarrier.io.outAluResult
    MEM.io.memRd        := EXBarrier.io.outMemRd
    MEM.io.memWr        := EXBarrier.io.outMemWr
    MEM.io.writeData    := EXBarrier.io.outMemWrData
    io.dmem <> MEM.io.dmem

    MEMBarrier.io.inAluResult := EXBarrier.io.outAluResult
    MEMBarrier.io.inMemData   := MEM.io.readData
    MEMBarrier.io.inRD        := EXBarrier.io.outRD
    MEMBarrier.io.inWrEn      := EXBarrier.io.outWrEn
    MEMBarrier.io.inMemtoReg  := EXBarrier.io.outMemtoReg

    WB.io.rd            := MEMBarrier.io.outRD
    WB.io.aluResult     := MEMBarrier.io.outAluResult
    WB.io.memData       := MEMBarrier.io.outMemData
    WB.io.memtoReg      := MEMBarrier.io.outMemtoReg
    WB.io.wrEn          := MEMBarrier.io.outWrEn
    WB.io.regFileReq    <> RegFile_inst.io.req_3

    WBBarrier.io.inCheckRes   := WB.io.check_res

    io.check_res := WBBarrier.io.outCheckRes

}


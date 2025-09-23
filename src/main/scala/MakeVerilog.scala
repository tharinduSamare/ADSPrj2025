// ADS I Class Project
// Pipelined RISC-V Core with Hazard Detetcion and Resolution
//
// Chair of Electronic Design Automation, RPTU in Kaiserslautern
// File created on 05/21/2024 by Andro Mazmishvili (@Andrew8846)
// File updated on 09/21/2025 by Tharindu Samarakoon (gug75kex@rptu.de)

package makeverilog

import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec

import core_tile._


object Verilog_Gen extends App {
  emitVerilog(new ALU, Array("--target-dir", "generated-src"))
}

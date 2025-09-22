# TASK1: ALU design with UVM testbench

- This is an ALU design in CHISEL HDL and a UVM testbench to validate the functionality.
- The ALU supports 
  - ADD
  - SUB
  - OR
  - SLL
  - SRA
  - PASS (pass operandB)

## Requirements
- Scala CLI ([How to install](https://www.chisel-lang.org/docs/installation))
- Xilinx Vivado Design Suite (Tested on versions 2022.2, 2020.1)

## How to compile
- `sbt run`

## How to run chisel testbench
- `sbt test`

## How to run SystemVerilog testbench on ALU
- Open Vivado and create a RTL project (set preferred board as Default Part)
- Set `generated-src/ALU.v` as a design source.
- Set `src/test/sv/alu_tb.sv` as a simulation source.
- Run vivado simulation.

## How to run UVM testbench on ALU
- Open Vivado and run following commands in Tcl Console
- cd `<PATH_TO_REPO>/src/test/sv/uvm/alu_tb`
- source `./alu_sim.tcl`

![ALU UVM testbench](images/alu_uvm_tb.png)
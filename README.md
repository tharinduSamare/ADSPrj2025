# TASK3: Add Jump, Branch instructions with forwading and hazard detection.

- This is a 5-stage pipelined riscv32i processor using chisel HDL.
- This supports a sub-set of RV32UI instructions. ([Tiny RISC-V ISA](https://www.csl.cornell.edu/courses/ece6745/handouts/ece6745-tinyrv-isa.txt) + few more)
  - ADD, ADDI, MUL, ORI, SLLI
  - LW, SW
  - JAL, JR
  - BNE, BEQ
  - LUI, AUIPC
  - UNIMP

![Processor architecture](images/processor_architecture.png)

## New features from TASK2 to TASK3
- Add functionality to handle branching.
  - Add pipeline register flushing.
- Add forwarding unit in Execution stage.
- Add Hazard detection unit.
  - Add pipeline register stalling

## These RV32UI instructions are implemented for you.
- LUI
- AUIPC

## Requirements
- Scala CLI ([How to install](https://www.chisel-lang.org/docs/installation))
- Xilinx Vivado Design Suite (Tested on versions 2022.2, 2020.1)
- riscv-tests ([git repo](https://github.com/riscv-software-src/riscv-tests)) is used for verification of the design.
  - Need a modified version without privilege instructions.
  - Follow [this readme](riscv-tests_modified_files/README.md) to patch riscv-tests repo.

## How to compile
- `sbt run` # The generate verilog code (`PipelinedRV32I.v`) from Chisel code resides inside `generated-src` folder
 
## How to run Chisel testbench
- `sbt test`

## How to run SystemVerilog testbench with riscv-tests.
- Open Vivado and create a RTL project (set preferred board as Default Part).
- Set `generated-src/PipelinedRV32I.v` as a design source.
- Set `src/test/sv` folder as simulation sources.
- Set `IMEM_INIT_FILE` in `src/test/sv/tb_config_pkg.sv` to the required test's `.hex` file in `riscv-test` repository.
- Run simulation.
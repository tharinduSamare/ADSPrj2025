# TASK2: Desinging a simplified RISCV processor

- This is a 5-stage pipelined RISCV-32I processor using chisel HDL.
- This supports a sub-set of RV32UI instruction set.
  - ADD, ADDI, ORI, SLLI
  - LW
  - SW
  - UNIMP

![Processor architecture](images/Simplified_rv32ui_processor.png)

## Requirements
- Scala CLI ([How to install](https://www.chisel-lang.org/docs/installation))
- Xilinx Vivado Design Suite (Tested on versions 2022.2, 2020.1)

## How to compile
- `sbt run`
- generated verilog files (`PipelinedRV32I.v`) reside in `generated-src` folder.

## How to run Chisel testbench
- Use `src/test/programs/BinaryFile` file to initialize the instruction memory.
- `sbt test`

## How to run SystemVerilog testbench
- Open Vivado and create a RTL project (set preferred board as Default Part)
- Set `generated-src/PipelinedRV32I.v` as a design source.
- Set following files as simulation sources.
  - `src/test/sv/pipelinedRISC32I_tb.sv`
  - `src/test/sv/dmem_if.sv`
  - `src/test/sv/imem_if.sv`
  - `src/test/sv/tb_config_pkg.sv`
- Set absolute path of `src/test/programs/BinaryFile` for `tb_config_pkg`'s `IMEM_INIT_FILE` parameter.
- Run vivado simulation.
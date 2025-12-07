`include "uvm_macros.svh"
import uvm_pkg::*;
import tb_config_pkg::*;

class dmem_rand_slv_sequence extends dmem_slv_sequence;
    `uvm_object_utils(dmem_rand_slv_sequence)

    function new(string name = "dmem_rand_slv_sequence");
        super.new(name);
    endfunction

    // initialize data memory with random values instead of mem_init file
    task pre_body();
        foreach (dmem[i]) begin
            dmem[i] = $urandom();
        end
    endtask

    // task body() is already written in super class dmem_slv_sequence 

endclass
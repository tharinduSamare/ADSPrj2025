`include "uvm_macros.svh"
import uvm_pkg::*;
import tb_config_pkg::*;

class imem_rand_slv_sequence extends uvm_sequence;
    `uvm_object_utils(imem_rand_slv_sequence)

    function new(string name = "imem_rand_slv_sequence");
        super.new(name);
    endfunction

    task body();
        imem_slv_seq_item req, rsp;
        req = imem_slv_seq_item::type_id::create("req");
        rsp = imem_slv_seq_item::type_id::create("rsp");

        forever begin // slave sequence runs forever
            start_item(req);
            `uvm_info(get_type_name(), "Imem req generated.", UVM_DEBUG)
            finish_item(req);
            `uvm_info(get_type_name(), $sformatf("seq: pc 0x%0x", req.pc), UVM_DEBUG)

            start_item(rsp);
            `uvm_info(get_type_name(), "Imem rsp generated.", UVM_DEBUG)
            rsp.copy(req);
            assert(rsp.randomize());  // send some random instruction bit pattern
            `uvm_info(get_type_name(), $sformatf("Imem response: PC: 0x%0x, Ins: 0x%0x", rsp.pc, rsp.instr), UVM_DEBUG)
            finish_item(rsp);
        end
    endtask

endclass
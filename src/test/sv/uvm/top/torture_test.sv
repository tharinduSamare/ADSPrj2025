class torture_test extends base_test;
    `uvm_component_utils(torture_test)

    function new (string name = "torture_test", uvm_component parent = null);
        super.new(name, parent);
    endfunction

    virtual task run_phase (uvm_phase phase);
        imem_rand_slv_sequence imem_slv_seq;
        dmem_rand_slv_sequence dmem_slv_seq;

        phase.raise_objection(this);
        
        imem_slv_seq = imem_rand_slv_sequence::type_id::create("imem_slv_seq");
        dmem_slv_seq = dmem_rand_slv_sequence::type_id::create("dmem_slv_seq");

        `uvm_info(get_type_name(), "=== Start torture test ===", UVM_LOW)

        imem_slv_seq.randomize();
        dmem_slv_seq.randomize();

        fork
            apply_rstn();
            imem_slv_seq.start(core_env0.imem_agnt.imem_slv_seqr);
            dmem_slv_seq.start(core_env0.dmem_agnt.dmem_slv_seqr);
        join_none

        fork
            begin
                #(`SIM_TIMEOUT);
                `uvm_warning(get_type_name(), "Simulation timedout: Torture test")
                
            end
            begin
                @(posedge top_vif.io_coreDone);       
                `uvm_info(get_type_name(), "=== Finish test: Torture test ===", UVM_LOW)
            end
        join_any
        disable fork;
        `uvm_info(get_type_name(), "=== Finish test: Torture test ===", UVM_LOW)

        @(posedge imem_vif.clk); // wait until last sequence - driver handshake finishes

        imem_slv_seq.kill();
        dmem_slv_seq.kill();

        phase.drop_objection(this);
    endtask

endclass
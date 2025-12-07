import tb_config_pkg::*;

`uvm_analysis_imp_decl(_imem)
`uvm_analysis_imp_decl(_dmem)

class scoreboard extends uvm_scoreboard;
    `uvm_component_utils(scoreboard)

    function new (string name = "scoreboard", uvm_component parent = null);
        super.new(name, parent);
    endfunction

    uvm_analysis_imp_imem #(imem_slv_seq_item, scoreboard) imem_export;
    uvm_analysis_imp_dmem #(dmem_slv_seq_item, scoreboard) dmem_export;

    virtual top_if top_vif;

    function void build_phase(uvm_phase phase);
        imem_export = new("imem_export", this);
        dmem_export = new("dmem_export", this);
        if(!uvm_config_db#(virtual top_if)::get(this, "", "top_vif", top_vif)) `uvm_fatal(get_type_name(), "Did not get top_vif")
    endfunction

    virtual function void write_imem (imem_slv_seq_item imem_req);
        `uvm_info(get_type_name(), $sformatf("imem_req: PC: 0x%0x Ins: 0x%0x", imem_req.pc, imem_req.instr), UVM_MEDIUM)

        // We can not directly use imem_req.instr to validate_instruction as decodeStage instruction may change if flush or stall happen. Therefore, should access controlUnit internal instruction
        if(!(validate_instructions(top_vif.io_ControlUnit_instr) || top_vif.io_invalidInstr)) `uvm_fatal(get_type_name(), $sformatf("Did not detect invalid instruction 0x%0x, validate_instructions(top_vif.io_ControlUnit_instr): 0b%0b,  top_vif.io_invalidInstr: 0%0b", top_vif.io_ControlUnit_instr, validate_instructions(top_vif.io_ControlUnit_instr), top_vif.io_invalidInstr))

    endfunction

    virtual function void write_dmem (dmem_slv_seq_item dmem_req);
        `uvm_info(get_type_name(), $sformatf("dmem_req: addr: 0x%0x data_in: 0x%0x data_out: 0x%0x wrEn: 0b%0b", dmem_req.addr, dmem_req.data_in, dmem_req.data_out, dmem_req.wrEn), UVM_MEDIUM)
    endfunction

    virtual task run_phase(uvm_phase phase);
        // [TODO] Add checkers here
    endtask

    virtual function void check_phase(uvm_phase phase);
        // [TODO] Add final checkers
    endfunction

    virtual function bit validate_instructions(bit [INSTR_WIDTH-1:0] instr);
        OpcodeT opcode;
        bit [6:0] funct7;
        bit [2:0] funct3;
        bit valid_instr, valid_opcode, valid_funct3_funct7;
        opcode = OpcodeT'(instr[6:0]);
        funct3 = instr[14:12];
        funct7 = instr[31:25];

        valid_opcode = (opcode inside{L_type, I_type, AU_type, S_type, R_type, U_type, B_type, JR_type, J_type, unimp});
        valid_funct3_funct7 =   ((opcode != B_type) || ((funct3 != 3'b010) && (funct3 != 3'b011))) &&
                                ((opcode != L_type) || ((funct3 != 3'b011) && (funct3 != 3'b110) && (funct3 != 3'b111))) &&
                                ((opcode != S_type) || ((funct3 === 3'b000) || (funct3 === 3'b001) || (funct3 === 3'b010))) &&
                                // ((io.ALUOp != ALUOpT.isSLL) || (funct7 === 7'b0000000)) && // [TODO: add this check]
                                // ((io.ALUOp != ALUOpT.isSRA) || (funct7 === 7'b0100000)) && // [TODO: add this check]
                                ((opcode != R_type) || ((funct7 === 7'b0000000) || (funct7 === 7'b0100000) || (funct7 === 7'b0000001)));
        
        valid_instr = (valid_opcode & valid_funct3_funct7);
        valid_instr = valid_instr || (instr == '0); // This is to avoid failures at the end of tests due to fetching 0x0 in .data section of imem file
        if(!valid_opcode) `uvm_info(get_type_name(), $sformatf("Invalid opcode 0b%0b", opcode), UVM_DEBUG)
        if(!valid_funct3_funct7) `uvm_info(get_type_name(), $sformatf("Invalid opcode: 0b%0b, funct3; 0b%0b funct7: 0b%0b combination", opcode, funct3, funct7), UVM_DEBUG)
        return valid_instr;
    endfunction


endclass
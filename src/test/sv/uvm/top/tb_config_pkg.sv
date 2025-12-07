package tb_config_pkg;
    parameter int ADDR_WIDTH = 32;
    parameter int DATA_WIDTH = 32;
    parameter int INSTR_WIDTH = 32;
    parameter int PC_WIDTH = 32;
    parameter int IMEM_DEPTH = 32'h4000;
    parameter int DMEM_DEPTH = 32'h4000;
    parameter string IMEM_INIT_FILE = "/import/lab/users/tharindu/Documents/uvm/riscv-tests/isa/rv32ui-p-sb.hex"; // path relative to the build folder
    parameter string DMEM_INIT_FILE = IMEM_INIT_FILE; // Initialize .data section

    parameter string RISCV_TESTS_DIR = "/import/lab/users/tharindu/Documents/uvm/riscv-tests/isa/";
    string TESTS[] = '{ "lui", "auipc", "jal", "jalr", "beq", "bne", "blt", "bge", "bltu", "bgeu", "lb", "lh", "lw", "lbu", "lhu", "sb", "sh", "sw", "addi", "slti", "sltiu", "xori", "ori", "andi", "slli", "srli", "srai", "add", "sub", "sll", "slt", "sltu", "xor", "srl", "sra", "or", "and"};
    // string TESTS[] = '{"and"};

    typedef enum logic [7:0] { 
        isADD   = 8'h1,
        isSUB   = 8'h2,
        isXOR   = 8'h3,
        isOR    = 8'h4,
        isAND   = 8'h5,
        isSLL   = 8'h6,
        isSRL   = 8'h7,
        isSRA   = 8'h8,
        isSLT   = 8'h9,
        isSLTU  = 8'hA,
        isPASSB = 8'hB
     } ALUOpT;

     typedef enum logic [6:0]{
        L_type  = 7'b0000011, // LOAD (I_type)
        I_type  = 7'b0010011,
        AU_type = 7'b0010111, // AUIPC (U_type)
        S_type  = 7'b0100011,
        R_type  = 7'b0110011,
        U_type  = 7'b0110111, // LUI
        B_type  = 7'b1100011,
        JR_type = 7'b1100111, // JALR (I_type)
        J_type  = 7'b1101111,
        unimp   = 7'b1110011 // Unimplemented (finish of simulation)
     } OpcodeT;

endpackage
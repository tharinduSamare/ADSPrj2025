module ALU_tb();

    timeunit 1ns;
    timeprecision 1ns;

    localparam real CLK_FREQ = 100; //MHz
    localparam real CLK_PERIOD = 1000 / CLK_FREQ; // ns

    logic clock;
    logic  reset = 1'b0;
    logic [7:0]  io_ALUOp;
    logic [31:0] io_operandA;
    logic [31:0] io_operandB;
    logic [31:0] io_aluResult;

    parameter int DATA_WIDTH = 32;

    typedef enum logic [7:0] { 
        isADD   = 8'h1,
        isSUB   = 8'h2,
        isOR    = 8'h4,
        isSLL   = 8'h6,
        isSRA   = 8'h8,
        isPASSB = 8'hB
     } ALUOpT;

     ALUOpT ALUOp;
     always_ff @(posedge clock) begin
        $cast(io_ALUOp, ALUOp);
     end

     ALU DUT(
        .clock(clock),
        .reset(reset),
        .io_ALUOp(io_ALUOp),
        .io_operandA(io_operandA),
        .io_operandB(io_operandB),
        .io_aluResult(io_aluResult)
     );

    initial begin
        clock = 0;
        forever begin
            #(CLK_PERIOD/2);
            clock = ~clock;
        end
    end


    initial begin
        @(posedge clock);
        io_operandA = 10;
        io_operandB = 10;
        ALUOp = isADD;
        $cast(io_ALUOp, ALUOp); // dynamic type casting from enum to logic
        @(negedge clock);
        assert (io_aluResult == 20) else $display("io_aluresult : 0x%0x", io_aluResult);

        // @(posedge clock);
        @(posedge clock);
        io_operandA = 20;
        io_operandB = 10;
        ALUOp = isSUB;
        $cast(io_ALUOp, ALUOp); // dynamic type casting from enum to logic
        @(negedge clock);
        assert (io_aluResult == 10)else $display("io_aluresult : 0x%0x", io_aluResult);

        // [TODO] Add more tests

    end

endmodule

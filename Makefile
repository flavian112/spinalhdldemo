PROJECT := spinalhdldemo
MILL := JAVA_HOME=/opt/homebrew/opt/openjdk@17 ./mill

.PHONY: verilog vhdl sim formal compile clean format

verilog:
	$(MILL) $(PROJECT).runMain $(PROJECT).AdderVerilog

vhdl:
	$(MILL) $(PROJECT).runMain $(PROJECT).AdderVhdl

sim:
	$(MILL) $(PROJECT).runMain $(PROJECT).AdderSim

formal:
	$(MILL) $(PROJECT).runMain $(PROJECT).AdderFormal

compile:
	$(MILL) $(PROJECT).compile

clean:
	$(MILL) clean
	rm -rf out/

format:
	$(MILL) mill.scalalib.scalafmt.ScalafmtModule/reformatAll __.sources

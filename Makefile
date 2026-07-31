SRC=src/otptool
BIN=bin
JC=javac
JR=java

build:
	$(JC) -d $(BIN) $(SRC)/Core.java $(SRC)/Main.java $(SRC)/CoreTest.java

test: build
	$(JR) -cp $(BIN) otptool.CoreTest

run: build
	$(JR) -cp $(BIN) otptool.Main $(ARGS)

.PHONY: build test run

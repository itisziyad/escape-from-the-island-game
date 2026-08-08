JAVAC = javac
JAVA = java
SRC_DIR = src
BUILD_DIR = build
MAIN_CLASS = Main

SOURCES = $(wildcard $(SRC_DIR)/*.java)

.PHONY: all run clean

all: $(BUILD_DIR)
	$(JAVAC) -d $(BUILD_DIR) $(SOURCES)

$(BUILD_DIR):
	mkdir -p $(BUILD_DIR)

run: all
	$(JAVA) -cp $(BUILD_DIR) $(MAIN_CLASS)

clean:
	rm -rf $(BUILD_DIR)

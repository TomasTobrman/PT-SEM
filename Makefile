
MAIN_CLASS = Main

DIR_SRC := src
DIR_BIN := bin
DIR_DOC := doc

ENCODING := UTF-8

SOURCES := $(wildcard $(DIR_SRC)/*.java)
OBJECTS := $(patsubst $(DIR_SRC)/%.java, $(DIR_BIN)/%.class, $(SOURCES))

# Compile Command
CC := javac
CFLAGS := -d $(DIR_BIN) -encoding $(ENCODING) -cp $(DIR_SRC)

# Run Command
RC := java
RFLAGS := -cp $(DIR_BIN)

# Doc Command
DC := javadoc
DFLAGS := -encoding $(ENCODING) -sourcepath $(DIR_SRC) -cp $(DIR_SRC) -d $(DIR_DOC)/javadoc -version -author

# Remove Command
RM := rm -rf

# Mkdir Command
MC := mkdir -p

# Clean list
CLEAN_LIST := $(DIR_BIN)/* $(DIR_DOC)/javadoc/*

# default targets
default: mkdirs all

$(OBJECTS): $(SOURCES)
	@$(CC) $(CFLAGS) $^

# PHONY targets

.PHONY: all
all: $(OBJECTS)

.PHONY: mkdirs
mkdirs:
	@$(MC) $(DIR_BIN) $(DIR_DOC)

.PHONY: run
run:
	@$(RC) $(RFLAGS) $(MAIN_CLASS)

.PHONY: doc
doc: $(SOURCES)
	@$(DC) $(DFLAGS) $^

.PHONY: clean
clean:
	@$(RM) $(CLEAN_LIST)


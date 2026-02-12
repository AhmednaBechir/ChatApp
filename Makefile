PORT=9090
SRC=src
SERVER_CLASSES=ServerClasses
CLIENT_CLASSES=ClientClasses
LIB=lib

JAVAC=javac
JAVA=java
JAR=jar
RMIREGISTRY=rmiregistry

NAME = anonymous
NAMEGUI = anonymous

dirs:
	mkdir -p $(SERVER_CLASSES) $(CLIENT_CLASSES) $(LIB)

compile-interfaces: dirs
	$(JAVAC) -d $(SERVER_CLASSES) $(SRC)/Chat.java $(SRC)/Chatter.java
	$(JAVAC) -d $(CLIENT_CLASSES) $(SRC)/Chat.java $(SRC)/Chatter.java
	$(JAR) cf $(LIB)/Chat.jar \
		-C $(SERVER_CLASSES) $(SRC)/Chat.class \
		-C $(SERVER_CLASSES) $(SRC)/Chatter.class

compile-server: compile-interfaces
	$(JAVAC) -d $(SERVER_CLASSES) -cp $(LIB)/Chat.jar \
		$(SRC)/ChatImpl.java $(SRC)/ChatServer.java

compile-client: compile-interfaces
	$(JAVAC) -d $(CLIENT_CLASSES) -cp $(LIB)/Chat.jar \
		$(SRC)/ChatterImpl.java $(SRC)/ChatClient.java

compile-GUIclient: compile-interfaces
	$(JAVAC) -d $(CLIENT_CLASSES) -cp $(LIB)/Chat.jar \
		$(SRC)/ChatterGUIImpl.java $(SRC)/ChatGUIClient.java

compile-all: compile-server compile-client compile-GUIclient

run-registry:
	$(RMIREGISTRY) $(PORT) \
	-J-Djava.class.path=$(SERVER_CLASSES):$(LIB)/Chat.jar &

run-server:
	$(JAVA) -cp .:$(SERVER_CLASSES):$(LIB)/Chat.jar \
	$(SRC).ChatServer $(PORT)

run-client:
	$(JAVA) -cp .:$(CLIENT_CLASSES):$(LIB)/Chat.jar \
	$(SRC).ChatClient localhost $(PORT) "$(NAME)"

run-GUIclient:
	$(JAVA) -cp .:$(CLIENT_CLASSES):$(LIB)/Chat.jar \
	$(SRC).ChatGUIClient localhost $(PORT) "$(NAMEGUI)"

clean:
	rm -rf $(SERVER_CLASSES) $(CLIENT_CLASSES) $(LIB) chat_history.txt


.PHONY: dirs compile-interfaces compile-server compile-client compile-all \
        run-registry run-server run-client clean

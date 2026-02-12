# Project README

## Requirements

- Java **17** or higher

---

## Compilation

To compile both **client** and **server**:

```bash
make compile-all
```

*There are targets to compile only the client or only the server depending on your needs.*

### Compile only the client
```bash
make compile-client
```

### Compile only the GUI client
```bash
make compile-GUIclient
```

### Compile only the server
```bash
make compile-server
```

---

## Running the Application

**Important:** Components must be launched in the correct order.

### 1. Launch the Registry
You must launch the registry **before** launching the server:

```bash
make run-registry
```

---

### 2. Launch the Server
You must launch the server **before** launching any clients:

```bash
make run-server
```

---

### 3. Launch the Client
Run this in a **different terminal**.

With a custom name (example: `Ahmedna`):

```bash
make run-client NAME=Ahmedna
```

Without a name, the client will be named **`anonymous`** by default:

```bash
make run-client
```

---

### 4. Launch the GUI Client

With a custom name (example: `Yousra`):

```bash
make run-GUIclient GUINAME=Yousra
```

Without a name, the client will be named **`anonymous`** by default:

```bash
make run-GUIclient
```

---



## Multiple Clients

To run more than one client, open a **new terminal** for each client and launch the client command again.

---

## Leaving the Chat

To leave the chat(terminal interface), type one of the following messages:

- `quit`
- `exit`
- `leave`

---

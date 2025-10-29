# Disney-Chat-A-Java-based-Interactive-Chat-Application
# Disney Chat

A multi-user chat application built in Java that demonstrates real-time client–server communication using sockets and multithreading.  
Designed with a themed Swing interface, Disney Chat showcases interactive elements, smooth message handling, and chatbot-based responses.

---

## About

Disney Chat was developed as an **Advanced Java project** to explore Java networking, concurrency, and GUI programming.  
It provides a simple yet powerful example of how socket communication and multithreading can be used to build responsive, real-time applications.  
The project combines networking logic with front-end design for an engaging chat experience.

---

## Features

- Multi-client communication over TCP sockets
- Threaded server managing multiple client sessions
- Interactive Swing-based UI with background themes and hover effects
- Message status ticks (single/double)
- Dynamic indicators (“Thinking…”, “Searching…”)
- Built-in chatbots (**SabrinaBot** and **Charli**) for auto-replies

---

## Architecture

**Server:**  
Manages socket connections using `ServerSocket` and spawns client threads.

**Client:**  
Connects via `Socket`, sends and receives data through input/output streams.

**Threads:**  
Each client runs independently, ensuring concurrent messaging.

**Communication:**  
Implemented using I/O streams for real-time data flow between server and clients.

---

## Tech Stack

- **Language:** Java SE (JDK 8 or above)
- **GUI:** Swing / AWT
- **Networking:** java.net, java.io
- **IDE:** IntelliJ IDEA / Eclipse / NetBeans

---

## Files

| File | Description |
|------|--------------|
| `Server.java` | Manages connections and broadcasts messages |
| `Client.java` | Handles user-side chat logic and GUI |
| `Main.java` | Entry point and initialization |
| `SabrinaBot.java`, `Charli.java` | Define bot personalities and responses |

---

## Setup

1. Run `Server.java` to start the chat server.
2. Launch one or more `Client.java` instances.
3. Start chatting in real-time and interact with the bots.

---

## Key Learning Outcomes

- Implemented socket-based communication using Java networking libraries
- Applied multithreading for concurrent client handling
- Designed an event-driven GUI using Swing components
- Managed synchronization, exception handling, and real-time I/O operations
- Created interactive UI effects such as typing indicators and message animations

---

## Future Enhancements

- Secure messaging using SSL
- User authentication and profiles
- Persistent message storage
- Group and multimedia chat features

---

## License

Open for educational and personal use. Attribution appreciated if reused or modified.

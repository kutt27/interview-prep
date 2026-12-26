**TCP**

TCP is connection oriented, we know that, but for a C program; `SYN`, `ACK`, and `FIN` packets are handled by OS level kernal. C only have the socket that communicate with the OS kernal for information like device IP, and PORT. The three way handshake is purposefully automatically handled by the OS.

For a connection (that is before the `SYN` packet) we need to do two things:
- Create the socket for communication, using the `socket()` system call.
- Then we bind the port for communication. Using the `bind()` system call.

Both server and client calls for `socket()` and the server calls `bind()`, then `listen()`. Once the `connect()` method is forwarded by client, the server will initiate `accept()`. Once the connection is established, both send `read()` and `write()` system calls for communication (because TCP is full duplex). Once the communication is over, both server and client calls for `close()` system call.

`listen()` flips the socket from active mode to passive mode. Then tells the kernal to queue the incoming request. Once `connect` is received, three way handshake is formed between the client and server. `accept()` system calls blocks until a completed handshake is ready in the queue, then hands the connection to the C thread.

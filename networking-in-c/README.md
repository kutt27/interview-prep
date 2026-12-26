**TCP**

TCP is connection oriented, we know that, but for a C program; `SYN`, `ACK`, and `FIN` must be reserved by OS level kernal. C only have the socket that communicates with the OS kernal for information like device IP, and PORT. The three way handshake is purposefully automatically handled by the OS.




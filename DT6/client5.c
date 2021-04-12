// Client side C/C++ program to demonstrate Socket programming
// adopted by Karl Rege from sample of
// https://www.geeksforgeeks.org/socket-programming-cc/
// for windows: Link with ws2_32 library.
// gcc client.c -lws2_32 -o client.exe

#ifdef _MSC_VER
  #include <Ws2tcpip.h>
  #include <Mswsock.h>
#else
  #include <unistd.h>
#endif
#include <stdio.h>
#ifdef WIN32
#include <Winsock2.h>
#include <wininet.h>
#else
#include <sys/socket.h>
#include <netinet/in.h>
#include <sys/ioctl.h>
#include <netdb.h>
#include <netinet/tcp.h>
#endif
#include <stdlib.h>
#include <string.h>

#define BUFSIZE 1024

#define PORT 8000
char IPADR[] = "127.0.0.1"; // IP of remote machine
//char IPADR[] = "160.85.30.225";
char *hello = "Hello from client\n";   
   
int main(int argc, char const *argv[]) {
    int sock = 0, valread;
    struct sockaddr_in serv_addr;
    char buffer[BUFSIZE] = {0};
    
#ifdef WIN32
    // Initialize Winsock
    WSADATA wsaData;
    if (WSAStartup(MAKEWORD(2,2), &wsaData) != 0) {
        fprintf(stderr,"init failed\n");
		exit(EXIT_FAILURE);
    }
#endif
      
    if ((sock = socket(AF_INET, SOCK_STREAM, 0)) < 0) {
        fprintf(stderr, "\n Socket creation error \n");
        exit(EXIT_FAILURE);
    }
   
    serv_addr.sin_family = AF_INET;
    serv_addr.sin_port = htons(PORT);
    serv_addr.sin_addr.s_addr = inet_addr(IPADR);
    printf("connecting to %s:%d ...\n",IPADR,8080);
    if (connect(sock, (struct sockaddr *)&serv_addr, sizeof(serv_addr)) < 0) {
        fprintf(stderr,"\nConnection Failed \n");
        exit(EXIT_FAILURE);;
    }

#ifndef WIN32
	FILE *read_fh = fdopen(sock, "r");
#endif

// receiving
#ifdef WIN32
	while ((valread = recv( sock , buffer, BUFSIZE,0)) > 0) {
		buffer[valread] = '\0';
		printf("RECEIVED: %s",buffer );
	}
#else
	while (fgets(buffer,BUFSIZE,read_fh) != NULL) {
		printf("RECEIVED: %s",buffer );
	}
#endif
    return 0;
}

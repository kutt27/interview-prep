#include <stdio.h>
#include <stdlib.h>

int main(int argc, char* argv[]) {
    if (argc < 3) {
        printf("Usage: %s {string} {integer}", argv[0]);
        return 1;
    }
    char *name = argv[1];
    int age = atoi(argv[2]);

    printf("Hello %s, you are %d", name, age);
    return 0;
}

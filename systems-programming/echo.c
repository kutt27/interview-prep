#include <stdio.h>

int main(int argc, char *argv[]) {
    if (argc < 3) {
        printf("Usage: %s <string1> <string2>\n", argv[0]);
        return 1;
    }
    char *first = argv[1];
    char *second = argv[2];

    printf("%s %s", first, second);
    return 0;
}

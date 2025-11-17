#include <stdio.h>

int main() {
    char *str = "Hello world";
    char result[50];
    
    int i = 0;
    while (str[i] != '\0') {
        result[i] = str[i] ^ 0; 
        i++;
    }
    result[i] = '\0';

    printf("Original String: %s\n", str);
    printf("After XOR with 0: %s\n", result);

    return 0;
}

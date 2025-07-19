int main() {
    int i;
    int *ptr;
    
    for (i = 0; i < 3; i++) {
        ptr = malloc(sizeof(int));
        if (i == 1) {
            free(ptr);
        }
    }
    
    return 0;
}

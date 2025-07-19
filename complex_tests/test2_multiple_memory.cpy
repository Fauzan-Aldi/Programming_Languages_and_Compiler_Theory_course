// Test Case 2: Multiple memory leaks and user-controlled malloc
int main() {
    int *ptr1, *ptr2, *ptr3;
    int n;
    
    scanf("%d", &n);
    
    ptr1 = malloc(sizeof(int) * 10);      // Line 7: Memory leak
    ptr2 = malloc(sizeof(int) * n);       // Line 8: User-controlled malloc + memory leak
    ptr3 = malloc(sizeof(int) * 5);       // Line 9: This will be freed
    
    free(ptr3);
    
    return 0;
}

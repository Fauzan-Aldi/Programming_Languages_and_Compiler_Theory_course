int main():
    int *ptr1
    int *ptr2
    int *ptr3
    int n
    
    scanf("%d", &n)
    
    ptr1 = malloc(10)
    ptr2 = malloc(n)
    ptr3 = malloc(5)
    
    free(ptr3)
    
    return 0
end

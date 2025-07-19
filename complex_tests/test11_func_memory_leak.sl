int allocateAndProcess():
    int *buffer1
    int *buffer2
    int *buffer3
    int size
    
    scanf("%d", &size)
    
    buffer1 = malloc(size)
    buffer2 = malloc(size * 2)
    buffer3 = malloc(100)
    
    free(buffer2)
    
    return 0
end

int main():
    int result = allocateAndProcess()
    return result
end

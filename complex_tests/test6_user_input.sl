int main():
    int size
    int count
    int *data
    
    scanf("%d", &size)
    scanf("%d", &count)
    
    data = malloc(size * count)
    
    if size > 0:
        free(data)
    end
    
    return 0
end

int main():
    int i
    int *data
    
    for i = 0; i < 3; i = i + 1:
        data = malloc(100)
        if i == 1:
            free(data)
        end
    end
    
    return 0
end   int i
    int *ptr
    
    for i = 0; i < 3; i = i + 1:
        ptr = malloc(sizeof(int))
        if i == 1:
            free(ptr)
        end
    end
    
    return 0
end

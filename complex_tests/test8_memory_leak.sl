int process(int *ptr, int size):
    int i
    int sum = 0
    
    for i = 0; i < size; i = i + 1:
        sum = sum + i
    end
    
    return sum
end

int main():
    int *data
    int n = 10
    int result
    
    data = malloc(n * 4)
    result = process(data, n)
    
    return result
end

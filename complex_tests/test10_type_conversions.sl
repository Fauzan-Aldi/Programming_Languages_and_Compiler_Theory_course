int calculate(float a, char b):
    return a + b
end

char process(int x):
    return x
end

int main():
    int num = 5
    float val = 3.14
    char ch = 65
    
    int result1 = calculate(val, ch)
    char result2 = process(num)
    float result3 = num + val
    
    return result1
end

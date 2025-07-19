// Test Case 7: Mixed type expressions and assignments
int main() {
    int a = 10;
    float b = 3.14;
    char c = 65;
    
    float result1 = a + b;      // OK: int + float -> float
    int result2 = b + c;        // Type mismatch: float + char -> float, but assigned to int
    char result3 = a + c;       // Type mismatch: int + char -> int, but assigned to char
    
    return result2;
}

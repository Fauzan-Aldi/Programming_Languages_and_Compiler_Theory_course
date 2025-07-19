// Test Case 5: Function with argument type mismatches
float divide(int a, int b) {
    return a / b;
}

int main() {
    float x = 5.5;
    char c = 'A';
    int result = divide(x, c);  // float->int and char->int conversions
    return result;
}

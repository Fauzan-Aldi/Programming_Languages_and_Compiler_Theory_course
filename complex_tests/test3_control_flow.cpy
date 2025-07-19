// Test Case 3: Control flow with uninitialized variables
int main() {
    int x, y, z;
    int condition = 1;
    
    if (condition) {
        x = 10;
        y = 20;
    } else {
        x = 30;
        // y is not initialized in this branch
    }
    
    z = x + y;  // y might be uninitialized
    return z;
}

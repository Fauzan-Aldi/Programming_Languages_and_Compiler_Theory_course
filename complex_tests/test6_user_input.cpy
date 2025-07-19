// Test Case 6: Complex user-controlled input scenarios
int main() {
    int size, count, *data;
    
    scanf("%d", &size);
    scanf("%d", &count);
    
    data = malloc(size * count);  // User-controlled malloc with multiple variables
    
    if (size > 0) {
        free(data);
    }
    // Potential memory leak if size <= 0
    
    return 0;
}

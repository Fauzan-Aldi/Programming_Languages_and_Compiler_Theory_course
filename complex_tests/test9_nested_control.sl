int main():
    int x
    int y
    int z
    int condition = 1
    
    if condition:
        x = 10
        if condition:
            y = 20
        else:
            y = 30
        end
    else:
        x = 40
    end
    
    z = x + y
    return z
end

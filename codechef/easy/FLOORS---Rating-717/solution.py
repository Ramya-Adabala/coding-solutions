# Read the number of test cases
t = int(input())

for _ in range(t):
    
    X, Y = map(int, input().split())
    
    
    floor_x = (X - 1) // 10
    floor_y = (Y - 1) // 10
    
    
    print(abs(floor_x - floor_y))
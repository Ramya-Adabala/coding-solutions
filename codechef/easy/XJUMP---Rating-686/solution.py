# Read the number of test cases
for _ in range(int(input())):
    # Read X and Y for each test case
    x, y = map(int, input().split())
    
  
    print(x // y + x % y)
# Read the number of test cases
for _ in range(int(input())):
    w, x, y, z = map(int, input().split())
    
    # Check if W matches any single weight, sum of two, or sum of all three
    if (w == x or w == y or w == z or 
        w == x + y or w == x + z or w == y + z or 
        w == x + y + z):
        print("YES")
    else:
        print("NO")
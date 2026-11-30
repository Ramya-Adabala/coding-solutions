# Read the number of test cases
t = int(input())

for _ in range(t):
    x = int(input())
    
    # If x is not divisible by 5, it's impossible to form
    if x % 5 != 0:
        print(-1)
    else:
        # If x is divisible by 10, we divide by 10. 
        # Otherwise, we use (x // 10) 10-rupee coins plus 1 5-rupee coin.
        # This mathematical formula (x + 5) // 10 handles both cases neatly!
        print((x + 5) // 10)
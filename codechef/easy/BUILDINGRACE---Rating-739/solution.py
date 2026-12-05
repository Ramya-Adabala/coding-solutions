for _ in range(int(input())):
    a, b, x, y = map(int, input().split())
    
    # Compare time taken: A/X vs B/Y using cross-multiplication (A*Y vs B*X)
    if a * y == b * x:
        print('Both')
    elif a * y < b * x:
        print('Chef')
    else:
        print('Chefina')
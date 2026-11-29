# cook your dish here
t = int(input())
for _ in range(t):
    sx, sy, ex, ey = map(int, input().split())
    # If they are in the same row or same column, it takes 2 moves
    if sx == ex or sy == ey:
        print(2)
    else:
        print(1)
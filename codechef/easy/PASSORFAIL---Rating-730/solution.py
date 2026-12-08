# cook your dish here
t=int(input())
while t>0:
    n,x,p=map(int,input().split())
    if (4*x-n)>=p:
        print("PASS")
    else:
        print("FAIL")
    t=t-1

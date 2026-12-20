t=int(input())
for _ in range(t):
    n=int(input())
    s=input()
    id1=s.index('B')
    id2=id1
    for i in range(len(s)):
        if s[i]=='B':
            id2=i
    print(id2-id1+1)
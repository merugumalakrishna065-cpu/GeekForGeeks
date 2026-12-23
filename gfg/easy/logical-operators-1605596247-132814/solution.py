x = input().strip().lower() == "true"
y = input().strip().lower() == "true"

p = x and y
q = x or y
r = not x
s = not y

print(str(p).lower(), str(q).lower(), str(r).lower(), str(s).lower())
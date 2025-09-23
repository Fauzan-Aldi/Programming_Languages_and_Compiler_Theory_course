# solve_bmc.py
# Compute which n in 1..10 allow the program to reach `crash`.
# For each iteration either (x+=1,y+=2) or (x+=2,y+=1).
# After n iterations, x = 2n - k, y = n + k where k is number of times branch A chosen.
# Setting x == y gives n = 2k -> n must be even. So all even n in [1..10].

result = [n for n in range(1, 11) if n % 2 == 0]
print("".join(map(str, result)))

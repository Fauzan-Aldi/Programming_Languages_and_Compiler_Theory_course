total_capacity = trucks * cap_per_truck
"""solve_trucks.py

Complete Z3-based solver for the Eight Trucks packing problem described in the README.

Model details (assumptions mirrored from README):
- 8 trucks, capacity 8000 kg each
- max 8 packages per truck
- required minimum deliveries: lettuce 4 (800 kg each), cucumber 8 (1000 kg each),
  carrot 10 (2500 kg), cabbage 20 (200 kg), tomato at least 1 (1100 kg)
- exactly 3 refrigerated trucks available; cucumbers may only be placed on refrigerated trucks
- lettuce: at most 1 per truck ("no 2 packages of lettuce can be placed in the same truck")

The objective is to maximize the total number of tomato packages transported.
"""

from z3 import Int, Bool, Optimize, If, Sum

trucks = 8
cap_per_truck = 8000
max_packages_per_truck = 8

weights = {
    "lettuce": 800,
    "tomato": 1100,
    "cucumber": 1000,
    "carrot": 2500,
    "cabbage": 200,
}

required = {"lettuce": 4, "tomato": 1, "cucumber": 8, "carrot": 10, "cabbage": 20}

# per-truck integer variables
L = [Int(f"lettuce_{i}") for i in range(trucks)]
T = [Int(f"tomato_{i}") for i in range(trucks)]
C = [Int(f"cucumber_{i}") for i in range(trucks)]
R = [Int(f"carrot_{i}") for i in range(trucks)]
G = [Int(f"cabbage_{i}") for i in range(trucks)]

# refrigerated truck indicators (Bool)
Cool = [Bool(f"cool_{i}") for i in range(trucks)]

opt = Optimize()

# domain constraints
for i in range(trucks):
    opt.add(L[i] >= 0, L[i] <= 1)  # lettuce at most 1 per truck
    opt.add(T[i] >= 0)
    opt.add(C[i] >= 0)
    opt.add(R[i] >= 0)
    opt.add(G[i] >= 0)

    # package count per truck
    opt.add(L[i] + T[i] + C[i] + R[i] + G[i] <= max_packages_per_truck)

    # weight per truck
    weight_expr = (
        weights["lettuce"] * L[i]
        + weights["tomato"] * T[i]
        + weights["cucumber"] * C[i]
        + weights["carrot"] * R[i]
        + weights["cabbage"] * G[i]
    )
    opt.add(weight_expr <= cap_per_truck)

    # cucumbers only in refrigerated trucks
    opt.add(C[i] <= 8 * If(Cool[i], 1, 0))

# exactly 3 refrigerated trucks
opt.add(Sum([If(c, 1, 0) for c in Cool]) == 3)

# required minima across all trucks
opt.add(Sum(L) >= required["lettuce"])
opt.add(Sum(C) >= required["cucumber"])
opt.add(Sum(R) >= required["carrot"])
opt.add(Sum(G) >= required["cabbage"])
opt.add(Sum(T) >= required["tomato"])

# Objective: maximize total tomatoes
total_tomatoes = Sum(T)
opt.maximize(total_tomatoes)

res = opt.check()
if res.r == 1 or str(res) == "sat":
    m = opt.model()
    total = sum(m.evaluate(T[i]).as_long() for i in range(trucks))
    print(total)
    print("\nPer-truck distribution:")
    for i in range(trucks):
        print(f"Truck {i}:")
        print(f"  Lettuce: {m.evaluate(L[i])}")
        print(f"  Tomato:  {m.evaluate(T[i])}")
        print(f"  Cucumber:{m.evaluate(C[i])}")
        print(f"  Carrot:  {m.evaluate(R[i])}")
        print(f"  Cabbage: {m.evaluate(G[i])}")
        print(f"  Refrigerated: {m.evaluate(Cool[i])}")
else:
    print("No feasible packing found under the given constraints")

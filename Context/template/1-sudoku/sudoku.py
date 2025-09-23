from z3 import *

def solve_sudoku(grid):
    # Create a 9×9 matrix of Int variables X[i][j]
    X = [[Int(f'x_{i}_{j}') for j in range(9)] for i in range(9)]
    s = Solver()

    # 1) Cell domains: each X[i][j] is between 1 and 9
    for i in range(9):
        for j in range(9):
            s.add(And(1 <= X[i][j], X[i][j] <= 9))

    # 2) Row and column constraints: all entries in each row and each column are distinct
    for i in range(9):
        s.add(Distinct(X[i]))                      # row i
        s.add(Distinct([X[j][i] for j in range(9)]))  # column i

    # 3) 3×3-block constraints: each block of 3×3 must also have distinct numbers
    for bi in range(3):
        for bj in range(3):
            block = [X[r][c]
                     for r in range(3*bi, 3*bi + 3)
                     for c in range(3*bj, 3*bj + 3)]
            s.add(Distinct(block))

    # 4) Given clues: if grid[i][j] != 0, then X[i][j] must equal that clue
    for i in range(9):
        for j in range(9):
            if grid[i][j] != 0:
                s.add(X[i][j] == grid[i][j])


    # 5) “o” (consecutive) constraints: adjacent cells whose difference is exactly 1
    # TODO -> write like first line
    s.add(Abs(X[0][1] - X[0][2]) == 1)
    # ...

    # 6) “<” constraints: chains of strictly increasing cells (from the less-than symbols)
    # TODO -> write like example
    s.add(And(
        X[1][3] < X[1][4],
        # ...
    ))

    # 7) Check satisfiability and extract the solution if it exists
    if s.check() == sat:
        model = s.model()
        result = [[model.evaluate(X[i][j]).as_long() for j in range(9)]
                  for i in range(9)]
        for row in result:
            print(row)
    else:
        print("No solution exists")



sudoku_puzzle = [
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0]
]

solve_sudoku(sudoku_puzzle)

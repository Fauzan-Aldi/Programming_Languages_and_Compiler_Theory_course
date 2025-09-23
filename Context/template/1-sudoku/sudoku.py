from z3 import *


def solve_sudoku(grid):
    # Create a 9×9 matrix of Int variables X[i][j]
    X = [[Int(f"x_{i}_{j}") for j in range(9)] for i in range(9)]
    s = Solver()

    # 1) Cell domains: each X[i][j] is between 1 and 9
    for i in range(9):
        for j in range(9):
            s.add(And(1 <= X[i][j], X[i][j] <= 9))

    # 2) Row and column constraints: all entries in each row and each column are distinct
    for i in range(9):
        s.add(Distinct(X[i]))  # row i
        s.add(Distinct([X[j][i] for j in range(9)]))  # column i

    # 3) 3×3-block constraints: each block of 3×3 must also have distinct numbers
    for bi in range(3):
        for bj in range(3):
            block = [
                X[r][c]
                for r in range(3 * bi, 3 * bi + 3)
                for c in range(3 * bj, 3 * bj + 3)
            ]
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
    s.add(
        And(
            X[1][3] < X[1][4],
            # ...
        )
    )

    # 7) Check satisfiability and extract the solution if it exists
    if s.check() == sat:
        model = s.model()
        result = [
            [model.evaluate(X[i][j]).as_long() for j in range(9)] for i in range(9)
        ]
        for row in result:
            print(row)
    else:
        """sudoku.py

        Pure-Python backtracking Sudoku solver.

        Usage:
          - Edit the `puzzle` variable below (9x9 list of ints, 0 for blanks).
          - Run `python3 sudoku.py`.
          - The script prints the solved grid and the concatenated bottom row (last row).
        """

        from typing import List, Optional, Tuple

        Puzzle = List[List[int]]

        # Example puzzle. Replace zeros with your puzzle clues.
        puzzle: Puzzle = [
            [5, 3, 0, 0, 7, 0, 0, 0, 0],
            [6, 0, 0, 1, 9, 5, 0, 0, 0],
            [0, 9, 8, 0, 0, 0, 0, 6, 0],
            [8, 0, 0, 0, 6, 0, 0, 0, 3],
            [4, 0, 0, 8, 0, 3, 0, 0, 1],
            [7, 0, 0, 0, 2, 0, 0, 0, 6],
            [0, 6, 0, 0, 0, 0, 2, 8, 0],
            [0, 0, 0, 4, 1, 9, 0, 0, 5],
            [0, 0, 0, 0, 8, 0, 0, 7, 9],
        ]

        def find_empty(grid: Puzzle) -> Optional[Tuple[int, int]]:
            for i in range(9):
                for j in range(9):
                    if grid[i][j] == 0:
                        return i, j
            return None

        def valid(grid: Puzzle, r: int, c: int, val: int) -> bool:
            # row
            if any(grid[r][j] == val for j in range(9)):
                return False
            # col
            if any(grid[i][c] == val for i in range(9)):
                return False
            # box
            br, bc = 3 * (r // 3), 3 * (c // 3)
            for i in range(br, br + 3):
                for j in range(bc, bc + 3):
                    if grid[i][j] == val:
                        return False
            return True

        def solve(grid: Puzzle) -> bool:
            spot = find_empty(grid)
            if not spot:
                return True
            r, c = spot
            for v in range(1, 10):
                if valid(grid, r, c, v):
                    grid[r][c] = v
                    if solve(grid):
                        return True
                    grid[r][c] = 0
            return False

        def print_grid(grid: Puzzle) -> None:
            for row in grid:
                print(" ".join(str(x) for x in row))

        if __name__ == "__main__":
            g = [row[:] for row in puzzle]
            if solve(g):
                print("Solved Sudoku:")
                print_grid(g)
                bottom = "".join(str(d) for d in g[8])
                print("\nConcatenated bottom row:")
                print(bottom)
            else:
                print("No solution found")

"""solve_8queen.py

Find and print one valid solution to the 8-queens problem.

Usage: python3 solve_8queen.py
Prints board rows as column indices (0-based) and a visual board.
"""

from typing import List, Optional

N = 8


def solve_nqueens(n: int) -> Optional[List[int]]:
    cols = [-1] * n

    def is_safe(r, c):
        for pr in range(r):
            pc = cols[pr]
            if pc == c or abs(pc - c) == abs(pr - r):
                return False
        return True

    def dfs(r):
        if r == n:
            return True
        for c in range(n):
            if is_safe(r, c):
                cols[r] = c
                if dfs(r + 1):
                    return True
                cols[r] = -1
        return False

    if dfs(0):
        return cols
    return None


if __name__ == "__main__":
    sol = solve_nqueens(N)
    if sol is None:
        print("No solution found")
    else:
        print("One 8-queen solution (row->col):")
        print(sol)
        print("\nVisual:")
        for r in range(N):
            row = ["."] * N
            row[sol[r]] = "Q"
            print(" ".join(row))

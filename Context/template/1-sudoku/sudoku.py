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

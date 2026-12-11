def solve_n_queens(n: int) -> list[list[str]]:
    solutions = []
    board = [["."] * n for _ in range(n)]

    # Track occupied columns and diagonals
    cols = set()
    pos_diag = set()  # (row + col) stays constant
    neg_diag = set()  # (row - col) stays constant

    def backtrack(row: int):
        # Base case: all N queens are placed
        if row == n:
            solutions.append(["".join(r) for r in board])
            return

        for col in range(n):
            if col in cols or (row + col) in pos_diag or (row - col) in neg_diag:
                continue

            # Place queen
            board[row][col] = "Q"
            cols.add(col)
            pos_diag.add(row + col)
            neg_diag.add(row - col)

            # Recurse to next row
            backtrack(row + 1)

            # Backtrack (remove queen)
            board[row][col] = "."
            cols.remove(col)
            pos_diag.remove(row + col)
            neg_diag.remove(row - col)

    backtrack(0)
    return solutions


# Example usage for N = 4
if __name__ == "__main__":
    results = solve_n_queens(4)
    print(f"Total solutions: {len(results)}\n")
    for idx, sol in enumerate(results, 1):
        print(f"Solution {idx}:")
        for line in sol:
            print(line)
        print()

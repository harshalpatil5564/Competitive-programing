def is_valid(s: str) -> bool:
    stack = []
    matching = {
        ')': '(',
        '}': '{',
        ']': '['
    }

    for char in s:
        if char in matching:
            if not stack or stack[-1] != matching[char]:
                return False
            stack.pop()
        else:
            stack.append(char)

    return len(stack) == 0


if __name__ == "__main__":
    test_cases = ["()", "()[]{}", "(]", "([)]", "{[]}"]

    for test in test_cases:
        print(f"{test}: {is_valid(test)}")

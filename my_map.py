from collections.abc import Callable

def my_map(nums: list[int], func: Callable[[int], int]) -> list[int]:
    return [func(n) for n in nums]


print(my_map([1, 2, 3, 4], lambda x : x * 2))
print(my_map([1, 2, 3, 4], lambda x : x % 2))
print(my_map([1, 2, 3, 4], lambda x : x / 2))

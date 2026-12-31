from collections import Counter

def minWindow(s: str, t: str) -> str:
    if not s or not t or len(t) > len(s):
        return ""

    need = Counter(t)
    required = len(need)

    window = {}
    formed = 0
    left = 0

    best_len = float("inf")
    best_range = (0, 0)

    for right, ch in enumerate(s):
        window[ch] = window.get(ch, 0) + 1
        if ch in need and window[ch] == need[ch]:
            formed += 1

        while left <= right and formed == required:
            window_len = right - left + 1
            if window_len < best_len:
                best_len = window_len
                best_range = (left, right)

            out_ch = s[left]
            window[out_ch] -= 1
            if out_ch in need and window[out_ch] < need[out_ch]:
                formed -= 1
            left += 1

    return "" if best_len == float("inf") else s[best_range[0]:best_range[1] + 1]

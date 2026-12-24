A `HashMap<K, V>` in Java (`java.util`) stores data as **key-value pairs** and gives you **$O(1)$ average time complexity** for lookups, insertions, and deletions. Every key must be unique, while values can be duplicated.

1. **Hashing:** when we pass a key, `HashMap` calls `key.hashCode()` and applies a bit-mixing function to compute an array index (a **bucket**).
2. **Buckets:** Internally, a `HashMap` is an array of nodes (default capacity: **16**). Each slot holds a node containing `hash`, `key`, `value`, and `next`.
3. **Collisions & Treeification:** If two distinct keys land in the same bucket, they form a linked list. Once a single bucket reaches **8 nodes** (and the table capacity is at least 64), Java converts that linked list into a balanced **Red-Black Tree**, keeping worst-case lookup time at $O(\log n)$ instead of $O(n)$.
4. **Resizing (Rehashing):** When the number of entries exceeds `capacity * loadFactor` (default load factor is **0.75**, so 12 entries for capacity 16), the array doubles in size and all existing entries are rehashed into new buckets.

**Example**:
```java
import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        // initialize
        Map<String, Integer> scores = new HashMap<>();

        // insert / update
        scores.put("Alice", 92);
        scores.put("Bob", 85);
        scores.put("Alice", 95); // overwrites Alice's value to 95

        // insert if key is absent
        scores.putIfAbsent("Charlie", 88);

        // retrieve - get(K) and getOrDefault(K, default)
        int aliceScore = scores.get("Alice");              // 95
        int daveScore = scores.getOrDefault("Dave", 0);    // 0 (avoids null)

        // check existence
        boolean hasBob = scores.containsKey("Bob");        // true
        boolean hasPerfect = scores.containsValue(100);    // false

        // remove
        scores.remove("Bob"); // Deletes "Bob" entry

        // iterate through entries
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

```
```

**Common Methods & Time Complexity**

| Operation | Method | Average Time | Worst Case (Java 8+) | Notes |
| --- | --- | --- | --- | --- |
| **Insert / Update** | `put(key, val)` | $O(1)$ | $O(\log n)$ | Returns previous value, or `null` if key was new |
| **Conditional Insert** | `putIfAbsent(key, val)` | $O(1)$ | $O(\log n)$ | Only inserts if key does not exist or maps to `null` |
| **Lookup** | `get(key)` | $O(1)$ | $O(\log n)$ | Returns `null` if key is missing (or mapped to `null`) |
| **Safe Lookup** | `getOrDefault(key, def)` | $O(1)$ | $O(\log n)$ | Prevents `NullPointerException` when unboxing primitives |
| **Delete** | `remove(key)` | $O(1)$ | $O(\log n)$ | Removes mapping and returns the removed value |
| **Key Search** | `containsKey(key)` | $O(1)$ | $O(\log n)$ | Uses `hashCode()` and `equals()` |
| **Value Search** | `containsValue(val)` | $O(n)$ | $O(n)$ | Must scan every bucket sequentially |
| **Compute** | `computeIfAbsent(k, fn)` | $O(1)$ | $O(\log n)$ | Useful for building frequency maps or adjacency lists |


### Key Rules to Remember

* **`equals()` and `hashCode()` contract:** If you use a custom object as a key, you must override both methods. Two equal objects must produce the same hash code, and keys should be **immutable** (like `String` or `Integer`)—mutating a key after insertion breaks its bucket location.
* **`null` support:** `HashMap` allows **one `null` key** (stored at bucket `0`) and **multiple `null` values**.
* **No ordering guarantee:** Entries are not stored in insertion or sorted order. Use `LinkedHashMap` for insertion order or `TreeMap` for sorted keys.
* **Not thread-safe:** Concurrent modifications across threads can cause race conditions. Use `ConcurrentHashMap` in multi-threaded code.

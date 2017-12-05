# RandomizedCollection in Java

Store one array-list slot per occurrence. A hash map tracks each value's current indices in a LinkedHashSet, whose first entry is accessible without scanning empty buckets.

- **insert(value)** always adds an occurrence. It returns true only when the value was previously absent.
- **remove(value)** removes one occurrence and returns false if none exists. Fill the vacated slot with the final occurrence and update its index. When both values are equal, both index updates apply to the same set. Remove the map entry only after all updates and only if the set is empty.
- **getRandom()** samples a uniformly random slot. If 5 appears twice and 9 once, the chance of drawing 5 is 2/3. Sampling an empty collection throws NoSuchElementException.

## Big O complexity

| Operation | Time |
| --- | --- |
| insert | O(1) expected amortized |
| remove | O(1) expected amortized |
| getRandom | O(1) expected |

Removal moves at most one occurrence. Hash operations take expected constant time, with occasional resizing. For n current occurrences, the collection stores O(n) live values and index entries. Java backing arrays may retain capacity after deletions.

## Run

```sh
javac RandomizedCollection.java
java RandomizedCollection
```

The second insert adds another 5 and reports that 5 was already present. After one removal, sampling still returns 5.

```text
true
false
true
5
```

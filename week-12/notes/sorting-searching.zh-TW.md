# Week 12：Sorting and Searching（排序與搜尋）

**繁體中文版** · English（尚未整理）

> 個人學習筆記，課堂內容以自己的話重新整理。本文不含投影片圖片，標註的頁碼只用來對照課程講義；範例程式都是自己寫的（依講義演算法改寫並修正語法），輸出都是實際用 `javac` / `java`（JDK 25）跑出來的。

- 課程：CSYE6200（Fall 2026）
- 單元：Sorting and Searching Algorithms（`13_Sorting+and+Searching+Algorithms.pptx`，共 42 張；p.1–41 都有整理）
- 日期：2026-12-01（Recursion 講完後換到這份；目前是課前預習版，上課後再補課堂討論）
- 講義大綱（p.2）：排序介紹 → Selection Sort → Insertion Sort → Merge Sort → Sequential Search → Binary Search
- 可執行的範例程式：[`../src/`](../src)（Sort、BubbleSort、SelectionSort、InsertionSort、MergeSort、Searching）
- 先備：[Recursion](recursion.zh-TW.md)（merge sort、binary search 都是 recursion）；Week 10 [Generics](../../week-10/notes/generics.zh-TW.md)（`<T extends Comparable<T>>`）；Week 11 `Comparable` / `compareTo`

## 目錄

1. [什麼是排序，為什麼要 Comparable（p.3–4）](#1-什麼是排序為什麼要-comparablep34)
2. [Selection Sort：每次挑最小的（p.5–12）](#2-selection-sort每次挑最小的p512)
3. [Insertion Sort：像整理手上的牌（p.13–20）](#3-insertion-sort像整理手上的牌p1320)
4. [Merge Sort：切一半、排好、合併（p.21–30）](#4-merge-sort切一半排好合併p2130)
5. [Java 內建：Arrays.sort（p.31）](#5-java-內建arrayssortp31)
6. [Sequential Search：一個一個找（p.32–36）](#6-sequential-search一個一個找p3236)
7. [Binary Search：排好才能用，每次砍一半（p.37–41）](#7-binary-search排好才能用每次砍一半p3741)
8. [總整理：複雜度比較](#8-總整理複雜度比較)
9. [講義語法與用字更正](#9-講義語法與用字更正)
10. [常見錯誤](#10-常見錯誤)
11. [檢查清單](#11-檢查清單)
12. [課堂即時紀錄（2026-12-01）](#12-課堂即時紀錄2026-12-01)

---

## 1. 什麼是排序，為什麼要 Comparable（p.3–4）

**Sorting（排序）**：把東西照**遞增（ascending）**或**遞減（descending）**排好。例如數字由小到大、字串照字母順序。排序演算法很多：selection、insertion、bubble、merge、radix、shell……這份講義講前三種中的 selection、insertion，再加 merge。

### 要排序，元素一定要能比大小

排序的核心動作是「**比較兩個元素誰比較小**」。`int` 可以直接用 `<`，但物件（`String`、`Integer`、自己寫的 class）不能用 `<`，要靠 **`compareTo`**。所以 p.4 說：要排序的物件**必須 implement `Comparable`**。

```java
public static <T extends Comparable<T>> void sort(T[] a, int n) { ... }
```

讀法（Week 10 Generics 的 upper bound）：

- `<T ...>`：這是一個 generic method，`T` 是任何型別。
- `T extends Comparable<T>`：但 `T` 一定要 implement `Comparable<T>`，也就是**保證有 `compareTo` 可以呼叫**。沒有 implement 的 class 傳進來，compile 就會錯。
- `a.compareTo(b)`：`< 0` 表示 a 比 b 小，`0` 一樣，`> 0` 表示 a 比 b 大（Week 11 星巴克例子）。

### Comparable&lt;T&gt; 是什麼

`Comparable<T>` 是 Java 內建的 **interface**，在 `java.lang`，不用 `import`。它只規定一個 method：

```java
public interface Comparable<T> {
    int compareTo(T other);
}
```

- 一個 class implement 了它，它的物件就**能比大小**。
- `<T>` 是 Week 10 的 generic：**跟哪一種型別比**。`Comparable<Drink>` = Drink 跟 Drink 比。
- `a.compareTo(b)` 的回傳值：

| 回傳 | 意思 | 排序時 |
|---|---|---|
| 負數 | a 比 b 小 | a 排在前面 |
| 0 | 一樣大 | 順序不重要 |
| 正數 | a 比 b 大 | a 排在後面 |

- `String`（照字母）、`Integer`、`Double` 等內建 class 都已經 implement 了，所以 `Integer[]`、`String[]` 可以直接排序。
- `int` 這種 primitive 不是物件，沒有 method，直接用 `<`；要放進 generic 的 `T[]` 時用 wrapper class `Integer`（Week 5）。

#### 之前在哪裡學過

| 單元 | 內容 |
|---|---|
| Week 10 Generics | 白板：`Comparable` 是 **upper bound**，`<T extends Comparable<T>>` 限制 T 一定能比大小；找最大值的 `Max.java`；`Circle implements Comparable`（[generics 筆記第 11 節](../../week-10/notes/generics.zh-TW.md)） |
| Week 11 Collections | 課堂「What is Comparable / how to implement」：星巴克 `Drink implements Comparable<Drink>` 依製作時間比；`Collections.sort`、`max`、`PriorityQueue` 都靠它；沒 implement 的 `Cup` 放進 `PriorityQueue` 丟 `ClassCastException`（[collections 筆記](../../week-11/notes/collections.zh-TW.md)） |
| Week 12 Sorting（本份） | p.4：要排序的物件一定要 implement `Comparable`；講義程式都用 `<T extends Comparable<? super T>>` |

#### 自己的 class 怎麼 implement

```java
public class Drink implements Comparable<Drink> {
    private String name;
    private int minutes;   // 製作時間

    public Drink(String name, int minutes) {
        this.name = name;
        this.minutes = minutes;
    }

    @Override
    public int compareTo(Drink other) {
        return Integer.compare(this.minutes, other.minutes);   // 時間短的排前面
    }

    @Override
    public String toString() {
        return name + "(" + minutes + ")";
    }
}
```

`Integer.compare(x, y)` 會幫忙回傳負數 / 0 / 正數。不要寫 `this.minutes - other.minutes`，數字很大時相減可能 overflow 變號。

拿今天的 `SelectionSort.selectionSort` 和 `Searching.binarySearch` 來用（實際跑的結果）：

```text
latte.compareTo(tea) = 1
tea.compareTo(latte) = -1
tea.compareTo(tea)   = 0
selectionSort: [Tea(2), Americano(3), Latte(4), Frappuccino(6)]
binarySearch Tea(2)? true
```

排序的程式完全沒改，只是 `Drink` 有了 `compareTo`，它就知道「誰比較小」。

#### 沒有 implement 會怎樣

`Cup` 沒有 implement `Comparable`，傳進 `selectionSort` **直接編譯錯誤**：

```text
error: no suitable method found for selectionSort(Cup[],int,int)
    ...
      (inference variable T#2 has incompatible bounds
        upper bounds: Comparable<? super T#2>
        lower bounds: Cup)
```

意思是：`T` 的上限（upper bound）要求是 `Comparable`，但 `Cup` 不是。這就是 `<T extends Comparable<...>>` 的用處：**錯誤在 compile time 就被擋下來**。對照 Week 11：`PriorityQueue` 沒有用這種 bound，所以 `Cup` 要到 **runtime** 才丟 `ClassCastException`。

#### compareTo 和 equals 要一致

binary search 用 `compareTo` 決定往左還是往右，但判斷「找到了」用的是 `equals`（p.41）。`Drink` 沒有 override `equals` 的話，用的是 `Object` 的版本，比的是**是不是同一個物件**：上面找 `tea` 找得到，是因為傳進去的就是同一個物件；如果另外 `new Drink("Tea", 2)` 去找，`compareTo` 是 0 但 `equals` 是 false，會找不到。正式寫的時候，`compareTo` 回傳 0 的兩個物件，`equals` 最好也是 true。

### `<T extends Comparable<? super T>>` 的 `? super T`

後面講義的程式寫成 `<T extends Comparable<? super T>>`，多了 `? super T`。意思是：`T` 本身或它的**父類別** implement 了 `Comparable` 都可以。例如父類別 `Shape implements Comparable<Shape>`，子類別 `Circle` 沒有自己再 implement，`Comparable<Shape>` 也能用來排 `Circle[]`。初學先記「**保證可以 `compareTo`**」就好。

---

## 2. Selection Sort：每次挑最小的（p.5–12）

### 生活例子（p.5）：照高度排書架上的書

- 笨方法：把書全拿下來，每次挑最矮的放回書架。
- 講義的方法（不用另一個書架）：**看一整排，找出最矮的，和第一格交換；再從第二格開始找最矮的，和第二格交換……**

### 課堂：in-place 和 not in-place（non-in-place）

p.5 這兩個方法剛好就是排序的兩種做法：

| | **Not in-place**（非原地） | **In-place**（原地） |
|---|---|---|
| p.5 的例子 | 把書**全部拿下來**（放到地上或另一個地方），再一本一本挑最矮的放回去 | 書**一直在書架上**，只在書架上互相**交換位置** |
| 程式上 | 要另外開一個陣列（或一大塊空間）放東西 | 只在**原本的陣列**裡 swap / 移動，最多多幾個變數（例如 `temp`） |
| 額外空間 | 跟資料一樣多 → **O(n)** | 固定幾個變數 → **O(1)** |
| 本份講義 | **Merge sort**：要一個跟原陣列一樣大的 `tmp`（p.29–30） | **Selection sort**、**insertion sort** |

重點：

- **In-place** 的意思是「**不需要跟資料量一樣大的額外空間**」，不是「完全不用任何變數」。selection sort 的 `temp`、`min`、`indexOfNextSmallest` 只是固定幾個，n 再大也一樣，所以仍然算 in-place。
- **Not in-place** 的代價是記憶體：排 1,000,000 個元素，merge sort 要多開一個 1,000,000 格的 `tmp`。好處是可以換到比較快的時間（merge sort 是 O(n log n)，selection / insertion 是 O(n²)）。
- 這和 Recursion 講義 p.14 是同一個問題：**除了時間，也要看額外用了多少記憶體**（空間複雜度）。

| 演算法 | in-place？ | 額外空間 |
|---|---|---|
| Selection sort（迴圈版） | 是 | O(1) |
| Insertion sort | 是 | O(1) |
| Merge sort | **否** | O(n) 的 `tmp`（加上 recursion stack O(log n)） |

補充（老師如果有順便講到）：另一個常和 in-place 一起講的性質是 **stable**（穩定）：一樣大的元素排完後，原本誰在前面還是誰在前面。insertion sort 和 merge sort 是 stable；selection sort 因為會遠距離 swap，**不是** stable（例如 `[5a, 5b, 1]`，第一輪把 1 和 5a 交換，變成 `[1, 5b, 5a]`，兩個 5 的順序反了）。

### 演算法（p.8）

```text
for index = 0 到 n-2:
    indexOfNextSmallest = a[index] 到 a[n-1] 裡最小的那個的位置
    把 a[index] 和 a[indexOfNextSmallest] 交換
    // 現在 a[0] ≤ a[1] ≤ ... ≤ a[index]，而且這些就是整個陣列最小的幾個
```

那行 Assertion 很重要：每做完一輪，**左邊那段已經排好、而且永遠不會再動**。

### Trace：p.6–7 的 `15 2 10 8 5`

[`SelectionSort.java`](../src/SelectionSort.java)：

```text
pass 1: min = 2 at index 1, swap with a[0] -> [2, 15, 10, 8, 5]
pass 2: min = 5 at index 4, swap with a[1] -> [2, 5, 10, 8, 15]
pass 3: min = 8 at index 3, swap with a[2] -> [2, 5, 8, 10, 15]
pass 4: min = 10 at index 3, swap with a[3] -> [2, 5, 8, 10, 15]
```

和 p.6–7 圖上的 `min` / `minIndex` 一樣。注意：

- 5 個元素只要 **4 輪**（n−1 輪）：前 4 個放好，最後一個自然就是最大的。
- p.6 圖上掃描時 `min` 會一直更新（15 → 2 → … ），表示「目前看到最小的」；整排掃完才交換**一次**。
- pass 4 的最小值剛好已經在 `a[3]`，自己和自己交換，看起來沒變。

### p.9 練習答案：`9 6 2 8 4 7 5 3 1`

```text
pass 1: min = 1 at index 8, swap with a[0] -> [1, 6, 2, 8, 4, 7, 5, 3, 9]
pass 2: min = 2 at index 2, swap with a[1] -> [1, 2, 6, 8, 4, 7, 5, 3, 9]
pass 3: min = 3 at index 7, swap with a[2] -> [1, 2, 3, 8, 4, 7, 5, 6, 9]
pass 4: min = 4 at index 4, swap with a[3] -> [1, 2, 3, 4, 8, 7, 5, 6, 9]
pass 5: min = 5 at index 6, swap with a[4] -> [1, 2, 3, 4, 5, 7, 8, 6, 9]
pass 6: min = 6 at index 7, swap with a[5] -> [1, 2, 3, 4, 5, 6, 8, 7, 9]
pass 7: min = 7 at index 7, swap with a[6] -> [1, 2, 3, 4, 5, 6, 7, 8, 9]
pass 8: min = 8 at index 7, swap with a[7] -> [1, 2, 3, 4, 5, 6, 7, 8, 9]
```

### Java 程式（p.10）重點

```java
for (int index = 0; index < a.length - 1; index++) {        // 外圈：第幾格要放對
    int indexOfNextSmallest = index;
    T min = a[indexOfNextSmallest];
    for (int scan = index + 1; scan < a.length; scan++) {    // 內圈：找右邊最小的
        if (a[scan].compareTo(min) < 0) {                    // 物件用 compareTo，不能用 <
            indexOfNextSmallest = scan;
            min = a[scan];
        }
    }
    T temp = a[index];                                       // 交換（swap）三行
    a[index] = a[indexOfNextSmallest];
    a[indexOfNextSmallest] = temp;
}
```

**Swap 一定要 temp**：如果直接 `a[index] = a[j]; a[j] = a[index];`，第一行就把 `a[index]` 蓋掉了，兩格會變成一樣的值。

### 課堂程式：Sort.selectSort

老師在課堂上寫的 generic selection sort（[`Sort.java`](../src/Sort.java)）：

```java
public class Sort {
    public static <T extends Comparable<T>> void selectSort(T[] data)
    {
        for (int i = 0; i < data.length - 1; i++)
        {
            T min = data[i];
            int minIndex = i;
            for (int k = i + 1; k < data.length; k++)
            {
                if (min.compareTo(data[k]) > 0)
                {
                    min = data[k];
                    minIndex = k;
                }
            }
            T temp = data[i];
            data[i] = min;
            data[minIndex] = temp;
        }
    }
}
```

一行一行看：

| 程式 | 意思 |
|---|---|
| `public static <T extends Comparable<T>> void selectSort(T[] data)` | generic method：`T` 可以是任何**能比大小**的型別（第 1 節）；`static`，用 `Sort.selectSort(...)` 呼叫；`void`，直接改傳進來的陣列，不回傳 |
| `for (int i = 0; i < data.length - 1; i++)` | 外圈：第 `i` 格要放第 `i` 小的；跑 n−1 輪，最後一格自然是最大的 |
| `T min = data[i]; int minIndex = i;` | 先假設這一格就是最小的，同時記住**值**和**位置** |
| `for (int k = i + 1; k < data.length; k++)` | 內圈：掃右邊還沒排的 |
| `if (min.compareTo(data[k]) > 0)` | `min` 比 `data[k]` 大 → `data[k]` 比較小，就是 `data[k] < min` 的意思 |
| `min = data[k]; minIndex = k;` | 更新目前看到最小的值和位置 |
| `T temp = data[i]; data[i] = min; data[minIndex] = temp;` | swap：最小的放到第 `i` 格，原本第 `i` 格的放到最小值原本的位置 |

和講義 p.10 比：

| | 課堂 `Sort.selectSort` | 講義 p.10 |
|---|---|---|
| generic bound | `<T extends Comparable<T>>` | `<T extends Comparable<? super T>>` |
| 比較寫法 | `min.compareTo(data[k]) > 0`（min 比較大） | `a[scan].compareTo(min) < 0`（a[scan] 比較小） |
| swap 第二行 | `data[i] = min;` | `a[index] = a[indexOfNextSmallest];` |

- 兩種比較寫法意思**完全一樣**：「`min` 比 `data[k]` 大」=「`data[k]` 比 `min` 小」。
- `data[i] = min` 和 `a[index] = a[indexOfNextSmallest]` 也一樣，因為 `min` 存的就是 `data[minIndex]` 那個物件。swap 一定要先用 `temp` 存 `data[i]`，再覆蓋。
- 唯一的差別是 bound：課堂版 `Comparable<T>` 要求 `T` **自己** implement `Comparable<T>`；講義版 `? super T` 連「父類別 implement」的子類別也接受（第 1 節）。`Integer`、`String`、`Double` 兩種寫法都可以。

驗證資料寫在**同一個檔案**的 `main`（課堂版）：

```java
public static void main(String[] args)
{
    Integer array[] = {-9, 99, 25, 74, -99, 0, 25, 88};
    selectSort(array);
    for (int i = 0; i < array.length; i++)
        System.out.print((array[i] + " "));
}
```

實際跑的結果：

```text
-99 -9 0 25 25 74 88 99
```

- 負數、0、重複的 25 都排對了。`Integer` 的 `compareTo` 照數值比，所以 -99 < -9 < 0。
- `main` 和 `selectSort` 在同一個 class，又都是 `static`，所以直接寫 `selectSort(array)`，不用寫 `Sort.selectSort(array)`。
- 陣列用 `Integer[]` 而不是 `int[]`：`T` 一定要是物件（reference type）。`{-9, 99, ...}` 裡的 `int` 會自動 autoboxing 成 `Integer`。
- `Integer array[]` 和 `Integer[] array` 意思一樣，Java 兩種寫法都接受（Week 3 Arrays）。
- 同一個 method 也能排 `String[]`（`[Ann, Bob, Jim, Zoe]`）和 `Double[]`，這就是 generic 加 `Comparable` 的好處。
- 空陣列：外圈條件 `0 < -1` 一開始就不成立，什麼都不做，不會出錯。
- 不能傳 `int[]`：`T` 一定要是物件（reference type），primitive 陣列要改用 `Integer[]`。

### Recursive 版本（p.11–12）

用 Recursion 那份的想法：**這一層負責把最小的放到 `a[first]`，剩下 `a[first+1..last]` 交給小一號的自己**。

```java
if (first < last) {                       // base case：只剩 0 或 1 個，不用做
    // 找 a[first..last] 最小的，換到 a[first]
    selectionSort(a, first + 1, last);    // 小一號的同一個問題
}
```

這是 **tail recursion**（recursive call 是最後一個動作），所以和迴圈版一模一樣：`first` 就是迴圈的 `index`。

### 複雜度

- 比較次數：(n−1) + (n−2) + … + 1 = n(n−1)/2 → **O(n²)**
- **不管原本排得多好，都要比這麼多次**（每輪都要掃完右邊才知道誰最小）。
- 交換次數最多 n−1 次（每輪只換一次），這是 selection sort 的優點。

### 課堂：Bubble sort 和 selection sort

Bubble sort 在講義只出現在 p.3 的清單裡，老師上課拿它和 selection sort 比較。

#### Bubble sort 怎麼做

**一直比較相鄰的兩個，順序錯了就交換。** 一輪從頭比到尾，最大的就會像泡泡一樣一路「浮」到最右邊。

```text
for pass = 1 到 n-1:
    for i = 0 到 n-1-pass:
        如果 a[i] > a[i+1]，交換 a[i] 和 a[i+1]
    如果這一輪完全沒交換 → 已經排好，提早結束
```

```java
for (int pass = 1; pass < a.length; pass++) {
    boolean swapped = false;
    for (int i = 0; i < a.length - pass; i++) {      // 右邊 pass-1 個已經放好，不用再比
        if (a[i].compareTo(a[i + 1]) > 0) {          // 相鄰兩個順序錯 → 交換
            T temp = a[i];
            a[i] = a[i + 1];
            a[i + 1] = temp;
            swapped = true;
        }
    }
    if (!swapped) break;                             // 一整輪都沒換 → 已經排好
}
```

[`BubbleSort.java`](../src/BubbleSort.java) 用 p.6 同一組 `15 2 10 8 5`：

```text
pass 1: [2, 10, 8, 5, 15]   (a[4..] in final place)
pass 2: [2, 8, 5, 10, 15]   (a[3..] in final place)
pass 3: [2, 5, 8, 10, 15]   (a[2..] in final place)
pass 4: [2, 5, 8, 10, 15]   (a[1..] in final place)
no swap in this pass -> already sorted, stop
```

pass 1 的細節：15 和 2 比 → 換；15 和 10 比 → 換；15 和 8 → 換；15 和 5 → 換。15 一路被換到最後。

p.9 的 `9 6 2 8 4 7 5 3 1`：

```text
pass 1: [6, 2, 8, 4, 7, 5, 3, 1, 9]
pass 2: [2, 6, 4, 7, 5, 3, 1, 8, 9]
pass 3: [2, 4, 6, 5, 3, 1, 7, 8, 9]
pass 4: [2, 4, 5, 3, 1, 6, 7, 8, 9]
pass 5: [2, 4, 3, 1, 5, 6, 7, 8, 9]
pass 6: [2, 3, 1, 4, 5, 6, 7, 8, 9]
pass 7: [2, 1, 3, 4, 5, 6, 7, 8, 9]
pass 8: [1, 2, 3, 4, 5, 6, 7, 8, 9]
```

注意最小的 1 每一輪只能**往左移一格**，所以要 8 輪才走到最前面。

#### 兩個的差別

| | Bubble sort | Selection sort |
|---|---|---|
| 每一輪放好哪一個 | **最大的**浮到**最右邊** | **最小的**換到**最左邊** |
| 已排好的部分 | 右邊 | 左邊 |
| 怎麼交換 | 相鄰兩個比，錯了**馬上換**，一輪可能換很多次 | 整排看完找到最小的，一輪**只換一次** |
| 比較次數 | 最多 n(n−1)/2 → O(n²) | 固定 n(n−1)/2 → O(n²) |
| 交換次數 | 最多 n(n−1)/2 → O(n²) | 最多 n−1 → O(n) |
| 已經排好時 | 一輪沒交換就停 → **O(n)** | 還是要掃完 → O(n²) |
| in-place | 是 | 是 |
| stable | **是**（只換相鄰、一樣大不換） | 否（遠距離 swap） |

實際數比較和交換次數（selection 只在位置不同時才算一次交換）：

```text
[15, 2, 10, 8, 5]      bubble: 10 comparisons,  7 swaps   selection: 10 comparisons,  3 swaps
p.9 array              bubble: 36 comparisons, 27 swaps   selection: 36 comparisons,  7 swaps
already sorted 1..5    bubble:  4 comparisons,  0 swaps   selection: 10 comparisons,  0 swaps
reversed 5..1          bubble: 10 comparisons, 10 swaps   selection: 10 comparisons,  2 swaps
```

讀這張表：

- 打亂的資料：比較次數一樣，但 **bubble 交換多很多**（p.9：27 次 vs 7 次），所以 selection 通常比較快。
- 已經排好的資料：bubble 一輪就發現沒交換，只比 4 次；selection 不知道已經排好，還是比 10 次。
- 兩個都是 O(n²)，n 大的時候都很慢，要用 merge sort 這種 O(n log n) 的（第 4 節）。

---

## 3. Insertion Sort：像整理手上的牌（p.13–20）

### 生活例子（p.13–14）

整理書架：發現某本書比右邊那本高，就把右邊那本拿出來，把高的往右推，再把矮的插進空出來的位置；繼續往左比，需要就再換。

更常見的比喻：**打牌時整理手上的牌**，拿到一張新牌，從右往左找到它該在的位置插進去。

### 演算法（p.15、p.18）

- 把陣列分成兩部分：**左邊已排好（sorted）**、**右邊還沒排（unsorted）**。
- 一開始 sorted 只有第一個元素。
- 每一輪：拿 unsorted 的**第一個**，插進 sorted 裡正確的位置，sorted 就多一個。

```text
for unsorted = first + 1 到 last:
    nextToInsert = a[unsorted]
    insertInOrder(nextToInsert, a, first, unsorted - 1)   // 插進已排好的 a[first..unsorted-1]
```

### Trace：p.16 的 `5 15 2 10 8`

[`InsertionSort.java`](../src/InsertionSort.java)：

```text
pass 1: insert 15 at index 1 -> [5, 15, 2, 10, 8]   sorted part: a[0..1]
pass 2: insert 2 at index 0 -> [2, 5, 15, 10, 8]   sorted part: a[0..2]
pass 3: insert 10 at index 2 -> [2, 5, 10, 15, 8]   sorted part: a[0..3]
pass 4: insert 8 at index 2 -> [2, 5, 8, 10, 15]   sorted part: a[0..4]
```

p.17 的 `8 2 6 4 9 7 1`：

```text
pass 1: insert 2 at index 0 -> [2, 8, 6, 4, 9, 7, 1]
pass 2: insert 6 at index 1 -> [2, 6, 8, 4, 9, 7, 1]
pass 3: insert 4 at index 1 -> [2, 4, 6, 8, 9, 7, 1]
pass 4: insert 9 at index 4 -> [2, 4, 6, 8, 9, 7, 1]   <- 9 已經比左邊大，不用動
pass 5: insert 7 at index 3 -> [2, 4, 6, 7, 8, 9, 1]
pass 6: insert 1 at index 0 -> [1, 2, 4, 6, 7, 8, 9]   <- 1 最小，一路推到最前面
```

### p.19 練習答案：`9 6 2 4 8 7 5 3 1`

```text
pass 1: insert 6 at index 0 -> [6, 9, 2, 4, 8, 7, 5, 3, 1]
pass 2: insert 2 at index 0 -> [2, 6, 9, 4, 8, 7, 5, 3, 1]
pass 3: insert 4 at index 1 -> [2, 4, 6, 9, 8, 7, 5, 3, 1]
pass 4: insert 8 at index 3 -> [2, 4, 6, 8, 9, 7, 5, 3, 1]
pass 5: insert 7 at index 3 -> [2, 4, 6, 7, 8, 9, 5, 3, 1]
pass 6: insert 5 at index 2 -> [2, 4, 5, 6, 7, 8, 9, 3, 1]
pass 7: insert 3 at index 1 -> [2, 3, 4, 5, 6, 7, 8, 9, 1]
pass 8: insert 1 at index 0 -> [1, 2, 3, 4, 5, 6, 7, 8, 9]
```

### Java 程式（p.20）重點

```java
for (int index = start + 1; index < end; index++) {
    T next = a[index];                 // 要插進去的那個（講義變數名叫 min，其實不是最小值）
    int position = index;
    while (position > start && next.compareTo(a[position - 1]) < 0) {
        a[position] = a[position - 1]; // 比 next 大的往右移一格
        position--;
    }
    a[position] = next;                // 放進空出來的位置
}
```

- 不是一直 swap，而是**先把 next 拿在手上，大的往右「移」，最後放一次**。
- `while` 的兩個條件順序不能換：先檢查 `position > start`，才不會讀到 `a[-1]`。
- 講義這版的 `end` 是**不包含**的（`index < end`），呼叫時傳 `a.length`。

### Selection vs Insertion

| | Selection | Insertion |
|---|---|---|
| 每一輪做什麼 | 從**右邊沒排的**挑最小的，換到最前面 | 拿右邊第一個，插進**左邊已排好**的地方 |
| 左邊那段 | 已經是**最終位置**，不會再動 | 排好了，但之後可能被插隊、往右移 |
| 最壞 | O(n²) | O(n²)（例如完全倒過來） |
| 已經排好時 | 還是 O(n²) | **O(n)**：每個只比一次就停 |

---

## 4. Merge Sort：切一半、排好、合併（p.21–30）

### 為什麼要更快的方法（p.21）

Selection、insertion（還有 shell）在陣列小的時候夠用；陣列很大、又常常要排時，O(n²) 太慢了。

### 想法（p.22）

1. 把陣列**切成兩半**
2. 把兩半**分別排好**（用 recursion：一樣的問題，小一半）
3. 把兩個排好的半邊**合併（merge）**成一個排好的陣列

這是 **divide and conquer**，很適合用 recursion 寫（Recursion 筆記第 6 節「用中間元素」印 array 的同一種切法）。

### 演算法（p.25）

```text
mergeSort(a, tempArray, first, last):
    if first < last:                          // base case：只剩 1 個，本來就排好了
        mid = (first + last) / 2
        mergeSort(a, tempArray, first, mid)   // 左半
        mergeSort(a, tempArray, mid + 1, last)// 右半
        把排好的 a[first..mid] 和 a[mid+1..last] 合併（用 tempArray）
```

### Merge 怎麼合併（p.24、p.30）

兩個已排好的半邊，各放一根手指在最前面：

1. 比兩根手指指的數，**小的那個抄到 temp**，那根手指往右移。
2. 重複到其中一邊用完。
3. 另一邊剩下的**直接全部抄過去**（本來就排好了）。
4. 把 temp 抄回原陣列。

例如 `[3, 5, 7, 9]` 和 `[0, 2, 4, 6]`：0 → 2 → 3 → 4 → 5 → 6 → 7，左邊剩 9 直接抄 → `[0, 2, 3, 4, 5, 6, 7, 9]`。

### Trace：p.27 的 `7 5 9 3 6 0 2 4`

[`MergeSort.java`](../src/MergeSort.java) 印出每一次 merge：

```text
merge 1: [7] + [5] -> [5, 7]
merge 2: [9] + [3] -> [3, 9]
merge 3: [5, 7] + [3, 9] -> [3, 5, 7, 9]
merge 4: [6] + [0] -> [0, 6]
merge 5: [2] + [4] -> [2, 4]
merge 6: [0, 6] + [2, 4] -> [0, 2, 4, 6]
merge 7: [3, 5, 7, 9] + [0, 2, 4, 6] -> [0, 2, 3, 4, 5, 6, 7, 9]
```

對照 p.27 的圖：圖上的編號 1–21 是**執行順序**。上半部（1–4、6–8、11–14、16–18）是一直切的 recursive call，下半部（5、9、10、15、19、20、21）是 merge。我印的 merge 1–7 就是圖上的 5、9、10、15、19、20、21。

注意順序：**左半邊整個排完（merge 3）才開始處理右半邊**。這就是 recursion 的 call stack：先一路往左深入，左邊做完 pop 回來，才呼叫右邊。

p.28 的重點句：merge sort **真正移動元素是在 merge 的時候，不是在 recursive call 的時候**。recursive call 只負責「切」，數字一個都沒動。

### p.28 練習答案：`9 6 2 4 8 7 5 3`

```text
merge 1: [9] + [6] -> [6, 9]
merge 2: [2] + [4] -> [2, 4]
merge 3: [6, 9] + [2, 4] -> [2, 4, 6, 9]
merge 4: [8] + [7] -> [7, 8]
merge 5: [5] + [3] -> [3, 5]
merge 6: [7, 8] + [3, 5] -> [3, 5, 7, 8]
merge 7: [2, 4, 6, 9] + [3, 5, 7, 8] -> [2, 3, 4, 5, 6, 7, 8, 9]
```

### Java 程式（p.29–30）重點

- 公開的 `mergeSort(T[] a)` 先開一個和 `a` 一樣大的 `tmp`，再呼叫 private 的 recursive 版本。`tmp` 只開**一次**，所有 merge 共用。
- `(T[]) new Comparable<?>[a.length]`：Java **不能 `new T[n]`**（Week 10：generic 型別在 runtime 被 erase 掉），所以先開 `Comparable[]` 再 cast，compiler 會給 unchecked warning。
- `merge(a, tmp, left, center + 1, right)`：左半是 `left..right-1`，右半是 `right..rightEnd`（參數名稱有點容易混淆）。
- `<= 0` 而不是 `< 0`：一樣大時先拿左邊的，相同的值保持原本順序（**stable**）。
- 完整程式（每一步都有中文註解，對照 p.23 的 ①–④ 步驟和 p.27 的編號 1–21）：[複習筆記 3.6 節](sorting-complexity-review.zh-TW.md#36-完整程式中文註解對照投影片步驟)、[`MergeSortAnnotated.java`](../src/MergeSortAnnotated.java)。

### 複雜度

- 每一「層」merge 加起來剛好處理 n 個元素；切一半一直切，共 log₂ n 層 → **O(n log n)**。
- 最好、最壞、平均都是 O(n log n)。
- 代價：要多一個和原陣列一樣大的 `tmp` → 額外空間 **O(n)**。

n = 1,000,000 時：n² = 10¹²，n log n ≈ 2 × 10⁷，差了約五萬倍。

---

## 5. Java 內建：Arrays.sort（p.31）

`java.util.Arrays` 已經寫好排序，實際寫程式直接用：

| 呼叫 | 用的演算法（講義） |
|---|---|
| `Arrays.sort(int[] a)` 等 primitive 陣列 | quick sort |
| `Arrays.sort(Object[] a)`（`String[]`、`Integer[]`…） | merge sort（物件要 `Comparable`） |
| `Arrays.sort(a, first, after)` | 只排 `a[first]` 到 `a[after - 1]`，**after 不包含** |

```text
Arrays.sort(int[]):    [2, 3, 4, 5, 6, 7, 8, 9]
Arrays.sort(String[]): [Ann, Bob, Jim, Zoe]
Arrays.sort(a, 1, 4):  [9, 2, 4, 6, 8, 7]       <- 原本 {9, 6, 2, 4, 8, 7}，只排了 index 1~3
```

補充：現在的 JDK 對 primitive 用的是 dual-pivot quicksort，對物件用的是 TimSort（merge sort 加 insertion sort 的改良版）。物件要用 stable 的排序，是因為物件可能有其他欄位，一樣大的不應該被打亂順序。

---

## 6. Sequential Search：一個一個找（p.32–36）

**Searching**：在一群資料裡找一個特定的東西，叫 **target**（要找的目標）。兩種方法：linear（sequential）search 和 binary search。

### 迴圈版（p.33）

從頭開始一個一個比，找到就停：

```java
boolean found = false;
for (int index = 0; !found && (index < numberOfEntries); index++) {
    if (anEntry.equals(list[index]))
        found = true;
}
return found;
```

- 條件裡的 `!found`：找到之後下一圈就不跑了。
- 物件比相等用 **`equals`**，不是 `==`（`==` 比的是是不是同一個物件的 reference）。

p.34：在 `9 5 8 4 7` 找 8：看 9（不是）→ 看 5（不是）→ 看 8（找到）。p.35：找一個不在裡面的數，要**全部看完**才知道沒有。

### Recursive 版（p.36）

和 Recursion 筆記「用第一個元素」印 array 一樣的拆法：

```text
如果沒有元素了（first > last）     → false   （base case 1）
如果 a[first] 就是要找的           → true    （base case 2）
否則                               → 找 a[first + 1..last]（小一號）
```

```text
contains 8? true, contains 6? false
recursive search 8? true, 6? false
```

### 複雜度

最好 1 次（第一個就是），最壞 n 次（最後一個或不在裡面）→ **O(n)**。**資料不用排好**也能用。

---

## 7. Binary Search：排好才能用，每次砍一半（p.37–41）

### 想法（p.37）

如果陣列**已經排好**（`a[0] ≤ a[1] ≤ … ≤ a[n-1]`），找 7 的時候看到 `a[5] = 9`，就知道 `a[5]` 以後都比 7 大，**整半可以不用看**。

像翻字典：不會從第一頁翻，而是翻中間，看太前面還是太後面，再翻那一半的中間。

### 演算法（p.38）

```text
mid = (first + last) / 2
if first > last                  → false（範圍空了，找不到）
else if target == a[mid]         → true
else if target < a[mid]          → 找左半 a[first..mid-1]
else                             → 找右半 a[mid+1..last]
```

### Trace：p.39 找 8

[`Searching.java`](../src/Searching.java)，陣列 `2 4 5 7 8 10 12 15 18 21 24 26`：

```text
  look at a[5] = 10  (range 0..11)    8 < 10 → 左半
  look at a[2] = 5  (range 0..4)      8 > 5  → 右半
  look at a[3] = 7  (range 3..4)      8 > 7  → 右半
  look at a[4] = 8  (range 4..4)      8 = 8  → 找到
found? true
```

和 p.39 一樣：10 → 5 → 7 → 8。找不在裡面的 16：

```text
  look at a[5] = 10  (range 0..11)
  look at a[8] = 18  (range 6..11)
  look at a[6] = 12  (range 6..7)
  look at a[7] = 15  (range 7..7)
  first 8 > last 7 -> not found
found? false
```

最後 `first > last`：範圍縮到空了，就是 base case「找不到」。

### Java 程式（p.41）重點

- `int mid = first + (last - first) / 2;`：和 `(first + last) / 2` 一樣，但 `first + last` 很大時可能 **int overflow** 變負的，這樣寫比較安全。
- 相等用 `equals`，大小用 `compareTo`（所以 `T` 要 `Comparable`）。
- 每次只走**一邊**（一個 recursive call），不像 merge sort 兩邊都要做。

### 複雜度

每次範圍砍一半：n → n/2 → n/4 → … → 1，大約 **log₂ n** 次 → **O(log n)**。

| n | sequential 最多 | binary 最多 |
|---|---|---|
| 12 | 12 | 4 |
| 1,000 | 1,000 | 10 |
| 1,000,000 | 1,000,000 | 20 |

代價：**一定要先排好**。只找一次的話，先花 O(n log n) 排序反而比直接 sequential 慢；要找很多次才划算。

Java 內建：`Arrays.binarySearch(a, key)`，找到回傳 index，找不到回傳**負數**。

```text
Arrays.binarySearch(nums, 7) = 5, (nums, 1) = -1 (negative = not found)
```

---

## 8. 總整理：複雜度比較

| 演算法 | 最好 | 平均 | 最壞 | 額外空間 | 重點 |
|---|---|---|---|---|---|
| Bubble sort（有提早結束） | **O(n)**（已排好） | O(n²) | O(n²) | O(1) | 相鄰比、錯了就換；交換次數多；stable |
| Selection sort | O(n²) | O(n²) | O(n²) | O(1) | 每輪挑最小的換到前面；交換次數少 |
| Insertion sort | **O(n)**（已排好） | O(n²) | O(n²) | O(1) | 小陣列、幾乎排好時很快 |
| Merge sort | O(n log n) | O(n log n) | O(n log n) | O(n) | divide and conquer、recursion、stable |
| Sequential search | O(1) | O(n) | O(n) | O(1) | 不用排好 |
| Binary search | O(1) | O(log n) | O(log n) | O(log n)（recursive 的 stack） | **一定要排好** |

和 Recursion 那份的連結：

- recursive selection sort、recursive sequential search 是 **tail recursion**，可以直接改迴圈。
- merge sort 是「用中間元素切兩半」，一層呼叫**兩次**（像 Hanoi 的樹），但每層總工作量只有 n，所以不會像 Fibonacci 爆炸。
- binary search 是「每次砍一半」，和 `x^n` 砍一半一樣是 O(log n)。

---

## 9. 講義語法與用字更正

| 頁 | 講義寫法 | 應該是 / 說明 |
|---|---|---|
| p.10 | `int IndexOfNextSmallest;` | Java 習慣變數小寫開頭：`indexOfNextSmallest`（p.8 虛擬碼就是小寫）。不影響編譯 |
| p.12 | `selectionSort(a, frist+1, last);` | 拼錯，是 `first` |
| p.12 | `for (int scan = first+1; scan < a.length; scan++)` | 應為 `scan <= last`；寫 `a.length` 會忽略 `last` 參數，只排一段時會出錯 |
| p.20 | `InsertionSort`、變數 `min` | method 名稱習慣小寫 `insertionSort`；`min` 其實是「要插入的那個」，不是最小值 |
| p.20 | `(T[] a, int start, int end)` | 這版 `end` 不包含（`index < end`），和 p.18 虛擬碼的 `last`（包含）不一樣 |
| p.29–30 | `private static void mergeSort(T[] a, ...)`、`merge(T[] a, ...)` | private 方法沒有宣告 `<T extends Comparable<? super T>>`，**編譯不會過**；要補上 |
| p.30 | 最後 `} }` | 多一個 `}` |
| p.29 | `(T[]) new Comparable<?>[a.length]` | 會有 unchecked warning，要加 `@SuppressWarnings("unchecked")` 才不會出現 |
| p.31 | `sort(type[] a, int first, int after)` | 官方參數名是 `fromIndex`、`toIndex`；`after` / `toIndex` 不包含 |

---

## 10. 常見錯誤

1. 物件用 `<` 比大小 → 編譯錯誤，要用 `compareTo`。
2. 物件用 `==` 比相等 → 比的是 reference，要用 `equals`。
3. Swap 沒用 temp → 兩格變成同一個值。
4. Selection sort 外圈跑到 `index < a.length` → 多跑一輪（不會錯，但沒必要）。
5. Insertion sort `while` 條件順序寫反 → `a[-1]` 丟 `ArrayIndexOutOfBoundsException`。
6. 對**沒排好**的陣列用 binary search → 可能回傳找不到，但其實在裡面。
7. Binary search 寫成 `first..mid` / `mid..last`（沒有 `-1` / `+1`）→ 範圍可能縮不下去，變成無限遞迴。
8. 以為 merge sort 在 recursive call 時就在排 → 真正排的是 merge。
9. `Arrays.sort(a, first, after)` 以為 `after` 有包含。

---

## 11. 檢查清單

- [ ] 能解釋為什麼要 `T extends Comparable<T>`，`compareTo` 回傳值的意思
- [ ] 能手寫 selection sort，並 trace p.9 的練習
- [ ] 能說出 selection sort 每一輪做完後，哪一段已經是最終位置
- [ ] 能手寫 insertion sort，並 trace p.19 的練習
- [ ] 能說出 insertion sort 為什麼在「已經排好」時是 O(n)
- [ ] 能畫出 merge sort 切開和合併的樹，並 trace p.28 的練習
- [ ] 能手動 merge 兩個排好的陣列
- [ ] 能說出 merge sort 為什麼是 O(n log n)，額外空間多少
- [ ] 能寫出 sequential search 的迴圈版和 recursive 版
- [ ] 能 trace binary search，說出找不到時怎麼停
- [ ] 能說出 binary search 的前提和複雜度
- [ ] 能填出第 8 節的複雜度表

---

## 12. 課堂即時紀錄（2026-12-01）

- Recursion 講完 tail recursion 之後，換到這份投影片。
- 老師講 **in-place / not in-place（non-in-place）** sorting：對應 p.5 書架的兩種方法（全部拿下來 vs 在書架上交換），整理在第 2 節。
- 老師比較 **bubble sort 和 selection sort**：bubble 相鄰比、錯了就換，最大的浮到右邊；selection 每輪挑最小的換一次。trace、比較和交換次數整理在第 2 節。
- 複習 **`Comparable<T>`**（Week 10 upper bound、Week 11 星巴克 `Drink`）：是什麼、怎麼 implement、沒 implement 會編譯錯誤、`compareTo` 和 `equals` 要一致，整理在第 1 節。
- **課堂程式 `Sort.selectSort`**：generic selection sort（`<T extends Comparable<T>>`、`min.compareTo(data[k]) > 0`），和講義 p.10 對照，整理在第 2 節。
- 2026-12-08：從 p.10 開始複習。老師說 recursive selection sort 的 **base case** 是 `first == last`（只剩 1 個元素，直接 return）。問答整理成[複習筆記：Trace、Base Case、Best / Worst Case、複雜度怎麼算](sorting-complexity-review.zh-TW.md)，每個演算法用同一個結構比較。
- （以下課堂內容待補）

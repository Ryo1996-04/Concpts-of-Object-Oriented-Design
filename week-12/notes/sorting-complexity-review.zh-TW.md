# Week 12：排序與搜尋複習：Trace、Base Case、Best / Worst Case、複雜度怎麼算

**繁體中文版** · English（尚未整理）

> 個人學習筆記，以自己的話整理。本文不含投影片圖片，頁碼只用來對照課程講義。比較次數、移動次數都用程式實際數過。

- 課程：CSYE6200（Fall 2026）
- 單元：`13_Sorting+and+Searching+Algorithms.pptx` p.10–42
- 日期：2026-12-08（從 p.10 開始複習時的問答整理）
- 和[課前預習版筆記](sorting-searching.zh-TW.md)的分工：預習版照投影片順序講完整內容（含 Comparable、bubble sort、講義語法更正）；本份**每個演算法都用同一個結構**整理，方便考前比較。

每個演算法都照這個順序：

1. **實際跑一次**：用投影片的數列一步一步 trace
2. **Base case**：遞迴什麼時候停
3. **Best case / Worst case**：什麼樣的輸入最快、最慢
4. **時間複雜度怎麼算**
5. **空間複雜度怎麼算**

## 目錄

0. [先搞清楚的觀念](#0-先搞清楚的觀念)
1. [Selection Sort](#1-selection-sort)
2. [Insertion Sort](#2-insertion-sort)
3. [Merge Sort](#3-merge-sort)
4. [Sequential Search](#4-sequential-search)
5. [Binary Search](#5-binary-search)
6. [總整理表](#6-總整理表)
7. [容易搞混的地方](#7-容易搞混的地方)

---

## 0. 先搞清楚的觀念

### 0.1 Base case 和 best case 不一樣

兩個詞英文很像，但屬於不同主題。考題常常同時問，要分開回答。

| | **Base case** | **Best case** |
|---|---|---|
| 屬於 | 遞迴（recursion） | 時間複雜度分析 |
| 問的是 | 遞迴**什麼時候停**？ | 什麼樣的輸入**跑最快**？跑多快？ |
| 回答格式 | 一個條件，例如 `first == last` → return | 一種輸入 + 一個 Big-O，例如「已排好 → O(n)」 |

- **迴圈版沒有 base case**。base case 只有遞迴版才有。
- 老師講 recursive selection sort 時說：base case 是 **`first == last`**，只剩 1 個元素，直接 return。

### 0.2 時間複雜度怎麼算

1. 找出**最常做的那個動作**。排序和搜尋通常是「**比較**」，也就是 `compareTo` 被呼叫幾次。
2. 把次數寫成 n 的式子，例如 n(n−1)/2。
3. 只留**成長最快的那一項**，**拿掉常數**：
   - n(n−1)/2 = n²/2 − n/2 → 留 n²/2 → 拿掉 1/2 → **O(n²)**

為什麼可以丟掉：n 很大時，n²/2 遠大於 n/2，而 1/2 不影響「n 變 10 倍，時間變幾倍」。

| 複雜度 | n 變成 10 倍時，時間大約變成 |
|---|---|
| O(log n) | 只多一點點 |
| O(n) | 10 倍 |
| O(n log n) | 比 10 倍多一點 |
| O(n²) | 100 倍 |

### 0.3 空間複雜度怎麼算

只算**額外**用的記憶體，不算輸入陣列本身：

- **固定幾個變數**（`temp`、`min`、`index`），n 再大也一樣 → **O(1)**
- **另外開一個跟資料一樣大的陣列**（merge sort 的 `tmp`）→ **O(n)**
- **遞迴的 call stack**：每一層呼叫都佔一個 stack frame，**遞迴最深疊幾層**就是幾倍
  - 每次少 1 個（`first + 1`）→ 疊 n 層 → O(n)
  - 每次砍一半 → 疊 log n 層 → O(log n)

### 0.4 `compareTo` 速查

`x.compareTo(y)` 回傳 int，只看正負號：

| 回傳 | 意思 |
|---|---|
| 負數 | x < y |
| 0 | x 和 y 一樣大 |
| 正數 | x > y |

記法：**`x.compareTo(y) ○ 0` 就是 `x ○ y`**，符號照搬。

- `min.compareTo(a[position-1]) < 0` → `min < a[position-1]`
- `a[scan].compareTo(min) < 0` → `a[scan] < min`

為什麼不直接寫 `<`：投影片的方法都是泛型，元素型別是 **T**（generic type parameter，呼叫時才決定是 `Integer`、`String`……，跟 `Vector` 無關）。`<` 只能用在 `int`、`double` 這種 primitive，物件要用 `compareTo`。`<T extends Comparable<? super T>>` 保證 T 一定有 `compareTo` 可以呼叫。

---

## 1. Selection Sort

**一句話**：每一輪從未排序區**挑出最小的**，換到未排序區的最前面。

### 1.1 實際跑一次：p.6 的 `15 2 10 8 5`

`|` 左邊是已經放好、不會再動的部分。

| Pass | 掃 a[index..4] 找最小 | 交換 | 結果 |
|---|---|---|---|
| 1 | 最小 2（index 1） | a[0] ↔ a[1] | 2 \| 15 10 8 5 |
| 2 | 最小 5（index 4） | a[1] ↔ a[4] | 2 5 \| 10 8 15 |
| 3 | 最小 8（index 3） | a[2] ↔ a[3] | 2 5 8 \| 10 15 |
| 4 | 最小 10（index 3） | 自己換自己 | 2 5 8 10 15 |

- 5 個元素只要 **4 輪**（n−1）：前 4 個放好，最後一個一定是最大的。
- **每一輪最多只交換 1 次**，交換次數少是 selection sort 的特徵。

### 1.2 Base case（遞迴版，p.11–12）

```java
if (first < last) {
    // 找 a[first..last] 的最小值，換到 a[first]
    selectionSort(a, first + 1, last);   // 剩下的交給下一層
}
// first == last：不進 if，直接結束
```

- **Base case：`first == last`**，只剩 1 個元素。1 個元素本身就是排好的，不用做任何事，直接 return。
- 程式沒有寫 `return;`，但不進 if 就等於結束。
- `first > last`（範圍是空的）也不會進 if。從 `selectionSort(a, 0, n-1)` 開始時會先遇到 `first == last`；只有一開始就傳空陣列（`last = -1`）時才會碰到 `first > last`。

### 1.3 Best case / Worst case

**沒有分別，都是 O(n²)。** 就算資料已經排好（`1 2 3 4 5`），比較次數也完全一樣。

原因：內層迴圈沒有「提早結束」的條件。每一輪都要**把未排序區整個掃完**，才能確定誰最小。

- 已排好時，每輪的最小值剛好就在 `a[index]`，swap 變成「自己換自己」，資料沒動。但 swap 還是會執行，比較次數也沒少。
- 遞迴版一樣是 O(n²)。**改成遞迴不會比較快。**

### 1.4 時間複雜度怎麼算

數內層 `compareTo` 跑幾次：

| 外層 index | 未排序區 | 比較次數 |
|---|---|---|
| 0 | n 個 | n−1 |
| 1 | n−1 個 | n−2 |
| … | … | … |
| n−2 | 2 個 | 1 |

$$(n-1) + (n-2) + \cdots + 1 = \frac{n(n-1)}{2} \Rightarrow O(n^2)$$

n = 5：4 + 3 + 2 + 1 = **10 次** = 5 × 4 / 2 ✓

| n | 比較次數 |
|---|---|
| 10 | 45 |
| 100 | 4,950 |
| 1,000 | 499,500 |

**遞迴版用遞迴式算**：設 T(n) 是排 n 個元素的比較次數

$$T(n) = T(n-1) + (n-1),\quad T(1) = 0$$

這一層找最小值比 n−1 次，再交給 n−1 個元素的下一層。展開後跟迴圈版一樣是 n(n−1)/2。

**交換次數**：swap 在內層迴圈外面，每輪最多 1 次，總共最多 n−1 次 → O(n)。但總時間由比較次數決定，所以整體還是 O(n²)。

### 1.5 空間複雜度怎麼算

| | 額外空間 | 原因 |
|---|---|---|
| 迴圈版 | **O(1)** | 只有 `temp`、`min`、`indexOfNextSmallest` 幾個變數 |
| 遞迴版 | **O(n)** | 每次 `first + 1`，一路疊到 `first == last`，大約 n 層 stack frame |

遞迴版在陣列很大時可能 `StackOverflowError`。投影片的遞迴版是 tail recursion，但 Java **不會**自動把 tail recursion 優化成迴圈，所以 stack 還是會疊 n 層。

---

## 2. Insertion Sort

**一句話**：每一輪從未排序區拿**第一個**，往左比，插進已排序區的正確位置。

### 2.1 實際跑一次：p.16 的 `5 15 2 10 8`

`|` 左邊是已排序區（不一定是最終位置，之後還可能被往右推）。

**開始**：`5 | 15 2 10 8`（已排序區只有第一個元素）

**Pass 1：插入 15**
- 15 vs 5：15 > 5 → 停，不用動
- `5 15 | 2 10 8`

**Pass 2：插入 2**
- 2 vs 15：2 < 15 → 15 往右挪
- 2 vs 5：2 < 5 → 5 往右挪
- 左邊沒東西了 → 2 放最前面
- `2 5 15 | 10 8`

**Pass 3：插入 10**
- 10 vs 15：10 < 15 → 15 往右挪
- 10 vs 5：10 > 5 → 停，10 放在 5 後面
- `2 5 10 15 | 8`

**Pass 4：插入 8**
- 8 vs 15 → 15 往右挪；8 vs 10 → 10 往右挪
- 8 vs 5：8 > 5 → 停
- `2 5 8 10 15` ✓

共比較 **8 次**、往右挪 **5 次**。

### 2.2 對照程式（p.20）

```java
for (int index = start+1; index < end; index++) {
    T min = a[index];          // 這輪要插入的值（取名叫 min 其實有點誤導）
    int position = index;
    while (position > start && min.compareTo(a[position-1]) < 0) {
        a[position] = a[position-1];   // 比它大的往右挪
        position--;
    }
    a[position] = min;         // 放進空出來的位置
}
```

**index 怎麼走**：從 `start+1` 走到 `end-1`（`end` 不包含）。`a[start]` 單獨一個本來就算排好，所以從第二個開始插入。

呼叫 `InsertionSort(a, 0, 5)` 排 `5 15 2 10 8`：

| index | 1 | 2 | 3 | 4 |
|---|---|---|---|---|
| `min = a[index]` | 15 | 2 | 10 | 8 |
| 對應 | Pass 1 | Pass 2 | Pass 3 | Pass 4 |

**`min.compareTo(a[position-1]) < 0`** 就是 `min < a[position-1]`：要插入的值比左邊那個小嗎？
- 是 → 左邊那個往右挪一格，繼續往左比
- 不是 → 找到位置，停

例如 Pass 3：`10.compareTo(15)` 是負數 → 挪；`10.compareTo(5)` 是正數 → 停。

其他細節：
- `while` 的兩個條件不能對調：`position > start` 要放前面，靠 `&&` 的 short-circuit 避免讀到 `a[-1]`。
- 是「**挪**」不是「**交換**」：先把值拿在手上，大的往右推，最後放一次。
- 這版的 `end` 是 **exclusive**，跟 p.18 虛擬碼的 `last`（包含）不同。

### 2.3 Base case

**投影片 p.18、p.20 是迴圈版，沒有 base case。**

如果考遞迴版（課本 Carrano 的寫法）：

```text
insertionSort(a, first, last):
  if (first < last) {
      insertionSort(a, first, last - 1)            // 先把前 n-1 個排好
      insertInOrder(a[last], a, first, last - 1)   // 再把最後一個插進去
  }
```

**Base case：`first == last`**，只剩 1 個元素，直接 return。

跟 recursive selection sort 的差別是**遞迴方向**：

| | 遞迴呼叫 | 範圍怎麼縮小 |
|---|---|---|
| Selection sort | `selectionSort(a, first+1, last)` | 先放好**最前面**，往後縮 |
| Insertion sort | `insertionSort(a, first, last-1)` | 先排好**前 n−1 個**，最後一個再插進去 |

### 2.4 Best case / Worst case

| | 輸入 | 比較 | 往右挪 | 複雜度 |
|---|---|---|---|---|
| **Best** | 已排好，例如 `1 2 3 4 5` | 4（每輪 1 次） | 0 | **O(n)** |
| **Worst** | 反序，例如 `5 4 3 2 1` | 10 | 10 | **O(n²)** |
| p.16 例子 | `5 15 2 10 8` | 8 | 5 | 介於中間 |

- **Best**：每個新元素都比左邊大，`while` 第一次比較就是 false，立刻跳出。
- **Worst**：每個新元素都比左邊全部小，要一路挪到最前面。

這是 insertion sort 跟 selection sort 最大的差別：insertion sort 遇到「左邊比我小」就停，selection sort 一定要掃完。所以資料**接近排好**時，insertion sort 很快。

### 2.5 時間複雜度怎麼算

- **Best**：n−1 輪 × 每輪 1 次比較 = **n−1** → O(n)
- **Worst**：第 k 輪要比 k 次 → 1 + 2 + … + (n−1) = **n(n−1)/2** → O(n²)
- **Average**：平均每個元素挪到一半左右 → 大約 n²/4 → 還是 O(n²)

### 2.6 空間複雜度怎麼算

迴圈版只用 `min`、`position`、`index` 幾個變數 → **O(1)**。

遞迴版每次 `last − 1`，疊 n 層 → O(n) 的 stack。

---

## 3. Merge Sort

**一句話**：切成兩半 → 兩半各自排好（遞迴） → 合併。這是 **divide and conquer**。

### 3.1 實際跑一次：p.27 的 `7 5 9 3 6 0 2 4`

**① 切分**（只算中間 index，**不搬動任何元素**）

```text
[7 5 9 3 6 0 2 4]
[7 5 9 3]            [6 0 2 4]
[7 5]  [9 3]         [6 0]  [2 4]
[7][5] [9][3]        [6][0] [2][4]    ← 每塊剩 1 個，停止切分
```

**② 合併**（兩邊各從開頭取，比較後小的先放）

```text
[5 7]  [3 9]         [0 6]  [2 4]
[3 5 7 9]            [0 2 4 6]
[0 2 3 4 5 6 7 9]
```

**最後一次合併的細節（p.24）**：兩個指標各指向兩邊的開頭

```text
[3 5 7 9] vs [0 2 4 6]
3>0 放0 → 3>2 放2 → 3<4 放3 → 5>4 放4 → 5<6 放5 → 7>6 放6
右邊用完 → 剩下的 7 9 直接接上
→ [0 2 3 4 5 6 7 9]
```

**③** 合併結果先放在 `tmp`，再複製回原陣列 `a`。

重點：
- 執行順序是**深度優先**。左半邊整個切完、合併好，才開始處理右半邊（p.27 圖上的編號 1→21）。
- **p.28 的考點**：元素是在 **merge 步驟**移動的，遞迴呼叫（切分）只是算 index，數字一個都沒動。

**p.28 練習：`9 6 2 4 8 7 5 3`**

```text
切分：   [9 6 2 4]          [8 7 5 3]
        [9 6]   [2 4]      [8 7]   [5 3]
        [9][6]  [2][4]     [8][7]  [5][3]
合併：   [6 9]   [2 4]      [7 8]   [3 5]
        [2 4 6 9]          [3 5 7 8]
        [2 3 4 5 6 7 8 9]
```

### 3.2 Base case

```java
if (left < right) {
    int center = (left + right) / 2;
    mergeSort(a, tmp, left, center);
    mergeSort(a, tmp, center + 1, right);
    merge(a, tmp, left, center + 1, right);
}
```

**Base case：`left == right`**，只剩 1 個元素，本來就排好了，直接 return。上面切到 `[7][5]` 那一層就是 base case。

### 3.3 Best case / Worst case

**最好、平均、最壞都是 O(n log n)。**

不管資料長怎樣：
- 都要切成**一樣的層數**（log n 層）
- 每一層都要把 n 個元素搬進 `tmp` 再搬回來

所以沒有捷徑。不過**比較次數**還是有一點差別（n = 8 實際數過）：

| 輸入 | 比較次數 | 原因 |
|---|---|---|
| 已排好 `1..8` | **12**（最少） | 每次合併左邊一下就用完，右邊直接接上 |
| 反序 `8..1` | 12 | 反過來是右邊先用完，一樣省 |
| p.27 `7 5 9 3 6 0 2 4` | 16 | |
| 兩邊交錯（最多） | **17** | 例如 `[1 3] + [2 4]`，每個元素都要比過 |

只差在常數，Big-O 都是 O(n log n)。

注意：**反序對 merge sort 不是 worst case**，這跟 insertion sort 不一樣。

### 3.4 時間複雜度怎麼算

**層數 × 每層的工作量**：

- **切幾層**：每次切一半，8 → 4 → 2 → 1，共 **log₂ n 層**（n = 8 時是 3 層）
- **每層做多少事**：同一層所有 merge 加起來，剛好處理 **n 個元素**
- **總共**：n × log n → **O(n log n)**

用 n = 8 驗證：

| 層 | merge 次數 | 每次合併的大小 | 這層處理的元素 |
|---|---|---|---|
| 1 | 4 | 1 + 1 | 8 |
| 2 | 2 | 2 + 2 | 8 |
| 3 | 1 | 4 + 4 | 8 |
| | | 合計 | 8 × 3 = 24 |

遞迴式寫法：

$$T(n) = 2T(n/2) + n$$

兩個半邊各 T(n/2)，加上合併的 n → 解出來是 n log n。

規模比較：n = 1,000,000 時，n² = 10¹²，n log n ≈ 2 × 10⁷，差約 5 萬倍。

### 3.5 空間複雜度怎麼算

| 來源 | 大小 |
|---|---|
| `tmp` 陣列 | **O(n)**：跟原陣列一樣大 |
| 遞迴 call stack | O(log n)：最深疊 log n 層 |
| 合計 | **O(n)**（n 比 log n 大，取大的） |

- `tmp` 在外層 `mergeSort(T[] a)` 只開**一次**，所有遞迴共用，不是每層都 new。
- Java 不能 `new T[n]`（type erasure），所以寫成 `(T[]) new Comparable<?>[a.length]` 再強制轉型。
- Merge sort **不是 in-place**；selection、insertion 是 in-place。

### 3.6 完整程式（中文註解，對照投影片步驟）

程式檔：[`../src/MergeSortAnnotated.java`](../src/MergeSortAnnotated.java)。照 p.29–30 的 Java 寫，補上投影片漏掉的 `<T extends Comparable<? super T>>`（照抄會編譯失敗），每一步都用中文註解對應投影片。用 JDK 編譯並執行過，`-Xlint:all` 沒有 warning。

註解用 p.23「The major steps in a merge sort」的四個步驟編號：

| 步驟 | 意思 | 程式在哪裡 |
|---|---|---|
| ① Divide | 切成兩半 | `center = (left + right) / 2`，只算 index，元素不動 |
| ② Sort | 兩半各自排好 | 兩行遞迴呼叫 `mergeSort(...)` |
| ③ Merge | 合併到 `tmp` | `merge` 裡的三個 `while` |
| ④ Copy back | 複製回原陣列 | `merge` 最後的 `for` |

p.26 虛擬碼和 p.30 Java 的變數名稱不一樣：

| p.26 虛擬碼 | p.30 Java | 意思 |
|---|---|---|
| `beginHalf1` | `left` | 左半目前的位置 |
| `endHalf1` | `leftEnd` | 左半的最後一格 |
| `beginHalf2` | `right` | 右半目前的位置（**是右半的開頭，不是整段的右端**） |
| `endHalf2` | `rightEnd` | 右半的最後一格 |
| `index`（從 0 開始） | `k`（從 `left` 開始） | `tmp` 下一個要放的位置 |

標了【trace】的行只是用來印出 p.27 圖上的步驟編號 1–21，跟排序邏輯無關。把它們、`step` 變數和 `depth` 參數拿掉，剩下的就是 p.29–30 的程式。

```java
import java.util.Arrays;

/**
 * Merge sort 完整程式（依投影片 p.29–30 的 Java 版，補上編譯需要的泛型宣告）。
 *
 * 投影片的步驟順序（p.23「The major steps in a merge sort」）：
 *   ① Divide   ：把陣列切成兩半
 *   ② Sort     ：兩半各自排好（遞迴呼叫自己）
 *   ③ Merge    ：把兩個排好的半邊合併到另一個陣列 tmp
 *   ④ Copy back：把 tmp 複製回原陣列 a
 *
 * 程式和投影片的對應：
 *   mergeSort(T[] a)                    → p.29 上半：對外的入口，開 tmp
 *   mergeSort(a, tmp, left, right)      → p.25 演算法 / p.29 下半：①②，然後呼叫 merge
 *   merge(a, tmp, left, right, rightEnd)→ p.26 演算法 / p.30：③④
 *
 * 標示【trace】的行只是用來印出 p.27 圖上的步驟編號 1–21，跟排序邏輯無關，刪掉也能正常排序。
 */
public class MergeSortAnnotated {

    // 【trace】p.27 圖上的步驟編號：每一次「遞迴呼叫」和每一次「merge」都算一步
    private static int step = 0;

    // ======================================================================
    // p.29 上半：對外的入口
    // 使用者只要呼叫 mergeSort(array)，不用自己準備 tmp 和 index
    // ======================================================================
    public static <T extends Comparable<? super T>> void mergeSort(T[] a) {
        // 開一個跟 a 一樣大的暫存陣列 tmp（p.23 步驟 ③ 的「another array」）
        // Java 不能寫 new T[a.length]：泛型在執行時會被擦掉（type erasure），不知道 T 是什麼
        // 所以先開 Comparable[]，再強制轉型成 T[]，編譯器會給 unchecked warning
        @SuppressWarnings("unchecked")
        T[] tmp = (T[]) new Comparable<?>[a.length];

        // tmp 只在這裡開「一次」，之後所有遞迴呼叫共用，不會每一層都 new
        // 一開始要排的範圍是整個陣列：index 0 到 a.length - 1（兩端都包含）
        mergeSort(a, tmp, 0, a.length - 1, 0);
    }

    // ======================================================================
    // p.29 下半 / p.25：遞迴本體，負責 ① Divide 和 ② Sort
    // 排序 a[left..right]（兩端都包含）
    // ※ 投影片的 private 方法少寫了 <T extends Comparable<? super T>>，照抄會編譯失敗
    // ※ 最後一個參數 depth 是【trace】用來縮排的，投影片沒有
    // ======================================================================
    private static <T extends Comparable<? super T>> void mergeSort(T[] a, T[] tmp,
                                                                      int left, int right, int depth) {
        // 【trace】根呼叫（depth 0）不編號；之後每次遞迴呼叫算一步
        if (depth > 0) {
            step++;
            System.out.printf("%2d %s切分 → 處理 %s%n", step, "  ".repeat(depth - 1),
                    Arrays.toString(Arrays.copyOfRange(a, left, right + 1)));
        }

        // Base case：left == right 表示只剩 1 個元素（left > right 表示沒有元素）
        // 1 個元素本身就是排好的，不進 if，直接結束（return）
        if (left < right) {

            // ① Divide：算出中間位置，把 a[left..right] 分成兩半
            //   左半 a[left..center]，右半 a[center+1..right]
            //   注意：這一步只是「算 index」，陣列裡的元素一個都沒動（p.28 的重點）
            int center = (left + right) / 2;

            // ② Sort：兩半各自用同一個方法排好（遞迴）
            //   一定要等左半「整個」排完，才會開始處理右半（深度優先，對應 p.27 的編號順序）
            mergeSort(a, tmp, left, center, depth + 1);        // 排左半
            mergeSort(a, tmp, center + 1, right, depth + 1);   // 排右半

            // ③④ Merge + Copy back：兩半都排好了，合併起來
            //   傳的是「右半的開頭 center + 1」，不是 center（p.30 的參數設計）
            merge(a, tmp, left, center + 1, right, depth);
        }
    }

    // ======================================================================
    // p.30 / p.26：合併，負責 ③ Merge 和 ④ Copy back
    // 前提：a[left..right-1] 和 a[right..rightEnd] 這兩段各自已經排好
    // 結果：a[left..rightEnd] 整段排好
    //
    // 參數名稱跟 p.26 虛擬碼的對照（p.30 的名字容易搞混，right 是「右半的開頭」）：
    //   p.30 程式    p.26 虛擬碼     意思
    //   left        beginHalf1     左半目前的位置（指標）
    //   leftEnd     endHalf1       左半的最後一格
    //   right       beginHalf2     右半目前的位置（指標）
    //   rightEnd    endHalf2       右半的最後一格
    //   k           index          tmp 下一個要放的位置
    // ======================================================================
    private static <T extends Comparable<? super T>> void merge(T[] a, T[] tmp,
                                                                  int left, int right, int rightEnd, int depth) {
        // 【trace】先記下合併前的兩半，等一下印出來
        int start = left;
        String leftPart = Arrays.toString(Arrays.copyOfRange(a, left, right));
        String rightPart = Arrays.toString(Arrays.copyOfRange(a, right, rightEnd + 1));

        // 準備：算出左半的結尾、tmp 從哪裡開始放、這段總共幾個元素
        int leftEnd = right - 1;              // 左半的最後一格 = 右半開頭的前一格
        int k = left;                         // tmp 的寫入位置，從這段的開頭 left 開始
                                              // （p.26 虛擬碼從 index = 0 開始，p.30 直接用同樣的位置）
        int num = rightEnd - left + 1;        // 這段總共幾個元素，最後複製回去要用
                                              // 要先算好：下面的迴圈會把 left、right 一直往右推

        // ③-1 兩邊都還有元素時：比較兩邊目前的元素，較小的先放進 tmp（p.24 圖的每一行）
        while (left <= leftEnd && right <= rightEnd) {
            if (a[left].compareTo(a[right]) <= 0)   // 左邊 <= 右邊 → 拿左邊
                tmp[k++] = a[left++];               //   放進 tmp[k]，然後 k 和 left 各往右一格
            else                                    // 右邊比較小 → 拿右邊
                tmp[k++] = a[right++];              //   放進 tmp[k]，然後 k 和 right 各往右一格
            // 用 <= 而不是 <：一樣大時先拿左邊，相同的值保持原本順序（stable）
        }
        // 跳出迴圈時，一定有一邊已經全部放進 tmp 了（p.26 的 Assertion）

        // ③-2 把還沒用完那一邊「剩下的」直接接到 tmp 後面
        //      剩下的本來就排好了，而且都比 tmp 裡的大，不用再比較
        //      兩個 while 只會有一個真的執行到
        while (left <= leftEnd)               // 左半還有剩（p.24 最後的 7 9 就是這種）
            tmp[k++] = a[left++];
        while (right <= rightEnd)             // 右半還有剩
            tmp[k++] = a[right++];

        // ④ Copy back：把 tmp 裡排好的這段複製回原陣列 a
        //    left 和 right 已經被上面的迴圈改掉了，只有 rightEnd 還是原本的值
        //    所以從 rightEnd 往回複製 num 個：rightEnd, rightEnd-1, ..., 原本的 left
        for (int i = 0; i < num; i++, rightEnd--)
            a[rightEnd] = tmp[rightEnd];

        // 【trace】印出這次 merge 的結果
        step++;
        System.out.printf("%2d %s合併 %s + %s → %s%n", step, "  ".repeat(Math.max(depth - 1, 0)),
                leftPart, rightPart, Arrays.toString(Arrays.copyOfRange(a, start, start + num)));
    }

    // ======================================================================
    // 測試：p.27 的例子和 p.28 的練習
    // 陣列要用 Integer[] 不能用 int[]：T 一定要是物件（int 會自動 autoboxing 成 Integer）
    // ======================================================================
    public static void main(String[] args) {
        Integer[] p27 = {7, 5, 9, 3, 6, 0, 2, 4};
        System.out.println("== p.27：" + Arrays.toString(p27) + " ==");
        step = 0;
        mergeSort(p27);
        System.out.println("結果：" + Arrays.toString(p27));

        Integer[] p28 = {9, 6, 2, 4, 8, 7, 5, 3};
        System.out.println();
        System.out.println("== p.28 練習：" + Arrays.toString(p28) + " ==");
        step = 0;
        mergeSort(p28);
        System.out.println("結果：" + Arrays.toString(p28));
    }
}
```

執行結果：

```text
== p.27：[7, 5, 9, 3, 6, 0, 2, 4] ==
 1 切分 → 處理 [7, 5, 9, 3]
 2   切分 → 處理 [7, 5]
 3     切分 → 處理 [7]
 4     切分 → 處理 [5]
 5   合併 [7] + [5] → [5, 7]
 6   切分 → 處理 [9, 3]
 7     切分 → 處理 [9]
 8     切分 → 處理 [3]
 9   合併 [9] + [3] → [3, 9]
10 合併 [5, 7] + [3, 9] → [3, 5, 7, 9]
11 切分 → 處理 [6, 0, 2, 4]
12   切分 → 處理 [6, 0]
13     切分 → 處理 [6]
14     切分 → 處理 [0]
15   合併 [6] + [0] → [0, 6]
16   切分 → 處理 [2, 4]
17     切分 → 處理 [2]
18     切分 → 處理 [4]
19   合併 [2] + [4] → [2, 4]
20 合併 [0, 6] + [2, 4] → [0, 2, 4, 6]
21 合併 [3, 5, 7, 9] + [0, 2, 4, 6] → [0, 2, 3, 4, 5, 6, 7, 9]
結果：[0, 2, 3, 4, 5, 6, 7, 9]

== p.28 練習：[9, 6, 2, 4, 8, 7, 5, 3] ==
 1 切分 → 處理 [9, 6, 2, 4]
 2   切分 → 處理 [9, 6]
 3     切分 → 處理 [9]
 4     切分 → 處理 [6]
 5   合併 [9] + [6] → [6, 9]
 6   切分 → 處理 [2, 4]
 7     切分 → 處理 [2]
 8     切分 → 處理 [4]
 9   合併 [2] + [4] → [2, 4]
10 合併 [6, 9] + [2, 4] → [2, 4, 6, 9]
11 切分 → 處理 [8, 7, 5, 3]
12   切分 → 處理 [8, 7]
13     切分 → 處理 [8]
14     切分 → 處理 [7]
15   合併 [8] + [7] → [7, 8]
16   切分 → 處理 [5, 3]
17     切分 → 處理 [5]
18     切分 → 處理 [3]
19   合併 [5] + [3] → [3, 5]
20 合併 [7, 8] + [3, 5] → [3, 5, 7, 8]
21 合併 [2, 4, 6, 9] + [3, 5, 7, 8] → [2, 3, 4, 5, 6, 7, 8, 9]
結果：[2, 3, 4, 5, 6, 7, 8, 9]
```

怎麼對照 p.27 的圖：

- **「切分」**＝圖上半部「Effect of recursive calls to mergeSort」（1–4、6–8、11–14、16–18）。這幾行陣列內容完全沒變，元素只在「合併」時移動（p.28 的重點）。
- **「合併」**＝圖下半部「Merge steps」（5、9、10、15、19、20、21）。每次合併的最後都會做 ④ Copy back，也就是圖最下面的「Copy to original array」。
- 3、4、7、8… 這些只剩 1 個元素的呼叫就是 **base case**：進去後 `left == right`，什麼都不做就回來。
- 第 10 步做完（左半整個排好）才開始第 11 步（右半），這就是**深度優先**。

---

## 4. Sequential Search

**一句話**：從頭開始一個一個比，找到就停。**不需要先排序。**

### 4.1 實際跑一次：p.34–35，陣列 `9 5 8 4 7`

| 找 8 | 找 6 |
|---|---|
| 看 9：不是 | 看 9：不是 |
| 看 5：不是 | 看 5：不是 |
| 看 8：**找到** ✓ | 看 8：不是 |
| | 看 4：不是 |
| | 看 7：不是 |
| | 沒有了：**找不到** ✗ |

**找不到時一定要全部看完。**

### 4.2 Base case（遞迴版，p.36）

```text
first > last              → return false   ← base case 1：沒有元素可以找了
desiredItem == a[first]   → return true    ← base case 2：找到了
否則                       → 搜尋 a[first+1..last]
```

這裡有**兩個** base case，一個是找不到，一個是找到。

### 4.3 Best case / Worst case

| | 情況 | 比較次數 | 複雜度 |
|---|---|---|---|
| **Best** | 第一個就是 | 1 | **O(1)** |
| **Worst** | 在最後一個，或根本不在裡面 | n | **O(n)** |

### 4.4 時間複雜度怎麼算

最壞要比 n 次 → O(n)。平均大約比 n/2 次，拿掉 1/2 → 還是 O(n)。

### 4.5 空間複雜度怎麼算

- 迴圈版：只有 `found`、`index` → **O(1)**
- 遞迴版：每次 `first + 1`，最深疊 n 層 → **O(n)**

---

## 5. Binary Search

**一句話**：看中間那個，太大就丟掉右半、太小就丟掉左半。**前提是陣列已排序。**

### 5.1 實際跑一次：p.39–40

陣列 `2 4 5 7 8 10 12 15 18 21 24 26`（index 0–11）

**找 8**

| 範圍 | mid | a[mid] | 判斷 |
|---|---|---|---|
| 0–11 | 5 | 10 | 8 < 10 → 左半 |
| 0–4 | 2 | 5 | 8 > 5 → 右半 |
| 3–4 | 3 | 7 | 8 > 7 → 右半 |
| 4–4 | 4 | 8 | **找到** ✓ |

**找 16**

| 範圍 | mid | a[mid] | 判斷 |
|---|---|---|---|
| 0–11 | 5 | 10 | 16 > 10 → 右半 |
| 6–11 | 8 | 18 | 16 < 18 → 左半 |
| 6–7 | 6 | 12 | 16 > 12 → 右半 |
| 7–7 | 7 | 15 | 16 > 15 → 右半 |
| 8–7 | — | — | `first > last`，**找不到** ✗ |

### 5.2 Base case（p.38、p.41）

```text
first > last              → return false   ← base case 1：範圍空了
desiredItem == a[mid]     → return true    ← base case 2：找到了
desiredItem <  a[mid]     → 搜尋 first..mid-1
desiredItem >  a[mid]     → 搜尋 mid+1..last
```

跟 sequential search 一樣有兩個 base case。

### 5.3 Best case / Worst case

| | 情況 | 比較次數 | 複雜度 |
|---|---|---|---|
| **Best** | 第一次看的中間就是 | 1 | **O(1)** |
| **Worst** | 找不到，或最後一次才找到 | 約 log₂ n + 1 | **O(log n)** |

上面 12 個元素的例子，找 8 和找 16 都看了 4 次，這就是 12 個元素的最多次數。

### 5.4 時間複雜度怎麼算

每看一次，範圍砍一半：n → n/2 → n/4 → … → 1。要砍幾次才剩 1 個？就是 **log₂ n** 次 → O(log n)。

| n | sequential 最多 | binary 最多 |
|---|---|---|
| 12 | 12 | 4 |
| 1,000 | 1,000 | 10 |
| 1,000,000 | 1,000,000 | 20 |

代價是**一定要先排好**。只找一次的話，先花 O(n log n) 排序反而比直接 sequential search 慢；要找很多次才划算。

### 5.5 空間複雜度怎麼算

- 迴圈版：只有 `first`、`last`、`mid` → **O(1)**
- 遞迴版（投影片）：每次砍一半，最深疊 log n 層 → **O(log n)**

### 5.6 `mid` 的寫法

- p.38：`mid = (first + last) / 2`
- p.41：`mid = first + (last - first) / 2`

兩個算出來一樣，但 `first + last` 在陣列很大時可能超過 `int` 上限（約 21 億）變成負數。p.41 的寫法不會 overflow，這是面試常問的點。

---

## 6. 總整理表

### 排序

| | Selection | Insertion | Merge |
|---|---|---|---|
| 一句話 | 挑最小的換到前面 | 拿下一個往左插 | 切半、排好、合併 |
| Base case（遞迴版） | `first == last` | `first == last` | `left == right` |
| Best case 輸入 | 沒有分別 | 已排好 | 沒有分別 |
| **Best** | O(n²) | **O(n)** | O(n log n) |
| Average | O(n²) | O(n²) | O(n log n) |
| **Worst** | O(n²) | O(n²)（反序） | **O(n log n)** |
| 比較次數公式 | 固定 n(n−1)/2 | n−1 ～ n(n−1)/2 | 約 n log n |
| 額外空間（迴圈版） | O(1) | O(1) | — |
| 額外空間（遞迴版） | O(n) stack | O(n) stack | O(n) `tmp` + O(log n) stack |
| In-place | 是 | 是 | **否** |
| Stable | 否 | 是 | 是 |

### 搜尋

| | Sequential | Binary |
|---|---|---|
| 前提 | 無 | **必須已排序** |
| Base case | 範圍空了 → false；`a[first]` 是目標 → true | 範圍空了 → false；`a[mid]` 是目標 → true |
| **Best** | O(1)（第一個就是） | O(1)（第一次的中間就是） |
| **Worst** | O(n)（最後一個或不在） | O(log n) |
| 額外空間（迴圈 / 遞迴） | O(1) / O(n) | O(1) / O(log n) |

---

## 7. 容易搞混的地方

1. **Base case ≠ best case**：base case 是遞迴的停止條件，best case 是最快的輸入。
2. **改成遞迴不會變快**：recursive selection sort 還是 O(n²)，而且空間從 O(1) 變成 O(n)。
3. **Selection sort 沒有 best case 優勢**：已排好也要掃完。有優勢的是 insertion sort。
4. **Merge sort 的反序不是 worst case**：比較次數最多的是兩邊交錯。
5. **Merge sort 在 merge 時才移動元素**，切分只是算 index。
6. **投影片 p.20 的 `end` 不包含**（`index < end`），呼叫時傳 `a.length`。
7. **`compareTo` 只看正負號**：`x.compareTo(y) < 0` 就是 `x < y`。
8. **T 是 generic type parameter**，不是 `Vector`。
9. **Binary search 一定要先排序**；寫 `mid` 用 `first + (last - first) / 2` 避免 overflow。
10. 投影片程式的語法錯誤（`frist`、`scan < a.length`、private 方法缺 `<T ...>` 宣告等）整理在[預習版筆記第 9 節](sorting-searching.zh-TW.md#9-講義語法與用字更正)。

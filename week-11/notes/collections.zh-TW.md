# CSYE6200 筆記：Collection Framework（List、Set、Stack、Queue、Deque、Priority Queue）

**繁體中文版** · English（尚未整理）

> 個人學習筆記，課堂內容以自己的話重新整理。本文不含投影片原文或圖片，標註的頁碼只用來對照課程講義；所有範例程式都是自己寫的，輸出都是實際用 `javac` / `java`（JDK 25）跑出來的。

- 課程：CSYE6200（Fall 2026）
- 單元：Collections, Lists & Queues（`11_Collection Framework Classes.pdf`，共 37 頁；p.1–36 都有整理）
- 日期：2026-11-24（課前預習版，上課後再補課堂討論）
- 老師說明的今天範圍（2026-11-24）：
  - **今天討論 Set、List、Queue**。
  - **今天不討論 Map（hashing）**，也不談 hash 的數學。HashSet 只要知道「用 hash table 存、找得快、不保證順序」就好（見第 0 節最後和第 8 節）。筆記裡和 Map 有關的內容都標了「今天不討論」，留著當參考。
  - 重點句：**Lists allow duplicate elements, while sets don't.**（List 可以有重複元素，Set 不行；見第 3 節）
  - **Queue is a waiting line.**（Queue 就是排隊的隊伍；見第 9 節）
  - **Stack is last in, first out.**（Stack 是後進先出，LIFO；見第 7 節）
  - 老師上課問到 **iterator**（見第 3 節的「Iterator」）
  - **static** 和 class、parameter 的關係：`Collections` 的方法是 static，用 class 名稱呼叫，collection 從 parameter 傳進去（見第 4 節）
  - **Priority queue 用星巴克當例子**（見第 11 節）
  - 白板：陣列滿了怎麼變大，`Arrays.copyOf(A, A.length * 2)`（見第 5 節）
  - 重點句：**Array is fixed, linked list is dynamic.**（array 大小固定，linked list 大小可以動態增減；見第 6 節「Linked list vs Array 總比較」）
  - 白板：Vector 為什麼要 synchronized，read 和 withdraw 100 同時發生（見第 5 節）
  - 課堂範例 `CollectionsExample.java`：`Arrays.asList` 和 `Collections.sort`；老師提到 `Random` 和 `shuffle` 有關（見第 17 節，後續程式待補）
  - **Generic：可以放任何一種資料**。更精確地說，宣告時可以選任何 reference type，但選定之後，這個 collection 就只能放那一種（見第 3 節的「Generic = 任何一種資料？」）
- 可執行的範例程式：[`../src/`](../src)（CollectionExamples、IteratorDemo、ListDemo、GrowArray、SetTest、StackDemo、QueueDemo、DequeDemo、PriorityQueueDemo）
- 先備：Week 8 [ArrayList 與 Interface](../../week-08/notes/arraylist-abstract-interfaces.zh-TW.md)；Week 10 [Generics](../../week-10/notes/generics.zh-TW.md)（`<E>`、`Comparable<T>`）

## 目錄

0. [從 p.3 的三個例子開始：手上的牌、電腦裡的歌、球隊隊員](#0-從-p3-的三個例子開始手上的牌電腦裡的歌球隊隊員)
1. [Collection Framework 是什麼（p.3–4）](#1-collection-framework-是什麼p34)
2. [兩個 root interface：Collection 和 Map（p.5）](#2-兩個-root-interfacecollection-和-mapp5)
3. [Collection interface 與常用方法（p.6–7）](#3-collection-interface-與常用方法p67)
4. [Collections class：工具箱（p.8）](#4-collections-class工具箱p8)
5. [List：ArrayList、LinkedList、Vector（p.9–11）](#5-listarraylistlinkedlistvectorp911)
6. [Linked list 的觀念（p.12–16）](#6-linked-list-的觀念p1216)
7. [Stack：後進先出（p.17–19）](#7-stack後進先出p1719)
8. [Set：不能重複（p.20–21）](#8-set不能重複p2021)
9. [Queue：排隊，先進先出（p.22–28）](#9-queue排隊先進先出p2228)
10. [Deque：兩頭都能進出（p.29–33）](#10-deque兩頭都能進出p2933)
11. [Priority Queue：看優先順序（p.34–36）](#11-priority-queue看優先順序p3436)
12. [總整理：什麼情況用哪一個](#12-總整理什麼情況用哪一個)
13. [講義語法更正](#13-講義語法更正)
14. [常見錯誤](#14-常見錯誤)
15. [檢查清單](#15-檢查清單)
16. [本週複習：多型 vs 泛型](#16-本週複習多型-vs-泛型)
17. [課堂範例：CollectionsExample.java](#17-課堂範例collectionsexamplejava)
18. [課堂即時紀錄（2026-11-24）](#18-課堂即時紀錄2026-11-24)

---

## 0. 從 p.3 的三個例子開始：手上的牌、電腦裡的歌、球隊隊員

p.3 定義 collection 是「一個裝著其他物件 reference 的資料結構」，接著舉了三個生活例子：

1. 打牌時**手上拿的牌**（the cards you hold in a card game）
2. 存在電腦裡的**愛歌**（your favorite songs stored in your computer）
3. 一支**球隊的隊員**（the members of a sports team）

這三個例子都是「一群東西放在一起」，但每一群的**規則不一樣**。整份講義其實就是在回答：哪一種規則，對應哪一個 interface / class。

| 生活例子 | 這群東西的規則 | 對應的 collection | 講義位置 |
|---|---|---|---|
| 手上的牌 | 有順序（你會自己排），同點數可以出現兩次，會洗牌、排序 | **List**（`ArrayList`）＋ `Collections.shuffle` / `sort` | 第 4、5 節 |
| 牌堆（只能從最上面抽、最上面放） | 最後放上去的最先拿走 | **Stack** | 第 7 節 |
| 播放清單 | 有順序，同一首歌可以排兩次 | **List** | 第 5 節 |
| 歌曲庫 | 每首歌只存一份 | **Set** | 第 8 節 |
| 「接下來播放」佇列 | 先排進去的先播 | **Queue** | 第 9 節 |
| 球隊名單 | 同一個人不會在名單上出現兩次 | **Set** | 第 8 節 |
| 背號 → 球員 | 用一個 key 找到一個 value | **Map**（今天不討論） | 第 2 節 |

同樣是「歌」和「球隊」，有沒有重複就決定了用哪一個：播放清單可以重複 → List；歌曲庫、球隊名單不能重複 → Set。這就是老師的重點句 *Lists allow duplicate elements, while sets don't.*

另外兩個延伸：

- Deque 的英文唸法就是 **"deck"**（一副牌），p.29 特別提到。
- Priority Queue 用的是醫院急診：不是先到先看，而是**最嚴重的先看**（p.34）。

範例：[`CollectionExamples.java`](../src/CollectionExamples.java) 把三個例子都寫成程式。

```text
== Cards in your hand (List) ==
hand:            [7, K, 2, A, 7]
first card:      7
sorted:          [2, 7, 7, A, K]
reversed:        [K, A, 7, 7, 2]
shuffled:        [7, 7, K, 2, A]
how many 7s:     2
min / max:       2 / K

== Favorite songs (List vs Set) ==
playlist size 4: [Clair de Lune, Yesterday, Clair de Lune, Imagine]
library  size 3: [Clair de Lune, Imagine, Yesterday]
library.add("Imagine") again -> false

== Sports team (Set and Map) ==
add Ann  -> true
add Ben  -> true
add Ann  -> false  (already on the team)
roster size: 2
contains Ben? true
jerseys: {7=Ben, 23=Ann}
who wears 23? Ann
no shared players? true
```

讀輸出要注意的地方：

- 牌是用 `String` 存的，所以 `sort` 是照字母順序（`"2" < "7" < "A" < "K"`），**不是**撲克牌的大小。如果有 `"10"`，它會排在 `"2"` 前面。想照牌面大小排，要自己做一個 `Card implements Comparable<Card>`（Week 10 學過）。
- `shuffle` 給了固定的 `Random(6200)`，所以每次跑結果一樣；不給 seed 每次都不同。
- Set 的 `add` 會回傳 `boolean`：放進去了是 `true`，已經有了是 `false`。這就是「Set 不能重複」在程式裡的樣子。

### p.3 的其他重點，和「今天不談 hash 數學」的關係

三個例子的下一行是：

> Usually, collection contain <ins>**references**</ins> to objects that are all of the same type.

這一行有兩個重點：

- **<ins>references</ins>**（老師畫線的字）：collection 裡放的是物件的 **reference**（物件在 heap 上的位置），不是物件本身，也不能直接放 primitive。所以：
  - `list.add(10)` 時，`int` 會先 autoboxing 成 `Integer` 物件，list 存的是那個 `Integer` 的 reference（p.9 也提到）。
  - 同一個物件可以同時放在兩個 collection 裡；透過其中一個改了物件的內容，從另一個看也會變，因為兩邊指向同一個物件。
  - 這和 p.3 開頭的定義一致：collection 是「可以裝其他物件 references 的資料結構」。
- **same type**：collection 通常裝的都是**同一種型別**的物件 → 所以 core collection interfaces 都是 generic（p.6），寫成 `List<String>`、`Set<Integer>`。

p.3 最後一句：用 collection 的時候，programmer 直接用現成的資料結構，**不用管它內部怎麼實作**。

這句就是老師說「不談 hash 數學」的原因：`HashSet` 內部怎麼算位置，是 framework 已經寫好的事。我們要會的是**選對工具、用對方法**。

---

## 1. Collection Framework 是什麼（p.3–4）

- Collection framework = 一組**現成的** data structures ＋ interfaces ＋ algorithms（排序、搜尋等）。
- 都在 `java.util` 這個 package 裡，所以要 `import java.util.*;` 或逐一 import。
- 好處（p.4）：
  - **減少開發時間**：不用自己寫 linked list、排序。
  - **品質比較高**：framework 的實作經過大量測試，效能也好。
  - **可以重複使用（reusability）**：同一個方法可以收任何 `List`，不管它是 `ArrayList` 還是 `LinkedList`。

## 2. 兩個 root interface：Collection 和 Map（p.5）

```text
Collection                 Map
├── Set                    └── SortedMap
│   └── SortedSet
├── List
└── Queue
    └── Deque   （p.5 的圖沒畫，p.32 才出現）
```

- `Collection`：裝「一個一個的元素」。今天討論的 Set、List、Queue 都在這棵樹下。
- `Map`：裝「一對一對的 key → value」，例如背號 → 球員。**今天不討論**（老師說今天不談 Map 和 hashing）。
- **Map 不是 Collection 的子介面**，它是另一棵樹的根，所以 `Map` 沒有 `add()`，而是用 `put(key, value)` 和 `get(key)`。

## 3. Collection interface 與常用方法（p.6–7）

`Collection` 是 `Set`、`List`、`Queue` 的共同父介面。三個子介面的一句話定義：

| Interface | 一句話 | 生活例子 |
|---|---|---|
| `Set` | 不能有重複元素 | 球隊名單 |
| `List` | 有順序，可以重複 | 手上的牌、播放清單 |
| `Queue` | 通常代表一條等待的隊伍 | 排隊、「接下來播放」 |

> **老師的重點句：Lists allow duplicate elements, while sets don't.**
>
> List 和 Set 最主要的差別就是能不能重複。同一個元素 `add` 兩次：List 會有兩份（`size` 加 2）；Set 第二次 `add` 回傳 `false`，`size` 不變。第 0 節的 playlist（4 首）和 library（3 首）、第 8 節 SetTest 的 12 個變 9 個，都是這句話的例子。

### Generic = 任何一種資料？（p.6）

p.6 最後一句：所有 core collection interfaces 都是 **generic**。老師的說法是 generic 可以放 **any kind of data**。這句話對，但要加兩個條件：

1. **任何一種「reference type」**：`String`、`Integer`、自己寫的 `Student` 都可以；`int`、`double` 這些 primitive 不行，要用 wrapper class（`Integer`、`Double`）。
2. **選定之後就只能放那一種**：`List<String>` 只能放 `String`。「any kind」是指寫 class 的人不用事先決定型別，**用的人**在宣告時決定（Week 10：type parameter `E` 是型別的參數）。

所以比較準確的說法是：**generic = 同一份程式可以用在任何一種資料上；每個 collection 物件只裝一種。** 這也呼應 p.3 那句 collection 裡的物件通常是 same type。

實際用 `javac`（JDK 25）編譯兩個錯誤寫法：

```java
List<String> names = new ArrayList<>();
names.add("Jim");
names.add(42);                        // 錯：List<String> 不能放 int
List<int> nums = new ArrayList<>();   // 錯：不能用 primitive
```

```text
GenericCheck.java:8: error: incompatible types: int cannot be converted to String
        names.add(42);
                  ^
GenericCheck.java:9: error: unexpected type
        List<int> nums = new ArrayList<>();
             ^
  required: reference
  found:    int
```

兩個錯誤都是 **compile time** 就抓到，不用等到執行（Week 10 的 compile-time type safety）。第一個錯誤就是「選定之後只能放那一種」；第二個是「只能用 reference type」，改成 `List<Integer>` 就可以，`add(10)` 時會 autoboxing。

### Collection 的常用方法（p.7）

| 方法 | 做什麼 |
|---|---|
| `add(e)` | 加一個元素 |
| `addAll(c)` | 把另一個 collection 的元素全部加進來 |
| `remove(o)` | 移除一個元素 |
| `removeAll(c)` | 移除所有「也在 c 裡」的元素 |
| `retainAll(c)` | 只保留「也在 c 裡」的元素（取交集） |
| `contains(o)` | 有沒有這個元素 |
| `containsAll(c)` | c 的元素是不是全部都有 |
| `toArray()` | 轉成陣列 |
| `iterator()` | 拿一個 iterator 逐一走訪；for-each 背後就是用它 |

p.6 說 `Collection` 有 **bulk operations**：`addAll`、`removeAll`、`retainAll`、`clear` 這種「一次處理一整批」的方法。

### Iterator（老師上課問到；p.7 最後一個方法）

**Iterator 是什麼**：一個「逐一走訪」collection 的物件。呼叫 `collection.iterator()` 會拿到一個 `Iterator<E>`，它記得現在走到哪裡，每次給你下一個元素。

三個方法：

| 方法 | 做什麼 |
|---|---|
| `hasNext()` | 後面還有沒有元素，回傳 `boolean` |
| `next()` | 拿下一個元素，並往前走一格；已經沒有了還呼叫會丟 `NoSuchElementException` |
| `remove()` | 移除**剛剛 `next()` 拿到的**那個元素 |

基本寫法：

```java
Iterator<String> it = hand.iterator();
while (it.hasNext()) {
    String card = it.next();
    System.out.print(" " + card);
}
```

**為什麼需要 iterator**：

1. **Set 沒有 index**：List 可以用 `for (int i = 0; i < list.size(); i++)` 加 `get(i)`，但 `Set` 沒有 `get(i)`。iterator 是 `Collection` interface 的方法，所以**每一種 collection 都能用同一種方式走訪**，不用知道內部是陣列、linked list 還是 hash table（又回到 p.3：不用管內部怎麼實作）。
2. **for-each 背後就是 iterator**：`for (String card : hand)` 編譯後就是上面的 `hasNext()` / `next()` 迴圈。所以只要 class 有 `iterator()`（implements `Iterable`），就能用 for-each。
3. **邊走邊刪要用 iterator**：在 for-each 裡呼叫 `list.remove(...)` 會丟 `ConcurrentModificationException`；要刪就用 `iterator.remove()`。

範例：[`IteratorDemo.java`](../src/IteratorDemo.java)

```text
walk the hand: 7 K 2 A 7
walk the roster: Ann Cara Ben
for-each: 7 K 2 A 7
after iterator.remove() of 7s: [K, 2, A]
list.remove() inside for-each -> ConcurrentModificationException
stack iterator: Jim Jess Jill   pop order: Jill Jess Jim
hasNext() after the last one: false
next() past the end -> NoSuchElementException
```

- 第 2 行：Set 也能走訪，但順序是 HashSet 決定的（Ann、Cara、Ben），和放入順序不同。
- 第 6 行：**Stack 的 iterator 是從底部走到頂端**（Jim、Jess、Jill），和 `pop` 的順序（Jill、Jess、Jim）相反。要照 LIFO 順序拿，就要用 `pop()`。PriorityQueue 也一樣：iterator 不照優先順序走，要一個個 `poll()`（第 11 節）。

**被問到時可以這樣回答（英文）**：

- *What is an iterator?* — An iterator is an object that lets us go through the elements of a collection one by one, using `hasNext()` and `next()`.
- *Why do we need it?* — Every `Collection` has `iterator()`, so we can loop over a `Set` or a `Queue` the same way as a `List`, even when there is no index.
- *How is it related to for-each?* — The enhanced for loop uses an iterator behind the scenes.
- *How do you remove while looping?* — Use `iterator.remove()`. Calling the list's own `remove()` inside a for-each loop throws `ConcurrentModificationException`.

## 4. Collections class：工具箱（p.8）

**`Collection`（沒有 s）是 interface；`Collections`（有 s）是 class**，裡面全是 `static` 方法，用來操作 collection。很容易搞混，考試常考。

| 方法 | 作用對象 | 做什麼 |
|---|---|---|
| `sort` | List | 排序 |
| `binarySearch` | List | 在**已排序**的 List 裡找元素 |
| `reverse` | List | 反轉順序 |
| `shuffle` | List | 隨機打亂（洗牌） |
| `fill` | List | 每個位置都換成同一個物件 |
| `copy` | List | 把一個 List 的 reference 複製到另一個 |
| `min` / `max` | Collection | 最小 / 最大的元素 |
| `addAll` | Collection | 把一串元素（或陣列）加進 collection |
| `frequency` | Collection | 某個元素出現幾次 |
| `disjoint` | 兩個 Collection | 兩者是否**完全沒有**共同元素 |

- 大部分只能用在 `List`（因為需要「位置」），`min`、`max`、`frequency`、`disjoint`、`addAll` 可以用在任何 `Collection`。
- 「polymorphically」的意思：方法參數宣告成 `List<T>`，所以 `ArrayList`、`LinkedList`、`Vector` 都能傳進去（Week 8 的 interface polymorphism）。
- `binarySearch` 只能用在排好序的 List，否則結果不可靠。
- 第 0 節的牌就用了 `sort`、`reverse`、`shuffle`、`frequency`、`min`、`max`；球隊用了 `disjoint`。

### static 的性質：class 和 parameter（老師上課提到）

老師講 p.8 時把 static 和 **class**、**parameter** 連在一起。p.8 的第一句是 `Collections` 提供 **static methods**，用 **polymorphic** 的方式操作 collection。原句可能是類似這樣（依講義推測，不是逐字紀錄）：

> *These are static methods, so they belong to the class, not to an object. You call them with the class name, like `Collections.sort(list)`, and pass the collection in as a parameter.*

拆成兩個重點：

1. **static → 屬於 class**：不用（也不能）建立 `Collections` 物件，直接用 class 名稱呼叫：`Collections.sort(hand)`。`Collections` 的 constructor 是 `private`，硬要 `new` 會編譯錯誤（JDK 25 實際訊息）：

   ```text
   StaticCheck.java:9: error: Collections() has private access in Collections
           Collections c = new Collections();
                           ^
   ```

2. **要處理的 collection 從 parameter 傳進來**：static method 沒有 `this`，不知道要處理哪個物件，所以要把 list 當參數傳進去。對照 Week 4 的 instance vs static：

   | | 呼叫方式 | 處理的對象 |
   |---|---|---|
   | instance method | `hand.add("Q")` | 點號前面的物件自己（`this`） |
   | static method | `Collections.sort(hand)` | 括號裡的 parameter |

   參數型別宣告成 `List<T>` 或 `Collection<T>`，所以任何實作 class 都能傳進去，這就是 p.8 說的 **polymorphically**。

老師在白板上寫 `Arrays.copyOf(A, A.length * 2)` 時，也在 `Arrays` 下面畫線，是同一個重點（第 5 節的白板）。同樣的模式在講義其他地方也有：p.21 的 `Arrays.asList(colors)`（`Arrays` 也是放 static 方法的工具 class，陣列從 parameter 傳進去）。p.21 的 `private static final String colors[]` 則是 static **field**：屬於 `SetTest` 這個 class，只有一份。

## 5. List：ArrayList、LinkedList、Vector（p.9–11）

### List 的特性（p.9）

- 又叫 **sequence**：有順序、可以重複。
- index 從 **0** 開始，和陣列一樣。
- 實作 `List` 的 classes：`ArrayList`、`LinkedList`、`Vector`。
- **Autoboxing**：List 只存 reference，所以 `list.add(10)` 時 `int` 會自動包成 `Integer`（Week 5 wrapper classes）。課堂上老師用 `in.add` 講這一點，見第 17 節第三部分（`Arrays.asList` 做出來的 list 不能 `add`）。
- `ArrayList`、`Vector`：內部是**可以變大的陣列**（resizable array）。
- `LinkedList`：內部是 **linked list**（第 6 節）。

### Vector（p.10–11）

- 和 `ArrayList` 一樣是動態陣列。
- 最主要的差別：`Vector` 預設是 **synchronized**。簡單說就是多個 thread 同時用也安全，代價是比較慢。單一 thread 的程式一般用 `ArrayList`。
- size ≤ capacity：size 是現在放了幾個，capacity 是目前內部陣列的大小。
- 需要變大時：有設 capacity increment 就加那麼多；沒設（= 0）就**變兩倍**。
- 預設 capacity 是 **10**。

四個 constructor（p.11）：

| Constructor | 初始 capacity | 變大時 |
|---|---|---|
| `Vector()` | 10 | 兩倍 |
| `Vector(Collection<? extends E> c)` | 依 c 的大小 | 兩倍 |
| `Vector(int initialCapacity)` | 自己指定 | 兩倍 |
| `Vector(int initialCapacity, int capacityIncrement)` | 自己指定 | 每次加 capacityIncrement |

範例：[`ListDemo.java`](../src/ListDemo.java)

```text
ArrayList:  [10, 20, 30, 10], index 0 = 10
LinkedList: [10, 20, 30]
chain: [A, B, C, D], first = A, last = D
new Vector: size 0, capacity 10
after 11 adds: size 11, capacity 20
Vector(4, 3) after 5 adds: capacity 7
```

- 放第 11 個元素時，capacity 從 10 變成 20（兩倍）。
- `Vector(4, 3)` 放第 5 個時，capacity 從 4 變成 7（加 3）。

### 白板：為什麼 Vector 要 synchronized（p.10）

p.10 說 Vector 和 ArrayList 最主要的差別是 Vector **synchronized**。老師在白板上畫了一個 box：

```text
            ┌─────────────┐
 read ────→ │  100  →  0  │ ←──── withdraw 100
            └─────────────┘
```

- box = 一份**共用的資料**，例如帳戶餘額 100。
- 左邊箭頭：有人在 **read**（讀餘額）。
- 右邊箭頭：同時有另一個人在 **withdraw 100**（領 100 元）。
- 領完之後 box 裡的 100 變成 0。

**問題在哪**：兩件事**同時**發生時（兩個 **thread**），左邊可能剛讀到 100，右邊就把它改成 0。左邊以為還有 100，接著照 100 去做事，就錯了。更糟的是兩邊都要領 100：兩邊都先讀到 100、都覺得夠，結果領了兩次，帳戶卻只有 100。這種「誰先誰後不一定，結果就跟著不一定」的問題叫 **race condition**（你聽到的 read problem 可能是 race problem）。

**synchronized 的意思**（你聽到的 syschomize）：一次**只讓一個 thread** 進去用這份資料，其他 thread 要**排隊等**它做完。老師說的「儲存 data 以後，希望另一個輸入不能（同時）修改它」就是這個意思：有人正在讀或改的時候，別人不能插進來改。

| | ArrayList | Vector |
|---|---|---|
| synchronized | 否 | 是（每個方法一次只讓一個 thread 用） |
| 多個 thread 同時改 | 可能掉資料或出錯 | 安全 |
| 速度 | 快 | 慢一點（要排隊、上鎖） |
| 什麼時候用 | 一般程式（只有一個 thread） | 多個 thread 共用同一個 list |

範例：[`SyncDemo.java`](../src/SyncDemo.java)（thread 的寫法之後才會教，這裡只看結果）

```text
not synchronized:
  A unsafe withdraw 100: true
  B unsafe withdraw 100: true
  balance = 0
synchronized:
  A safe withdraw 100: true
  B safe withdraw 100: false
  balance = 0

two threads x 100000 adds (expected 200000):
  ArrayList size = 120109
  Vector    size = 200000
```

- **沒有 synchronized**：A、B 都領成功（`true`、`true`），一共領走 200，餘額卻顯示 0（另一次跑出 `-100`）。兩個人都先讀到 100，所以都覺得夠。
- **有 synchronized**：B 要等 A 做完才能進去，這時餘額已經是 0，所以 B 領不到（`false`）。這才是對的。
- **List 的例子**：兩個 thread 各加 100,000 個，應該要有 200,000 個。ArrayList 每次都少（三次分別是 120109、122632、178312），Vector 每次都剛好 200000。
- 每次跑的數字都不一樣，這就是 race condition 的特徵：結果看誰剛好先執行。

### 白板：「可以變大的陣列」怎麼變大（`Arrays.copyOf`）

Java 的陣列一建立，長度就固定了。那 `ArrayList`、`Vector` 怎麼「變大」？老師在白板上畫了這個過程：

```text
A ──┐  [ ■ | ■ | ■ | ■ | ■ ]                       length 5（滿了）
    │    ↓   ↓   ↓   ↓   ↓      每一格複製過去
    └→ B = [ ■ | ■ | ■ | ■ | ■ |   |   |   |   |   ]   length 10

Arrays.copyOf(A, A.length * 2);
```

步驟：

1. 舊陣列 `A`（長度 5）已經滿了。
2. 建一個**新的**陣列 `B`，長度是兩倍（10）。
3. 把 `A` 的每個元素一格一格複製到 `B` 的前 5 格（白板上的箭頭）。
4. 讓原本的變數改指向新陣列（白板上 `A` 彎過去指到 `B` 的箭頭）。舊陣列沒人用了，之後被 garbage collector 回收。

這一整串在 Java 裡一行就做完：

```java
A = Arrays.copyOf(A, A.length * 2);
```

- 第一個參數：要複製的陣列。
- 第二個參數：新陣列的長度。比原本長的話，多出來的格子補預設值（`int` 補 `0`，物件補 `null`）；比原本短的話，後面的元素會被截掉。
- 回傳的是**新的陣列**，所以要接回變數，否則 `A` 還是舊的那個。

老師在 **`Arrays`** 下面畫了線：`Arrays` 是 class 名稱，`copyOf` 是 **static method**，用 class 名稱呼叫，要處理的陣列從 **parameter** 傳進去。這就是第 4 節「static 和 class、parameter」的例子，和 `Collections.sort(list)` 同一個模式（`Arrays` 處理陣列，`Collections` 處理 collection）。

範例：[`GrowArray.java`](../src/GrowArray.java)

```text
by hand:        [1, 2, 3, 4, 5, 0, 0, 0, 0, 0] length 10
Arrays.copyOf:  [1, 2, 3, 4, 5, 0, 0, 0, 0, 0] length 10
same array object? false
String[] grown: [7, K, 2, A, 7, Q, null, null, null, null] length 10
```

- 第 1 行：自己用 for 迴圈複製（白板的箭頭）；第 2 行：`Arrays.copyOf` 一行做完，結果一樣。
- `same array object? false`：`copyOf` 產生的是另一個陣列物件，不是把原本的拉長。
- `String[]` 多出來的格子是 `null`。

和講義的關係：

- p.9「resizable-array implementations」、p.10 Vector「沒設 capacity increment 就變兩倍」，內部就是這個動作。
- 第 0 節說 collection 裡放的是 <ins>references</ins>：`String[]` 複製的是 reference，新舊陣列的格子指向同一批 `String` 物件，字串本身沒有被複製。
- 補充（講義沒有）：`Vector` 是變兩倍；`ArrayList` 實際上是變約 **1.5 倍**。不管倍數，都是「建新陣列 → 複製 → 換掉舊的」。
- 為什麼不每次只加 1 格：每次變大都要把全部元素複製一次，很花時間。一次多給一些空間，就不用常常複製。

### ArrayList 和 LinkedList 怎麼選（補充，講義沒有）

| | ArrayList | LinkedList |
|---|---|---|
| 內部 | 陣列 | 雙向 linked list |
| `get(i)` 拿第 i 個 | 快，直接算位置 | 慢，要從頭或尾一個個走 |
| 在開頭插入 / 刪除 | 慢，後面全部要往後移 | 快，改兩個 link 就好 |
| 一般情況 | 預設用這個 | 常在頭尾增刪時用 |

## 6. Linked list 的觀念（p.12–16）

- Linked list 把資料存成一串 **node**，每個 node 記得下一個 node 在哪裡，像一條鏈子。
- 一個 node 至少有兩部分（p.13）：
  - **data portion**：資料本身
  - **link portion**：指向下一個 node 的 reference

### 白板：node 是切成兩半的 box

老師畫了一個 box 切成兩半，一半是 **data**，一半是 **link to the next node**：

```text
   node             node             node
 ┌──────┬──────┐  ┌──────┬──────┐  ┌──────┬──────┐
 │ data │ next ─┼─→│ data │ next ─┼─→│ data │ null │
 └──────┴──────┘  └──────┴──────┘  └──────┴──────┘
```

老師講到 *random order*、*sequential*、*node*（你聽到的 nord 應該是 **node**）。這幾個字放在一起的意思：

| | 意思 | 白板上看到的 |
|---|---|---|
| **sequential order** | 資料**邏輯上**有先後順序（p.12：store collections of data in a sequential order） | 箭頭一個接一個 |
| **random**（記憶體位置） | node 在記憶體裡的位置**不連續、散在各處**，順序是靠 link 串起來，不是靠擺在一起 | box 可以畫在任何地方，只要箭頭接得上 |
| **sequential access** | 要拿第 n 個，只能從第一個 node 順著 `next` 一個個走 | 沿著箭頭走 |

和陣列對照（這組名詞常一起考）：

| | 陣列 / ArrayList | LinkedList |
|---|---|---|
| 記憶體 | 連續的一排格子 | node 散在各處，用 link 串起來 |
| 拿第 n 個 | **random access**：直接算位置跳過去 | **sequential access**：從頭一個個走 |
| 中間插入 / 刪除 | 後面全部要挪 | 改前後的 link 就好 |

所以老師說的 random 有兩種可能：一是 linked list 的 node 在記憶體中的位置是隨意的（不連續），二是在和陣列的 **random access** 對照。兩種講的是同一件事：linked list 順序靠 link，所以只能 sequential 地走，不能直接跳。

### Terminology（p.14）

| 名詞 | 意思 |
|---|---|
| header / first node | 第一個 node |
| successor | 下一個 node；最後一個 node 沒有 successor，它的 link 是 `null` |
| predecessor | 前一個 node；第一個 node 沒有 predecessor |
| length | 有幾個元素；可以是 0（empty list） |

### 從 head 開始怎麼接下去（p.14 Terminology，課堂講解）

老師在 **Terminology（p.14）** 這頁講 linked list 怎麼連接：**head node = header**，也就是第一個 node。

**怎麼接**：list 本身只記住 `head` 一個 reference。每個 node 的 `next` 指向下一個 node，最後一個 node 的 `next` 是 `null`，代表結束。

```text
 head
  │
  ▼
┌─────┬────┐   ┌─────┬────┐   ┌──────┬──────┐
│ Amy │  ●─┼──→│ Ben │  ●─┼──→│ Cara │ null │
└─────┴────┘   └─────┴────┘   └──────┴──────┘
```

- 要找到 Ben：從 `head` 拿到 Amy，再看 Amy 的 `next`。
- 要走完整個 list：從 `head` 開始，一直 `current = current.next`，直到 `current == null`。

**白板：heap 裡的 node**

老師在白板上畫了 **heap**：每個 node 在 heap 裡的位置**各自不同、不一定相鄰**，所以必須把它們的位置（**reference**）存起來，才找得到下一個。

```text
 heap（記憶體）
 ┌──────────────────────────────────────────────┐
 │   @300 ┌──────┬──────┐                         │
 │        │ Cara │ null │                         │
 │        └──────┴──────┘                         │
 │                          @100 ┌─────┬──────┐   │
 │                               │ Amy │ @520 │   │
 │                               └─────┴──────┘   │
 │        @520 ┌─────┬──────┐                     │
 │             │ Ben │ @300 │                     │
 │             └─────┴──────┘                     │
 └──────────────────────────────────────────────┘
   head = @100

   順序：head(@100) Amy → @520 Ben → @300 Cara → null
```

- 三個 node 在 heap 裡東一個西一個，擺放位置和順序無關。
- 順序完全靠 `next` 裡存的位置：Amy 存著 Ben 的位置 `@520`，Ben 存著 Cara 的位置 `@300`。
- `head` 存第一個 node 的位置 `@100`。沒有 `head`，就找不到整條 list。
- `@100`、`@520` 只是示意。Java 不會讓程式看到真正的記憶體位址，也不能拿 reference 做加減，但概念相同：reference 就是「去哪裡找這個物件」。
- 對照陣列：陣列的元素是連續的一排，知道開頭和 index 就能算出位置，所以不用每格存「下一格在哪」。linked list 的 node 不連續，所以每個 node 都要多存一個 reference。

**在 Java 裡怎麼存**：

- 每個 node 都是一個**物件**，用 `new` 建出來，放在 **heap**（記憶體中存放物件的地方），位置各自不同，不一定相鄰。
- 變數和 field 裡存的不是物件本身，而是 **reference**（物件在 heap 上的位置）。`head` 存第一個 node 的位置，每個 node 的 `next` 存下一個 node 的位置。Java 沒有 C 那種可以直接運算的 pointer，reference 就是 Java 版的「指向」。
- 所以「連接」就是 `a.next = b;`：把 b 的 reference 存進 a 的 `next`。
- data 如果是物件（例如 `String`），node 裡存的也是 reference，名字字串本身在 heap 的另一個地方（第 0 節的 <ins>references</ins>）。

**Java 的 `java.util.LinkedList` 實際上存什麼**（p.16，JDK 原始碼）：

```java
public class LinkedList<E> ... {
    transient int size;
    transient Node<E> first;   // head
    transient Node<E> last;    // tail
    private static class Node<E> {
        E item;          // data
        Node<E> next;    // 下一個
        Node<E> prev;    // 前一個（doubly linked）
    }
}
```

和白板的差別：Java 的版本多記了 `last` 和每個 node 的 `prev`，所以頭尾都能直接操作、也能往回走（點名比喻裡「記住前一位」）。

**常見操作怎麼改 link**（範例 [`MyLinkedList.java`](../src/MyLinkedList.java)，單向版）：

| 操作 | 步驟 |
|---|---|
| `addFirst(x)` | 新 node 的 `next` 指向舊的 `head`，再讓 `head` 指向新 node |
| `addLast(x)` | 從 `head` 走到 `next == null` 的最後一個，讓它的 `next` 指向新 node |
| 插在 Ben 後面 | 新 node 的 `next` = Ben 的 `next`；Ben 的 `next` = 新 node（順序不能反，否則會弄丟 Cara） |
| `get(i)` | 從 `head` 走 `i` 次 `next`（sequential access） |

```java
// addFirst：兩行的順序很重要
node.next = head;   // 先接上原本的第一個
head = node;        // 再把 head 移到新 node
```

（順序反過來的話，原本的 node 沒有 reference 指著，會被 GC 回收，見第 18 節第 10 點。）

實際輸出：

```text
empty:            head -> null
addLast Ben, Cara head -> [Ben] -> [Cara] -> null
addFirst Amy      head -> [Amy] -> [Ben] -> [Cara] -> null
insert Bob after Ben head -> [Amy] -> [Ben] -> [Bob] -> [Cara] -> null
get(2) = Bob, size = 4
```

- 空 list 時 `head` 是 `null`。
- 插入 Bob 時，Amy 和 Cara 都沒動，只改了 Ben 的 `next` 和 Bob 的 `next`。

### Linked list vs Array 總比較（課堂：compare with array）

> **老師的重點句：Array is fixed, linked list is dynamic.**
>
> - **Array is fixed**：建立時就決定長度（`new int[5]`），之後不能變。要放更多，只能建一個新的、更大的陣列再全部複製過去。
> - **Linked list is dynamic**：沒有事先決定的長度。要加一個元素就 `new` 一個 node 接上去，要刪就把它跳過，list 跟著變長變短，不用搬其他元素。
> - 注意：`ArrayList` 用起來也會「變大」，但那是它在背後幫你建新陣列再複製（第 5 節白板），裡面還是固定長度的 array。

用同一組資料 `10, 25, 55, 21, 12` 對照：

```text
Array（連續的一排，靠 index）
 index:   0    1    2    3    4
        ┌────┬────┬────┬────┬────┐
        │ 10 │ 25 │ 55 │ 21 │ 12 │
        └────┴────┴────┴────┴────┘

Linked list（散在 heap 各處，靠 next）
 head → [10|●] → [25|●] → [55|●] → [21|●] → [12|null]
```

| 比較項目 | Array | Linked list |
|---|---|---|
| 記憶體 | **連續**的一排格子 | node **散在 heap 各處**，不一定相鄰 |
| 怎麼找到下一個 | index + 1，直接算出位置 | 看目前 node 的 `next` |
| 大小 | 建立時固定（`new int[5]`）；要變大只能建新陣列再複製（第 5 節白板 `Arrays.copyOf`） | 不固定，要多少 node 就 `new` 多少個 |
| 每個元素多佔的空間 | 沒有，只存資料 | 每個 node 多一個 `next` reference（doubly 再多一個 `prev`） |
| 拿第 i 個 | `arr[i]` 一步到位（**random access**） | 從 `head` 走 i 次 `next`（**sequential access**） |
| 加在最前面 | 全部往後挪一格 | 新 node 接上 `head`，再移 `head`：兩步（課堂的 `add`） |
| 加在最後面 | 有空位就直接放；滿了要整個複製 | 走到最後一個再接上（有記 `last` 的話一步） |
| 插入 / 刪除中間 | 後面的元素全部要挪 | 找到位置後只改前後的 link |
| 走訪全部 | `for (int i = 0; i < arr.length; i++)` | `while (current != null) { …; current = current.getNext(); }` |
| 怎麼知道結束 | `i < arr.length` | `current != null` |
| 常見錯誤 | `ArrayIndexOutOfBoundsException`（index 超出範圍） | `NullPointerException`（對 `null` 呼叫 `getNext()`）、少印最後一個（課堂的 `display()`） |
| Java 對應 | `int[]`、`ArrayList`（內部是陣列） | `java.util.LinkedList`（doubly linked） |

**走訪的寫法對照**：

```java
// Array：用 index，從 0 走到 length - 1
int[] arr = {10, 25, 55, 21, 12};
for (int i = 0; i < arr.length; i++) {
    System.out.print(arr[i] + " ");
}

// Linked list：用 reference，從 head 走到 null
Node<Integer> current = head;
while (current != null) {
    System.out.print(current.getData() + " ");
    current = current.getNext();
}
```

兩個迴圈的結構其實一樣：

| | Array | Linked list |
|---|---|---|
| 起點 | `i = 0` | `current = head` |
| 繼續的條件 | `i < arr.length` | `current != null` |
| 往下一個 | `i++` | `current = current.getNext()` |
| 拿資料 | `arr[i]` | `current.getData()` |

課堂 `display()` 的兩個錯誤，換成陣列就很好懂：忘了 `current = current.getNext()` 等於忘了 `i++`（無限迴圈）；條件寫 `getNext() != null` 等於寫成 `i < arr.length - 1`（少印最後一個）。

**在最前面加一個元素**：

```java
// Array：先建大一格的新陣列，全部往後挪，再放進 index 0
int[] bigger = new int[arr.length + 1];
for (int i = 0; i < arr.length; i++) {
    bigger[i + 1] = arr[i];     // 每個元素都要搬
}
bigger[0] = 99;
arr = bigger;

// Linked list：兩行，其他 node 都不用動
newNode.setNext(head);
head = newNode;
```

**什麼時候用哪一個**：

- 常常「用位置拿資料」（第 i 個）→ **Array / ArrayList**。
- 常常「在前面或中間插入、刪除」→ **Linked list**。
- 不確定時，一般程式預設用 `ArrayList`。

### Node class（p.15）

p.15 的 `Node` class（用在 ADT Bag 的 linked 實作）：

```java
class Node {
    private T data;     // 這一格存的資料
    private Node next;  // 指向下一個 node
    // constructors, getData / setData / getNextNode / setNextNode
}
```

- `next` 的型別是 `Node` 自己，這種 class 叫做 self-referential class。
- `T` 是 Week 10 的 type parameter；講義只放片段，外層要是 generic class（例如 `class LinkedBag<T>`）才能用 `T`。

**Generic 是什麼（上課時的疑問）**：把**型別當成參數**。寫 class 時先用 `T`（或 `E`）代表「某種型別」，使用時才決定是哪一種。所以同一個 `Node` 可以存任何型別的 data：

```java
Node<String>  a;   // data 是 String，例如點名時的名字
Node<Integer> b;   // data 是 Integer
```

- 同一份程式可以用在各種型別，不用為每種型別各寫一個 `Node`。
- 只能用 reference type：可以是 `Node<Integer>`，不能是 `Node<int>`。
- 型別在編譯時檢查，放錯型別會直接編譯錯誤。
- p.6 也說所有 core collection interfaces 都是 generic（第 3 節「Generic = 任何一種資料？」），`LinkedList<E>` 裡的 node 就是這樣存 `E`。

Java 的 `LinkedList`（p.16）：

- 內部是 **doubly linked list**：每個 node 有 `next` 和 `previous` 兩個 link，另外記住 `firstNode` 和 `lastNode`，所以頭尾都能直接操作（`addFirst`、`addLast`、`getFirst`、`getLast`）。
- 可以存重複元素。

### 課堂比喻：用點名解釋 linked list

老師把整間教室當成一個 linked list 來點名：每個人記住**前一位**的名字，再把自己的名字傳給**下一個人**。

```text
 first                                                    last
   ↓                                                        ↓
 [ Amy ] ⇄ [ Ben ] ⇄ [ Cara ] ⇄ [ Dan ] ⇄ [ Eve ]
 前：null    前：Amy   前：Ben    前：Cara   前：Dan
 後：Ben     後：Cara  後：Dan    後：Eve    後：null
```

對照：

| 教室 | Linked list |
|---|---|
| 每一位同學 | 一個 **node** |
| 同學的名字 | **data portion** |
| 記住的「前一位是誰」 | **previous** link（指向 predecessor） |
| 傳給的「下一個人」 | **next** link（指向 successor） |
| 第一位（前面沒有人） | header / first node，previous 是 `null` |
| 最後一位（後面沒有人） | last node，next 是 `null` |
| 前後都記 | **doubly** linked list，Java 的 `LinkedList` 就是這樣（p.16） |

這個比喻同時說明了 linked list 和陣列的差別：

- **不能直接跳到第 n 個**：要點到第 5 位，只能從第一位開始一個傳一個（`get(4)` 要走 4 步）。陣列像有座位號碼，可以直接看第 5 個座位。
- **插入一個人很容易**：新同學要插到 Ben 和 Cara 中間，只要 Ben 改成「下一個是新同學」、Cara 改成「前一個是新同學」，其他人都不用動。陣列的話，後面所有人都要往後挪一個座位。
- **大家不用坐在一起**：順序靠每個人記住的名字（reference）串起來，不是靠座位排在一起。陣列的元素在記憶體裡是連續的，linked list 的 node 可以散在各處。

## 7. Stack：後進先出（p.17–19）

- **Stack is last in, first out.**（老師上課的說法）**LIFO**：最後放進去的最先拿出來。像牌堆或一疊盤子，只能動最上面那個。
- 和 Queue 對照：Queue 是 first in, first out（FIFO），排隊先到先走；Stack 是疊盤子，最後疊上去的最先拿走。
- Java 的 `Stack` 是 `Vector` 的 subclass。
### 白板：Stack 的結構圖（課堂）

老師畫了一個大盒子，裡面一格一格疊著小盒子，最上面標 **top**：

```text
   push(Joe) ↓     ↑ pop() → Joe
          ┌───────────┐
   top →  │    Joe    │   ← 最後放進去，最先拿出來
          ├───────────┤
          │   Jane    │
          ├───────────┤
          │   Jill    │
          ├───────────┤
          │   Jess    │
          ├───────────┤
          │    Jim    │   ← 最早放進去，最後才拿得到
          └───────────┘
```

- **`push()`**：把新的小盒子放到**最上面**，`top` 往上移到它。
- **`pop()`**：從**最上面**拿走一個，也就是從頂端數下來的第一個，等於**最後放進去的那個**。拿走後 `top` 往下移。
- **只能從 top 這一端進出**，中間和底下的拿不到，要先把上面的拿走。
- 所以是 **LIFO**（last in, first out）。

和 linked list 連起來想：stack 可以用 linked list 做，`top` 就是 `head`。`push` 就是課堂的 `add`（加在最前面：`newNode.setNext(head); head = newNode;`），`pop` 就是拿走 `head` 再讓 `head = head.getNext()`。課堂 `LinkedList` 依序 `add` 12、21、55、25、10，`display()` 印出 `10 25 55 21 12`，正好就是 stack 由上往下的順序。

### Stack 是 Vector 的 subclass：Vector 的缺點（課堂）

p.17 說 Stack 是 **Vector 的 subclass**。老師接著問：Vector 有什麼缺點，讓它（和 Stack）比較慢？

**缺點一：synchronized 讓它變慢**

- Vector 的每個方法都是 **synchronized**（第 5 節白板：read 和 withdraw 100）：每次呼叫都要先「上鎖」，確定只有一個 thread 在用，做完再「解鎖」。
- 多個 thread 共用時，這個保護是必要的。但**大部分程式只有一個 thread**，根本不會有人同時來改，每次 `push`、`pop` 還是要付上鎖、解鎖的成本，所以比較慢。
- Stack 繼承 Vector，所以 Stack 的 `push`、`pop` 也都有這個成本。
- 對照：`ArrayList` 沒有 synchronized，所以比 Vector 快；`ArrayDeque` 也沒有，所以比 Stack 快。

**缺點二（補充）：繼承了不該有的方法**

Stack 繼承 Vector，所以 Vector 的方法 Stack 全都有，包括可以用 index 拿或插在任意位置的方法。這會破壞 LIFO「只能從 top 進出」的規則。實測：

```java
Stack<String> s = new Stack<>();
s.push("Jim"); s.push("Jess"); s.push("Jill");
s.get(0);              // Jim：拿到的是最底下的，不是 top
s.add(0, "Sneaky");    // 插到最底下
s.remove("Jess");      // 從中間抽走
```

```text
stack: [Jim, Jess, Jill], is a Vector? true
get(0) = Jim  (bottom, not the top)
after add(0, Sneaky), remove(Jess): [Sneaky, Jim, Jill]
```

**所以現在建議用 `ArrayDeque` 當 stack**（Java 官方文件的建議）：沒有 synchronized，也只提供頭尾的操作。

```java
Deque<String> d = new ArrayDeque<>();
d.push("Jim"); d.push("Jess"); d.push("Jill");
d.pop();   // Jill
```

```text
ArrayDeque as stack: [Jill, Jess, Jim], pop = Jill
```

（`ArrayDeque` 印出來是 top 在左邊；`Stack` 印出來是底部在左邊。）

- 主要方法（講義 p.17 的列表有誤，正確版本見第 13 節）：

| 方法 | 做什麼 |
|---|---|
| `push(e)` | 放到最上面 |
| `pop()` | 拿走並回傳最上面的 |
| `peek()` | 看最上面的，**不拿走** |
| `empty()` | 是不是空的 |
| `search(o)` | 從最上面數第幾個（最上面 = 1），找不到回傳 -1 |

範例：[`StackDemo.java`](../src/StackDemo.java)（p.18 的 Jim、Jess、Jill、Jane、Joe）

```text
stack (bottom -> top): [Jim, Jess, Jill, Jane, Joe]
Joe is at the top of the stack.
Joe is removed from the stack.
Jane is at the top of the stack.
Jane is removed from the stack.
stack now: [Jim, Jess, Jill], empty? false
search("Jim") = 3 (1 = top)
```

- p.19 的圖 (a)–(e) 是一個個 push 上去，(f) 拿走 Joe，(g) 拿走 Jane。
- `println(stack)` 印出來是**底部在左、頂端在右**。
- `peek` 只看不拿：兩次 `peek` 之間沒有 `pop` 的話，會看到同一個。
- Java 官方文件建議新程式用 `ArrayDeque` 當 stack（第 10 節），`Stack` 是舊的 class。

### 課堂：Stack example 逐步圖解（p.18–19）

p.19 的圖（自己重畫）：

![Stack push 五個名字再 pop 兩次](assets/stack-push-pop.svg)

p.18 的程式（加上宣告）：

```java
Stack<String> stringStack = new Stack<>();
stringStack.push("Jim");
stringStack.push("Jess");
stringStack.push("Jill");
stringStack.push("Jane");
stringStack.push("Joe");

String top = stringStack.peek();   // returns "Joe"
System.out.println(top + " is at the top of the stack.");

top = stringStack.pop();           // removes and returns "Joe"
System.out.println(top + " is removed from the stack.");

top = stringStack.peek();          // returns "Jane"
System.out.println(top + " is at the top of the stack.");

top = stringStack.pop();           // removes and returns "Jane"
System.out.println(top + " is removed from the stack.");
```

**結構說明：每一步 stack 裡有什麼**（由下往上寫，最右邊是 top）

| 圖 | 程式 | 動作 | stack（底 → top） | top | 回傳 |
|---|---|---|---|---|---|
| — | `new Stack<>()` | 建一個空的 stack | （空） | 沒有 | — |
| (a) | `push("Jim")` | Jim 放到最上面 | Jim | Jim | — |
| (b) | `push("Jess")` | Jess 疊在 Jim 上 | Jim, Jess | Jess | — |
| (c) | `push("Jill")` | | Jim, Jess, Jill | Jill | — |
| (d) | `push("Jane")` | | Jim, Jess, Jill, Jane | Jane | — |
| (e) | `push("Joe")` | 五個都放進去了 | Jim, Jess, Jill, Jane, Joe | Joe | — |
| (e) | `peek()` | **只看** top，不拿走 | 不變 | Joe | `"Joe"` |
| (f) | `pop()` | **拿走** top | Jim, Jess, Jill, Jane | Jane | `"Joe"` |
| (f) | `peek()` | 只看新的 top | 不變 | Jane | `"Jane"` |
| (g) | `pop()` | 拿走 top | Jim, Jess, Jill | Jill | `"Jane"` |

輸出（`StackDemo.java` 實測）：

```text
Joe is at the top of the stack.
Joe is removed from the stack.
Jane is at the top of the stack.
Jane is removed from the stack.
```

**看圖要注意的地方**：

- **只有 top 會變**：每次 `push` 都疊在最上面，每次 `pop` 都從最上面拿。底下的 Jim 從 (a) 到 (g) 都沒動過。
- **`peek` 和 `pop` 的差別**：兩個都回傳 top，但 `peek` 不改 stack（圖不變），`pop` 會把它拿走（圖 (f)、(g) 歪掉的那個盒子）。所以 `peek` 之後立刻 `pop`，拿到的是同一個人。
- **最後進的最先出（LIFO）**：Joe 最後進、最先出；Jim 最先進，要等上面四個都拿走才拿得到。
- **用 linked list 想**：top 就是 `head`。`push` = 課堂的 `add`（`newNode.setNext(head); head = newNode;`），`pop` = 回傳 `head` 的資料再 `head = head.getNext()`，`peek` = 只回傳 `head` 的資料。

## 8. Set：不能重複（p.20–21）

- `Set` 是不含重複元素的 `Collection`。
- 兩個常見實作：

| Class | 內部 | 走訪順序 |
|---|---|---|
| `HashSet` | hash table | **不保證**任何順序 |
| `TreeSet` | 排序樹 | 由小到大排好 |
| `LinkedHashSet`（補充） | hash table + linked list | 照放進去的順序 |

**關於 hash（老師說不談數學）**：只要記得三件事：

1. `HashSet` 用 hash table 存資料，所以 `add`、`contains`、`remove` 都很快。
2. 印出來或用 for-each 走訪時，順序**看起來像亂的**，不要背、也不要依賴它。
3. 想要排序就用 `TreeSet`，想保留放入順序就用 `LinkedHashSet`。

（之後如果把自己寫的 class 放進 `HashSet`，要改寫 `equals()` 和 `hashCode()`，Java 才知道兩個物件算不算「重複」。這是 Object class 的內容，講義這週沒提。）

範例：[`SetTest.java`](../src/SetTest.java)（p.21 的顏色陣列，補上 `main` 和 `TreeSet` 對照）

講義 p.21 的程式只有第 9–35 行（class、陣列、constructor、`printNonDuplicates`），沒有 `import` 和 `main`。完整可執行版本：

```java
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/** p.21: remove duplicates by copying a List into a Set. Adds main and a TreeSet comparison. */
public class SetTest {

    private static final String[] colors = { "red", "white", "blue",
            "green", "gray", "orange", "tan", "white", "cyan",
            "peach", "gray", "orange" };

    public SetTest() {
        List<String> list = Arrays.asList(colors);
        System.out.printf("ArrayList: %s%n", list);
        printNonDuplicates(list);
    }

    private void printNonDuplicates(Collection<String> collection) {
        Set<String> set = new HashSet<>(collection);

        System.out.println("\nNonduplicates are: ");
        for (String s : set) {
            System.out.printf("%s ", s);
        }
        System.out.println();

        System.out.println("\nTreeSet (sorted): " + new TreeSet<>(collection));
        System.out.println("sizes: list " + collection.size() + ", set " + set.size());
    }

    public static void main(String[] args) {
        new SetTest();
    }
}
```

和講義的差別：

| 講義 p.21 | 這裡 | 原因 |
|---|---|---|
| 沒有 `import` | 加上 `java.util.*` 的 6 個 import | 不 import 會編譯錯誤 |
| 沒有 `main` | 加上 `main`，裡面 `new SetTest();` | 沒有 `main` 不能執行；程式邏輯在 constructor 裡，所以 new 一個物件就會跑 |
| `String colors[]` | `String[] colors` | 意思一樣，Java 慣例寫法 |
| `List< String >`、`new HashSet< String >( collection )` | `List<String>`、`new HashSet<>(collection)` | 空格不影響；`<>` 是 diamond，編譯器自己推型別 |
| — | 多印 `TreeSet` 和 size | 對照用 |

程式流程：

1. `main` → `new SetTest()` → 執行 constructor。
2. `Arrays.asList(colors)`：陣列包成 `List`，12 個元素，含重複的 `white`、`gray`、`orange`。印出來和陣列順序一樣。
3. `printNonDuplicates(list)`：參數型別是 `Collection<String>`（多型：List、Set 都能傳）。
4. `new HashSet<>(collection)`：把 12 個倒進 Set，重複的自動丟掉，剩 9 個。
5. for-each 印出 Set：順序由 HashSet 決定，不是陣列順序（今天不談 hash 怎麼算）。

實際輸出：

```text
ArrayList: [red, white, blue, green, gray, orange, tan, white, cyan, peach, gray, orange]

Nonduplicates are: 
red orange tan green gray white blue peach cyan 

TreeSet (sorted): [blue, cyan, gray, green, orange, peach, red, tan, white]
sizes: list 12, set 9
```

p.21 程式的重點：

- `Arrays.asList(colors)`：把陣列包成 `List`，裡面有重複的 `white`、`gray`、`orange`。
- `printNonDuplicates(Collection<String> collection)`：參數型別是 **`Collection`**，所以任何 List 或 Set 都能傳進來（polymorphism）。
- `new HashSet<>(collection)`：用 constructor 把整個 collection 倒進 Set，重複的自動被丟掉。12 個變 9 個。
- 「Nonduplicates」那一行的順序是 HashSet 決定的，和陣列順序不同，這是正常的。

## 9. Queue：排隊，先進先出（p.22–28）

- **Queue is a waiting line.**（老師上課的說法）Queue 就是一條排隊的隊伍，像在銀行、超市結帳排隊。p.6 和 p.22 也都這樣定義。
- 排隊的規則就是 Queue 的規則：新來的排到最後面，櫃台從最前面叫號。
- **FIFO**（first in, first out）：最早進去的最先處理。
- 兩端：**back（rear）** 進、**front** 出。
  - 從後面加入叫 **enqueue**（加入的是最新的）
  - 從前面移除叫 **dequeue**（移除的是最早的）
- 用途（p.24）：作業系統（例如等待 CPU 或印表機的工作）、模擬真實世界的排隊。

### 課堂：星巴克排隊，和 Stack 比較

老師的例子：**Queue is a waiting line**，就像在星巴克排隊，**第一個點餐的人，第一個拿到飲料走出店**。

```text
                 front                              back
 出店 ←  dequeue  [ 你 ] [ 第2位 ] [ 第3位 ] [ 第4位 ]  ←  enqueue  新來的客人
          （最早來的先走）                    （新來的排最後）
```

| 名詞 | 意思 | 星巴克 |
|---|---|---|
| `enqueue()` | **加入**：放到隊伍的**最後面（back）** | 新客人排到隊伍尾巴 |
| `dequeue()` | **拿出**：從隊伍的**最前面（front）**拿走並回傳 | 最前面的人點完、拿到飲料離開 |
| front | 下一個要被拿出的那一端 | 櫃台前的第一位 |
| back（rear） | 新元素加入的那一端 | 隊伍最後一位 |
| **FIFO** | first in, first out，先進先出 | 先來先服務 |

（Java 的 `Queue` 沒有 `enqueue` / `dequeue` 這兩個名字，對應的是 `offer` / `add` 和 `poll` / `remove`，見下一小節。）

**和 Stack 比較**：

| | Queue | Stack |
|---|---|---|
| 生活例子 | 星巴克排隊 | 一疊盤子、牌堆 |
| 加入 | `enqueue()`：加在 **back** | `push()`：加在 **top** |
| 拿出 | `dequeue()`：從 **front** 拿 | `pop()`：從 **top** 拿 |
| 只看不拿 | `getFront()`（Java：`peek()`） | `peek()` |
| 進和出 | **兩端**：後面進、前面出 | **同一端**：都在 top |
| 規則 | **FIFO**：先進先出 | **LIFO**：後進先出 |
| 同樣 Jim → Jess → Jill → Jane → Joe 進去，第一個出來的 | Jim | Joe |

```text
Queue：   進 → [Joe][Jane][Jill][Jess][Jim] → 出      Jim 先出
Stack：   進出都在上面 ↕
            [Joe]  ← top，Joe 先出
            [Jane]
            [Jill]
            [Jess]
            [Jim]
```

**課堂：Task Manager 的 processes 也在排隊（p.24 Used within operating systems）**

老師打開 Windows 的 **Task Manager（工作管理員）→ Processes（處理程序）** 解釋：電腦同時開著很多程式，每個執行中的程式就是一個 **process（行程）**。CPU 一次只能做有限的工作，所以等著用 CPU 的 process 會在 **ready queue（就緒佇列）** 裡排隊，**一個一個進入 CPU 執行**。

```text
 等待 CPU 的 process（ready queue）
 front                                         back
 [Chrome] [Word] [Java 程式] [Spotify]  ← 新的工作排到後面
    ↓ dequeue
  [ CPU ] 執行一小段時間 → 還沒做完的話 → enqueue 回隊伍最後面
```

- 這就是 queue 的 FIFO：先排的先拿到 CPU。
- 實際的作業系統更複雜：每個 process 輪流用一小段時間（round robin，時間到就回到隊伍後面），也會看優先順序（類似 priority queue，第 11 節）。這是作業系統課的 CPU scheduling（CPU 排程）。
- **和 thread 的關係**：一個 process 裡可以有好幾個 **thread（執行緒）**，真正被排進 CPU 的單位其實是 thread。同一個 process 裡的 thread 共用同一份記憶體，所以兩個 thread 同時改同一份資料時會出問題，這就是第 5 節白板 read 和 withdraw 100 的 race condition，也是 Vector 要 **synchronized** 的原因。

**下節課預告：Stack 和 recursion**

老師說 stack 下節課會和 **recursion**（遞迴，方法呼叫自己）一起講。先記住關聯：Java 執行方法時，每呼叫一次方法就把它 **push** 到 **call stack** 上，方法結束就 **pop**。遞迴一層一層呼叫下去，就是一直 push；從最深的那一層開始回傳，就是一個個 pop，所以最後呼叫的最先結束（LIFO）。

### ADT Queue 和 Java 的方法名稱不同

p.25–27 的 `enqueue`、`dequeue`、`getFront` 是課本定義的 **ADT（抽象資料型別）** 名稱，`java.util.Queue` 沒有這些方法。對照：

| ADT（p.25） | `java.util.Queue`（p.28） | 空的時候 |
|---|---|---|
| `enqueue(newEntry)` | `add(e)` / `offer(e)` | — |
| `dequeue()` | `remove()` / `poll()` | `remove` 丟 exception，`poll` 回傳 `null` |
| `getFront()` | `element()` / `peek()` | `element` 丟 exception，`peek` 回傳 `null` |
| `isEmpty()` | `isEmpty()` | — |
| `clear()` | `clear()` | — |
| — | `size()` | — |

**記法**：每個動作都有兩個版本。`add` / `remove` / `element` 失敗時**丟 exception**；`offer` / `poll` / `peek` 失敗時**回傳特殊值**（`false` 或 `null`）。

`Queue` 是 interface，不能 `new Queue<>()`。常用 `new LinkedList<>()` 或 `new ArrayDeque<>()`。

### 為什麼有 `T element()` 和 `T peek()`？（上課疑問）

**相同**：兩個都回傳 front 的元素，**都不會拿走**它。

**不同**：只差在 **queue 是空的時候**怎麼反應：

| | queue 有元素 | queue 是空的 |
|---|---|---|
| `element()` | 回傳 front | **丟 `NoSuchElementException`** |
| `peek()` | 回傳 front | **回傳 `null`** |

`remove()` / `poll()`、`add()` / `offer()` 也是同樣的分法：

| 動作 | 失敗時丟 exception | 失敗時回傳特殊值 |
|---|---|---|
| 加入 | `add(e)`（滿了丟 `IllegalStateException`） | `offer(e)`（滿了回傳 `false`） |
| 拿走 front | `remove()` | `poll()`（空的回傳 `null`） |
| 只看 front | `element()` | `peek()`（空的回傳 `null`） |

**為什麼要兩套**：

- **空 queue 算不算「出錯」，看情況**。如果程式邏輯上 queue 一定不會空（空了代表有 bug），用 `element()` / `remove()`：一出問題就丟 exception，馬上發現。
- 如果 queue 空了是**正常的**（例如星巴克沒有客人、CPU 沒有工作在等），用 `peek()` / `poll()`：回傳 `null`，用 `if` 檢查就好，不用寫 `try-catch`。
- `offer` 主要是給**有容量上限**的 queue 用的：滿了是常見情況，回傳 `false` 比丟 exception 好處理。

實測（`QueueDemo.java`，空的 queue）：

```text
empty.poll()  -> null
empty.peek()  -> null
empty.remove() -> NoSuchElementException
empty.element() -> NoSuchElementException
```

常見寫法：

```java
String next = queue.peek();
if (next != null) {          // 空的時候是 null，先檢查
    System.out.println("下一位：" + next);
}
```

注意：`peek()` 回傳 `null` 時，可能是「queue 空了」，也可能是「front 剛好存了 `null`」。所以 `ArrayDeque`、`PriorityQueue` 這些 queue 乾脆**不允許放 `null`**，放了會丟 `NullPointerException`，這樣 `null` 就一定代表空。


範例：[`QueueDemo.java`](../src/QueueDemo.java)（p.26 的例子改用 Java 方法）

```text
queue (front -> back): [Jim, Jess, Jill, Jane, Joe]
Jim is at the front of the queue.
Jim is removed from the queue.
Jess is at the front of the queue.
Jess is removed from the queue.
queue now: [Jill, Jane, Joe, Jerry]

empty.poll()  -> null
empty.peek()  -> null
empty.remove() -> NoSuchElementException
empty.element() -> NoSuchElementException
```

- p.27 的圖：(a)–(e) 依序 enqueue，(f) Jim 離開，(g) Jerry 排到最後，(h) Jess 離開。
- 和 Stack 對照：同樣的五個名字，Stack 先拿到 Joe（最後進），Queue 先拿到 Jim（最先進）。

### 課堂：enqueue 範例逐步圖解（p.26–27）

p.27 的圖（自己重畫）：

![Queue enqueue 五個名字，dequeue、enqueue Jerry、再 dequeue](assets/queue-enqueue-dequeue.svg)

p.26 的程式（課本 ADT 的方法名稱 `enqueue` / `getFront` / `dequeue`）：

```java
myQueue.enqueue("Jim");
myQueue.enqueue("Jess");
myQueue.enqueue("Jill");
myQueue.enqueue("Jane");
myQueue.enqueue("Joe");

String front = myQueue.getFront();   // returns "Jim"
System.out.println(front + " is at the front of the queue.");

front = myQueue.dequeue();           // removes and returns "Jim"
System.out.println(front + " is removed from the queue.");

myQueue.enqueue("Jerry");

front = myQueue.getFront();          // returns "Jess"
System.out.println(front + " is at the front of the queue.");

front = myQueue.dequeue();           // removes and returns "Jess"
System.out.println(front + " is removed from the queue.");
```

**結構說明：每一步 queue 裡有什麼**（左邊是 front，右邊是 back）

| 圖 | 程式 | 動作 | queue（front → back） | front | 回傳 |
|---|---|---|---|---|---|
| (a) | `enqueue("Jim")` | 排進空隊伍，Jim 同時是 front 和 back | Jim | Jim | — |
| (b) | `enqueue("Jess")` | 排到 Jim **後面** | Jim, Jess | Jim | — |
| (c) | `enqueue("Jill")` | | Jim, Jess, Jill | Jim | — |
| (d) | `enqueue("Jane")` | | Jim, Jess, Jill, Jane | Jim | — |
| (e) | `enqueue("Joe")` | 五個都排好了 | Jim, Jess, Jill, Jane, Joe | Jim | — |
| (e) | `getFront()` | **只看** front，不拿走 | 不變 | Jim | `"Jim"` |
| (f) | `dequeue()` | **拿走** front | Jess, Jill, Jane, Joe | Jess | `"Jim"` |
| (g) | `enqueue("Jerry")` | Jerry 排到**最後面** | Jess, Jill, Jane, Joe, Jerry | Jess | — |
| (g) | `getFront()` | 只看新的 front | 不變 | Jess | `"Jess"` |
| (h) | `dequeue()` | 拿走 front | Jill, Jane, Joe, Jerry | Jill | `"Jess"` |

輸出（Java 版 `QueueDemo.java` 實測）：

```text
Jim is at the front of the queue.
Jim is removed from the queue.
Jess is at the front of the queue.
Jess is removed from the queue.
```

**看圖要注意的地方**：

- **加入只在 back、拿出只在 front**：每次 `enqueue` 都排到右邊最後面，每次 `dequeue` 都從左邊最前面拿。中間的人不會插隊、也不會被抽走。
- **Jerry 雖然在 Jess 被拿走之前加入，但他排在最後**：(g) 加入 Jerry 時，Jess、Jill、Jane、Joe 都排在他前面，所以 Jerry 要等他們四個都走了才輪到。這就是 FIFO：看的是誰先**進來**，不是誰最近做了什麼。
- **`getFront` 和 `dequeue` 的差別**：和 stack 的 `peek` / `pop` 一樣，`getFront` 只看，`dequeue` 會拿走。
- **和 Stack example（第 7 節）對照**：同樣是 Jim、Jess、Jill、Jane、Joe 依序放進去，stack 第一個 `pop` 拿到 **Joe**，queue 第一個 `dequeue` 拿到 **Jim**。

**換成 `java.util.Queue`（p.28 Interface Queue）**：Java 沒有 `enqueue` / `dequeue` / `getFront`，要換成下面的方法（上一小節的對照表）：

```java
Queue<String> myQueue = new LinkedList<>();   // Queue 是 interface，不能 new Queue
myQueue.offer("Jim");                        // enqueue → offer（或 add）
String front = myQueue.peek();               // getFront → peek（或 element）
front = myQueue.poll();                      // dequeue → poll（或 remove）
```

- `Queue` 是 **interface**，要用實作它的 class 建物件，例如 `LinkedList` 或 `ArrayDeque`。這裡的 `LinkedList` 是 `java.util.LinkedList`（它同時 implements `List` 和 `Deque`，`Deque` extends `Queue`），不是課堂自己寫的那個。
- 每個動作都有兩種版本：`add` / `remove` / `element` 失敗時丟 exception；`offer` / `poll` / `peek` 失敗時回傳 `false` 或 `null`（上一小節的實測）。

## 10. Deque：兩頭都能進出（p.29–33）

- **Deque**（double ended queue），唸作 **"deck"**。
- 前面和後面都可以加入、移除、查看。
- 所以它同時能當 queue 和 stack：
  - 當 **queue**：`addToBack()` 進、`removeFront()` 出
  - 當 **stack**：`addToFront()` 進、`removeFront()` 出（同一端進出）
- p.30 的圖：stack 的 top、queue 的 front、deque 的 front 是**同一端**。

### p.30 的圖：stack、queue、deque 放在一起看（課堂）

p.30 把三種結構畫在同一個盒子上，左邊是 **Front（top）**，右邊是 **Back**：

```text
 (a) Add       s.push(item)      →┐                    ┌←  q.enqueue(item)
               d.addToFront(item)→┤ [ ][ ][ ][ ][ ][ ] ├←  d.addToBack(item)
                                Front(top)            Back

 (b) Remove    s.pop()          ←┐                    ┌→  d.removeBack()
               q.dequeue()      ←┤ [ ][ ][ ][ ][ ][ ] │
               d.removeFront()  ←┘
                                Front(top)            Back

 (c) Retrieve  s.peek()        ···┐                    ┌···  d.getBack()
               q.getFront()    ···┤ [ ][ ][ ][ ][ ][ ] │
               d.getFront()    ···┘
```

| 結構 | 從 Front（top）| 從 Back |
|---|---|---|
| Stack `s` | 加入 `push`、拿走 `pop`、看 `peek` | 不能動 |
| Queue `q` | 拿走 `dequeue`、看 `getFront` | 加入 `enqueue` |
| Deque `d` | `addToFront`、`removeFront`、`getFront` | `addToBack`、`removeBack`、`getBack` |

重點：

- **stack 的 top、queue 的 front、deque 的 front 是同一端**（圖的左邊）。
- **Deque = 兩端都能加、拿、看**，所以 stack 和 queue 能做的它都能做：
  - 當 **stack**：只用 front 端，`addToFront` + `removeFront`（同一端進出 → LIFO）。
  - 當 **queue**：`addToBack` 進、`removeFront` 出（兩端 → FIFO）。
- 名字：**d**ouble **e**nded **que**ue → deque，唸作 "deck"。

### ADT 名稱和 Java 方法對照（p.29、p.32）

| ADT | `java.util.Deque`（丟 exception） | `java.util.Deque`（回傳特殊值） |
|---|---|---|
| `addToFront(e)` | `addFirst(e)` | `offerFirst(e)` |
| `addToBack(e)` | `addLast(e)` | `offerLast(e)` |
| `removeFront()` | `removeFirst()` | `pollFirst()` |
| `removeBack()` | `removeLast()` | `pollLast()` |
| `getFront()` | `getFirst()` | `peekFirst()` |
| `getBack()` | `getLast()` | `peekLast()` |

- `Deque` extends `Queue`（p.32）。
- `ArrayDeque` 是實作 `Deque` 的 class，queue、stack、deque 的方法它都有（p.33）。Constructor：`ArrayDeque()`、`ArrayDeque(int initialCapacity)`。

### Java 有沒有現成的 Deque？用 array 或 linked list 實作（課堂）

老師問：Java 裡沒有現成的嗎？答案是 **`Deque` 只是 interface**，它規定 deque 要有哪些方法，但本身沒有實作，不能直接 `new`：

```text
NewDeque.java:2: error: Deque is abstract; cannot be instantiated
        Deque<String> d = new Deque<>();
                          ^
```

**什麼叫「沒有實作」**（上課疑問）

- **實作（implementation）** = 方法裡面真正做事的程式碼，也就是 `{ }` 裡面那一段。
- **interface 只寫「要有哪些方法」，不寫「怎麼做」**：每個方法只有名稱、參數、回傳型別，後面直接接分號，沒有 `{ }`（Week 8 interface）。

`Deque` 大概長這樣（簡化）：

```java
public interface Deque<E> extends Queue<E> {
    void addFirst(E e);      // 只說「要能加到最前面」
    void addLast(E e);       // 只說「要能加到最後面」
    E removeFirst();
    E removeLast();
    E getFirst();
    E getLast();
    // …沒有 { }，也沒有任何 field 可以存資料
}
```

`ArrayDeque` 才真的寫出怎麼做（概念示意，不是 JDK 原始碼）：

```java
public class ArrayDeque<E> implements Deque<E> {
    private Object[] elements;   // 真的有地方存資料：一個 array
    private int head, tail;      // 記住 front 和 back 在 array 的哪一格

    public void addFirst(E e) {
        // 真正的步驟：head 往前一格，把 e 放進 elements[head]，滿了就換大陣列 …
    }
    // 其他方法也都有 { } 裡的程式碼
}
```

所以：

- interface 沒有 `{ }` 裡的程式，也沒有存資料的地方，`new Deque<>()` 出來的東西什麼都做不了，Java 乾脆不讓你 new（上面的編譯錯誤）。
- 實作 class（`ArrayDeque`、`LinkedList`）把每個方法的 `{ }` 都寫好，也決定資料存在 array 還是 linked list，所以可以 new。

比喻：

| | Interface（`Deque`） | 實作 class（`ArrayDeque`、`LinkedList`） |
|---|---|---|
| 星巴克 | 菜單：列出有哪些飲料 | 咖啡師：真的會做出飲料 |
| 能不能拿來用 | 只看菜單喝不到咖啡 | 點了就做得出來 |
| 換一個 | 菜單一樣 | 換一個咖啡師，做法不同，但做出來的是同一杯 |

最後一列就是剛剛的實測：`ArrayDeque`（array）和 `LinkedList`（linked list）做法不同，但照同一份「菜單」（`Deque` 的方法）操作，結果都是 `[Jill, Jim, Jess, Jane]`。

真正存資料的是實作它的 class，內部不是 **array** 就是 **linked list**：

| class | 內部用什麼存 | 特色 |
|---|---|---|
| `ArrayDeque` | **array**（環狀使用的陣列，滿了就變大） | 頭尾操作快；不能放 `null`；一般用這個 |
| `LinkedList`（`java.util`） | **doubly linked list** | 同時也是 `List`，可以用 index；node 要多存 `prev`、`next` |

同一段 p.31 程式，換兩種實作，結果一樣（實測）：

```java
Deque<String> d1 = new ArrayDeque<>();   // array 版
Deque<String> d2 = new LinkedList<>();   // linked list 版
// 兩個都跑：addFirst(Jim)、addLast(Jess)、addFirst(Jill)、addLast(Jane)、
// getFirst → addLast(name)、removeFirst()、addFirst(removeLast())
```

```text
array-based:       [Jill, Jim, Jess, Jane]  (java.util.ArrayDeque)
linked-list-based: [Jill, Jim, Jess, Jane]  (java.util.LinkedList)
```

- 這就是 interface 的好處（Week 8、第 16 節的多型）：變數型別寫 `Deque`，右邊換成哪個實作都可以，程式其他地方不用改。
- 自己寫的話也是一樣的選擇：用 **array**（記好 front、back 的 index），或用 **linked list**（記好 `head` 和 `tail`，兩端都要操作的話每個 node 存 `prev` 和 `next`，就像今天課堂的 `Node` 再加一個 `prev`）。
- `Queue` 和 `Stack` 也是：`Queue` 是 interface，用 `ArrayDeque` 或 `LinkedList`；`Stack` 雖然是 class，但內部是 Vector（array），第 7 節說過建議改用 `ArrayDeque`。

### p.31「Output?」的答案

圖（自己畫，每一列是一步，左邊是 front，右邊是 back）：

![Deque p.31 每一步](assets/deque-steps.svg)

第 8 行 `addToFront(myDeque.removeBack())` 是**兩個動作**：括號裡的 `removeBack()` 先執行（拿走最後的 Jill），它的回傳值再當作 `addToFront` 的參數（Jill 放到最前面）。圖裡分成 8a、8b 兩列。


範例：[`DequeDemo.java`](../src/DequeDemo.java)（左邊 = front，右邊 = back）

| 步驟 | Deque 內容 |
|---|---|
| `addToFront("Jim")` | `[Jim]` |
| `addToBack("Jess")` | `[Jim, Jess]` |
| `addToFront("Jill")` | `[Jill, Jim, Jess]` |
| `addToBack("Jane")` | `[Jill, Jim, Jess, Jane]` |
| `name = getFront()` → `"Jill"` | 不變（get 只看不拿） |
| `addToBack(name)` | `[Jill, Jim, Jess, Jane, Jill]` |
| `removeFront()` | `[Jim, Jess, Jane, Jill]` |
| `addToFront(removeBack())` | 先拿走最後的 `Jill`，再放到最前面 → `[Jill, Jim, Jess, Jane]` |

**最後結果：front → back 是 Jill、Jim、Jess、Jane。**

程式實際輸出：

```text
addFirst(Jim)      [Jim]
addLast(Jess)      [Jim, Jess]
addFirst(Jill)     [Jill, Jim, Jess]
addLast(Jane)      [Jill, Jim, Jess, Jane]
getFirst() = Jill    [Jill, Jim, Jess, Jane]
addLast(name)      [Jill, Jim, Jess, Jane, Jill]
removeFirst()      [Jim, Jess, Jane, Jill]
addFirst(removeLast()) [Jill, Jim, Jess, Jane]

as a stack: push A, push B -> pop() = B
as a queue: offer A, offer B -> poll() = A
```

最後一行示範同一個 `ArrayDeque` 可以當 stack（`push` / `pop`）也可以當 queue（`offer` / `poll`）。

## 11. Priority Queue：看優先順序（p.34–36）

- 依照**優先順序**取出，不是依照進來的順序。
- 例子（p.34）：
  - **銀行**：先到先服務 → 一般 Queue
  - **醫院急診**：最嚴重的先看 → Priority Queue
- **老師上課用星巴克當例子**（細節待補：老師說的優先規則是什麼；講 Queue 時老師也用星巴克排隊當 FIFO 的例子，見第 9 節）。重點和急診一樣：取餐順序不完全照點餐順序，而是照某個優先規則。下面是我自己的對照，不是老師的原話：

  | 情境 | 規則 | 用哪一個 |
  |---|---|---|
  | 櫃台排隊點餐 | 先到先點 | Queue（FIFO） |
  | 吧台做飲料、叫號取餐 | 依優先規則出杯，不一定照點餐順序 | PriorityQueue |

  不管規則是什麼，寫法都一樣：讓 `Order implements Comparable<Order>`，把規則寫進 `compareTo`。
- 「優先」怎麼定義看應用。做法是讓物件 implement **`Comparable`**，把規則寫在 `compareTo` 裡（Week 10 的 `Comparable<T>`）。
- Java 的 `PriorityQueue`：`compareTo` 比較起來**最小**的元素優先權最高，最先被 `remove` / `poll`。
- 方法（p.36）和 `Queue` 一樣：`add`、`offer`、`remove`、`poll`、`element`、`peek`、`isEmpty`、`clear`、`size`。Constructor：`PriorityQueue()`、`PriorityQueue(int initialCapacity)`。

### 什麼是 Comparable？怎麼 implement（課堂）

p.34 說：讓物件 **Comparable**，就能把「誰比較優先」的細節藏在物件的 `compareTo` 方法裡。

**Comparable 是什麼**：Java 內建的一個 **interface**（在 `java.lang`，不用 import），裡面只有一個方法：

```java
public interface Comparable<T> {
    int compareTo(T other);   // 只有宣告，沒有實作（和上面的 Deque 一樣）
}
```

`a.compareTo(b)` 的回傳值代表 a 和 b 誰排前面：

| 回傳 | 意思 | 排序時 |
|---|---|---|
| **負數** | a 比 b 小 | a 排在 b **前面** |
| **0** | 一樣大 | 順序不重要 |
| **正數** | a 比 b 大 | a 排在 b **後面** |

`String`、`Integer` 已經 implement 了 Comparable，所以 `Collections.sort`、`PriorityQueue` 可以直接排它們（字串照字母、數字照大小）。自己寫的 class 沒有，Java 不知道怎麼比，所以要自己 implement。

**怎麼 implement（你聽到的 compliment 應該是 implement）**：兩個步驟

1. class 宣告寫 `implements Comparable<自己的型別>`。
2. 把 `compareTo` 的 `{ }` 寫出來：決定「怎樣算比較小」。

範例：[`ComparableDemo.java`](../src/ComparableDemo.java)，星巴克吧台：**做得越快的飲料越先出杯**

```java
static class Drink implements Comparable<Drink> {     // 1. implements Comparable<Drink>
    private final String name;
    private final int minutes;                         // 做這杯要幾分鐘

    Drink(String name, int minutes) { this.name = name; this.minutes = minutes; }

    @Override
    public int compareTo(Drink other) {                // 2. 寫出比較規則
        return Integer.compare(this.minutes, other.minutes);
    }
}
```

- `Integer.compare(x, y)`：x < y 回傳負數、相等回傳 0、x > y 回傳正數，剛好符合 `compareTo` 的規則。
- 也可以寫 `return this.minutes - other.minutes;`，數字小的時候結果一樣；但數字很大時相減可能 overflow，用 `Integer.compare` 比較安全。
- 想反過來（越久的越先），就把兩邊對調：`Integer.compare(other.minutes, this.minutes)`。
- `@Override`：告訴編譯器這是在實作 interface 的方法，名稱或參數寫錯會直接報錯。

實際輸出：

```text
drip.compareTo(latte)  = -1
latte.compareTo(latte) = 0
frapp.compareTo(latte) = 1

order of arrival: [Latte(4m), Frappuccino(6m), Drip(1m)]
Collections.sort: [Drip(1m), Latte(4m), Frappuccino(6m)]
Collections.max:  Frappuccino(6m)
PriorityQueue poll order: Drip(1m) Latte(4m) Frappuccino(6m)

PriorityQueue<Cup>.add -> ClassCastException (Cup is not Comparable)
```

- 點餐順序是 Latte、Frappuccino、Drip，但 `PriorityQueue` 依 `compareTo` 出杯：Drip（1 分鐘）先、Frappuccino（6 分鐘）最後。
- `Collections.sort`、`Collections.max`、`PriorityQueue`、`TreeSet`、`binarySearch` 都是呼叫 `compareTo` 來比大小。
- **沒有 implement Comparable 會怎樣**：
  - `PriorityQueue<Cup>` 編譯會過，但一 `add` 就在執行時丟 `ClassCastException`。
  - `Collections.sort(List<Cup>)` 直接編譯錯誤：`no suitable method found for sort(List<Cup>)`，因為 `sort` 宣告了 `<T extends Comparable<? super T>>`（Week 10 的 upper bound）。

和之前學的連起來：

- Week 10 的 `Circle implements Comparable<Circle>`、`findMax(<T extends Comparable<T>>)` 就是同一件事。
- 第 11 節的急診 `Patient implements Comparable<Patient>`：`level` 小的先看。
- 和「什麼叫沒有實作」一樣：`Comparable` 這個 interface 只說「要有 `compareTo`」，`Drink` 才寫出怎麼比。

### p.35 的例子（課堂：逐步圖解）

p.35 的程式（用 `java.util.PriorityQueue` 寫；`String` 的 priority 由 `compareTo` 決定 = **字母順序**，字母越前面越優先）：

```java
PriorityQueue<String> myPriorityQueue = new PriorityQueue<>();   // java.util 版本，和 PriorityQueueDemo.java 相同
myPriorityQueue.add("Jane");
myPriorityQueue.add("Jim");
myPriorityQueue.add("Jill");
String name = myPriorityQueue.remove();   // 拿走優先權最高的
myPriorityQueue.add(name);
myPriorityQueue.add("Jess");
```

![PriorityQueue p.35 每一步](assets/priority-queue-steps.svg)

圖的看法：每一列由左到右是**優先順序**（不是進來的順序）。橘色 = 優先權最高、下一個會被拿走；綠色 = 剛加進來的；紅色虛線 = 被 `remove()` 拿走的。

| 步驟 | 程式 | 裡面（依優先順序） | 優先權最高 | 回傳 |
|---|---|---|---|---|
| 1 | `add("Jane")` | Jane | Jane | |
| 2 | `add("Jim")` | Jane, Jim | Jane | |
| 3 | `add("Jill")` | Jane, **Jill**, Jim | Jane | |
| 4 | `name = remove()` | Jill, Jim | Jill | **`"Jane"`** |
| 5 | `add(name)` | **Jane**, Jill, Jim | Jane | |
| 6 | `add("Jess")` | Jane, **Jess**, Jill, Jim | Jane | |

接下來一個個 `remove()` 的順序：**Jane、Jess、Jill、Jim**。

看圖重點：

- **新元素不是排到最後面**：第 3 步 Jill 最晚到，卻插在 Jim 前面；第 6 步 Jess 插在 Jane 和 Jill 中間。位置只看 `compareTo`。
- **`remove()` 永遠拿優先權最高的**：第 4 步拿走 Jane，因為 "Jane" 字母最小（`"Jane".compareTo("Jill") < 0`：第 2 個字母 a < i）。
- **Jane 被拿走再放回去，又回到最前面**：優先權跟「什麼時候進來」無關，所以放回去還是第一個。
- 和其他範例比（同一組名字）：

  | 結構 | 規則 | 下一個被拿走的 |
  |---|---|---|
  | Stack（第 7 節） | LIFO，最後進來的 | 最上面那個 |
  | Queue（第 9 節） | FIFO，最早進來的 | 排最前面那個 |
  | PriorityQueue | `compareTo` 最小的 | 字母最前面的（Jane） |

- 換成自己的 class 時，「誰優先」就寫在 `compareTo` 裡，例如上面的星巴克 `Drink`（做得快的先出杯）、下面的急診 `Patient`（`level` 小的先看）。
- p.36 的方法和 `Queue` 一樣：`add`／`offer` 加入、`remove`／`poll` 拿走最高優先、`element`／`peek` 只看不拿、`isEmpty`、`clear`、`size`。

範例：[`PriorityQueueDemo.java`](../src/PriorityQueueDemo.java)

```text
remove() returned Jane
println: [Jane, Jess, Jill, Jim]
poll() one by one: Jane Jess Jill Jim

add 5 1 4 2 3, println: [1, 2, 4, 5, 3]
poll() one by one: 1 2 3 4 5

ER treats: Bob(1) Cid(2) Amy(3)
```

- **陷阱**：`println(priorityQueue)` 印的是內部存放順序，**不一定是排好的**。名字那組剛好看起來有排序，數字那組印出 `[1, 2, 4, 5, 3]` 就沒有。要看真正的優先順序，必須一個個 `poll()`。
- 急診例子：`Patient implements Comparable<Patient>`，`compareTo` 比 `level`（1 最緊急）。Amy 最早到，但最後才看。

## 12. 總整理：什麼情況用哪一個

| 需求 | 用 | 例子 |
|---|---|---|
| 有順序、可以重複、用 index 拿 | `ArrayList` | 手上的牌、播放清單 |
| 常在頭尾加入或移除 | `LinkedList` / `ArrayDeque` | — |
| 不能重複，順序不重要 | `HashSet` | 球隊名單 |
| 不能重複，要排好序 | `TreeSet` | 排好序的歌曲庫 |
| 用 key 找 value（今天不討論） | `HashMap` / `TreeMap` | 背號 → 球員 |
| 後進先出 | `Stack` / `ArrayDeque` | 牌堆、上一頁 |
| 先進先出 | `Queue`（`LinkedList` / `ArrayDeque`） | 排隊、接下來播放 |
| 兩端都要操作 | `ArrayDeque` | — |
| 依重要程度處理 | `PriorityQueue` | 急診 |

宣告時，變數型別用 **interface**、物件用 **class**：

```java
List<String> hand = new ArrayList<>();
Set<String> roster = new HashSet<>();
Queue<String> line = new LinkedList<>();
Deque<String> deck = new ArrayDeque<>();
Map<Integer, String> jerseys = new TreeMap<>();
```

這樣之後想把 `ArrayList` 換成 `LinkedList`，只要改右邊。

## 13. 講義語法更正

| 頁 | 講義寫法 | 正確 |
|---|---|---|
| p.4 | Resuability | Reusability |
| p.5 | 圖中 Queue 下面沒有 Deque | `Deque` extends `Queue`（p.32 有寫） |
| p.7 | `conatins`、`ContainsAll` | `contains`、`containsAll`（Java 區分大小寫） |
| p.11 | `Vector(Collection(<? extends E> c)` | `Vector(Collection<? extends E> c)` |
| p.16 | LinkedList implements the Collection interface | 更精確地說是 implements `List` 和 `Deque`（兩者都是 `Collection` 的子介面） |
| p.17 | `boolean push()`、`boolean peek()`、`boolean push(object o)` | `E push(E item)`、`E pop()`、`E peek()`、`boolean empty()`、`int search(Object o)` |
| p.21 | 只有 constructor 和一個方法 | 要加 `public static void main` 和 `new SetTest();` 才能執行；講義還用了 `String colors[]` 這種 C 風格的陣列宣告，Java 慣例寫 `String[] colors` |
| p.25–27、29–31 | `enqueue`、`dequeue`、`getFront`、`addToFront`… | 課本的 ADT 名稱，`java.util` 裡沒有；Java 方法對照見第 9、10 節 |
| p.32 | `Public T peekLast()` | `public`（小寫） |

## 14. 常見錯誤

1. **`Collection` 和 `Collections` 搞混**：沒有 s 是 interface，有 s 是放 static 方法的工具 class。
2. **`new List<>()` 或 `new Queue<>()`**：interface 不能 new，要 new 實作 class。
3. **以為 Map 是 Collection**：Map 是另一棵樹，用 `put` / `get`。
4. **`List<int>`**：只能放 reference type，要寫 `List<Integer>`（Week 10）。
5. **依賴 HashSet 的印出順序**：順序不保證，要排序用 `TreeSet`。
6. **`peek` 和 `pop` / `poll` 搞混**：`peek` 只看不拿。
7. **在空 queue 上用 `remove()` / `element()`**：會丟 `NoSuchElementException`；不確定是否為空就用 `poll()` / `peek()`，再檢查 `null`。
8. **用 `println` 看 PriorityQueue 的順序**：印出來的不一定排好，要一個個 `poll()`。
9. **對沒排序的 List 用 `binarySearch`**：要先 `Collections.sort`。
10. **以為 `sort` 會照撲克牌大小排 `String` 的牌**：`String` 照字母排，`"10"` 會在 `"2"` 前面。

## 15. 檢查清單

- [ ] 能用 p.3 的三個例子（牌、歌、球隊）說明 List、Set 的差別：Lists allow duplicate elements, while sets don't
- [ ] 能解釋為什麼 collection 存的是 <ins>references</ins>，以及這和 autoboxing 的關係
- [ ] 能說明 generic 的「any kind of data」：任何 reference type 都可以，但一個 collection 只裝一種
- [ ] 能用 waiting line 解釋 Queue 的 back 進、front 出
- [ ] 能說出 Stack is last in, first out，並和 Queue 的 FIFO 對照
- [ ] 能說明 `Collections.sort(list)` 為什麼用 class 名稱呼叫（static 屬於 class），以及為什麼 list 要當 parameter 傳進去
- [ ] 能用星巴克或急診說明 Queue 和 PriorityQueue 的差別
- [ ] 能說明 iterator 的 `hasNext()`、`next()`、`remove()`，為什麼 Set 要用 iterator 走訪，以及 for-each 和 iterator 的關係
- [ ] 知道邊走邊刪要用 `iterator.remove()`，否則會 `ConcurrentModificationException`
- [ ] 知道 Stack 的 iterator 是底部 → 頂端，和 `pop` 的順序相反
- [ ] 能說出 Collection framework 的三個好處
- [ ] 能畫出 Collection 和 Map 兩棵樹，並說明 Map 為什麼沒有 `add`（Map 今天不討論，知道它是另一棵樹就好）
- [ ] 分得清 `Collection`（interface）和 `Collections`（class）
- [ ] 能說出 `retainAll` 和 `removeAll` 的差別
- [ ] 知道 Vector 和 ArrayList 的主要差別（synchronized），以及預設 capacity 10、變兩倍
- [ ] 能畫出白板上陣列變大的四步（滿了 → 建兩倍新陣列 → 複製 → 變數改指向新陣列），並寫出 `A = Arrays.copyOf(A, A.length * 2);`
- [ ] 能解釋 node 的 data / link 兩部分，以及 successor、predecessor
- [ ] 知道 Java 的 LinkedList 是 doubly linked
- [ ] 能寫出 p.18 Stack 和 p.26 Queue 的輸出，並說出 LIFO / FIFO
- [ ] 知道 HashSet 和 TreeSet 的差別（不用會 hash 的數學）
- [ ] 能對照 Queue 的 `add`/`offer`、`remove`/`poll`、`element`/`peek` 失敗時的行為
- [ ] 能一步步算出 p.31 Deque 的答案：Jill、Jim、Jess、Jane
- [ ] 能算出 p.35 的 `remove()` 回傳 `"Jane"`，並說明 priority 由 `compareTo` 決定

## 16. 本週複習：多型 vs 泛型

這週的 collection 同時用到 Week 6–8 的**多型**和 Week 10 的**泛型**。兩者都是「一份程式碼處理多種型別」，差別在**怎麼做到**：

| | 多型（polymorphism） | 泛型（generics） |
|---|---|---|
| 核心想法 | 一個父型別的變數，可以指向不同子類別的物件 | 把型別當成參數 `<E>`，使用時才決定 |
| 靠什麼 | 繼承、interface、overriding | type parameter（Week 10） |
| 型別之間的關係 | 必須有關係（同一個父類別或 interface） | 不需要有關係，`String`、`Integer`、`Student` 都可以 |
| 何時決定行為 | **執行時**（late binding，看實際物件呼叫哪個方法） | **編譯時**（檢查型別，之後 erasure） |
| 例子 | `List<String> x = new ArrayList<>();` 之後換成 `new LinkedList<>()` 也行 | `List<String>`、`List<Integer>` 用同一份 `List` 程式 |

**一句話分辨：**

- 多型回答的是「**這是哪一種物件**」：`ArrayList` 還是 `LinkedList`？呼叫 `add` 時，執行的是各自的版本。
- 泛型回答的是「**裡面裝什麼型別**」：`String` 還是 `Integer`？編譯器保證你不會放錯。

**`Collections.sort(List<T> list)` 兩個都用到了：**

- 參數是 `List` 這個 interface，所以 `ArrayList`、`LinkedList` 都能傳進去，這是**多型**（第 4 節 p.8 的 *polymorphically*）。
- `<T>` 讓同一個方法能排 `String` 也能排 `Integer`，這是**泛型**。

和本週其他內容的連結：

- 第 3 節「Generic = 任何一種資料？」：泛型的「任何型別」限 reference type，而且一個 collection 只裝一種。
- 第 8 節 SetTest 的 `printNonDuplicates(Collection<String> collection)`：參數型別是 `Collection` interface（多型），`<String>` 指定裡面裝什麼（泛型）。
- 第 11 節 PriorityQueue：`Patient implements Comparable<Patient>`。`implements` 是多型那一側，`<Patient>` 是泛型那一側。
- 補充：`Collections.sort` 完整的宣告是 `<T extends Comparable<? super T>> void sort(List<T> list)`。`T extends Comparable` 就是 Week 10 的 upper bound，所以只有能比大小的型別才能排序。

檢查：

- [ ] 能用「哪一種物件」和「裝什麼型別」分辨多型和泛型
- [ ] 知道多型在執行時決定（late binding），泛型在編譯時檢查（之後 erasure）
- [ ] 能說出 `Collections.sort(List<T> list)` 哪裡是多型、哪裡是泛型

## 17. 課堂範例：CollectionsExample.java

老師的課堂範例（第一部分），對應第 4 節 `Collections` class（p.8）。repo 裡的版本拿掉了 `package week11;`，其餘照課堂原樣：[`CollectionsExample.java`](../src/CollectionsExample.java)。

```java
Integer ar1[] = {1,2,3,3,3,5,5,5};
String ar2[] = {"John", "Adam", "Abrham", "Lincoln", "Barak", "Obama", "Mohammad", "Ali"};
List<Integer> in = Arrays.asList(ar1);
List<String> in2 = Arrays.asList(ar2);

System.out.println(in);
System.out.println(in2);
Collections.sort(in2);
System.out.println(in2);
```

輸出：

```text
[1, 2, 3, 3, 3, 5, 5, 5]
[John, Adam, Abrham, Lincoln, Barak, Obama, Mohammad, Ali]
[Abrham, Adam, Ali, Barak, John, Lincoln, Mohammad, Obama]
```

### 老師說的是 Collections（不是 connections）

這個範例的 class 叫 `CollectionsExample`，用的是 `Collections.sort(...)`，所以聽到的應該是 **Collections**（有 s）：放 static 方法的工具 class（第 4 節）。老師很可能在強調它和 **Collection**（沒有 s，interface）的差別：

| | `Collection` | `Collections` |
|---|---|---|
| 是什麼 | interface（List、Set、Queue 的父介面） | class，裡面全是 static 方法 |
| 怎麼用 | `Collection<String> c = new ArrayList<>();` | `Collections.sort(list);` |
| 這個範例 | 沒有直接出現 | `Collections.sort(in2)` |

### 逐行重點

1. **`Integer ar1[]` 不是 `int[]`**：collection 只能放 <ins>references</ins>（第 0 節）。如果寫 `int[]`，`Arrays.asList` 不會得到 5 個數字的 list，而是一個只有 1 個元素（整個陣列）的 `List<int[]>`。實測 `Arrays.asList(new int[]{1,2,3}).size()` 是 `1`。
2. **`Arrays.asList(...)`**：`Arrays` 的 static method，把陣列包成 `List`（又是「static、class、parameter」的模式）。
3. **`[1, 2, 3, 3, 3, 5, 5, 5]`**：List 保留重複的 3 和 5，就是 *Lists allow duplicate elements, while sets don't.* 放進 `HashSet` 的話只剩 `1, 2, 3, 5`。
4. **`Collections.sort(in2)`**：`String` 照字母順序排，所以 `Abrham` < `Adam` < `Ali`（第二個字母 b < d < l）。
5. **println 直接印 List**：List 有改寫 `toString()`，所以印出 `[...]`；印陣列要用 `Arrays.toString(ar2)`。

### 課堂上的兩個疑問

**為什麼要兩個陣列？** `ar1` 放數字（`Integer`），`ar2` 放名字（`String`）。一個 generic collection 只裝一種型別（第 3 節），所以數字和名字分成兩個陣列，各自轉成 `List<Integer>` 和 `List<String>`。

**List 會自己分配空間嗎？** `ArrayList`、`Vector` 會：滿了就建更大的新陣列再複製過去（第 5 節白板 `Arrays.copyOf`）。但 `Arrays.asList` 做出來的 list **不會**，它就是原本那個陣列，長度固定，所以不能 `add`（見下面和第三部分）。

### `Arrays.asList` 的兩個陷阱（補充，自己測的）

- **排序 list 會改到原本的陣列**：`Arrays.asList` 回傳的 list 背後就是 `ar2` 這個陣列。`Collections.sort(in2)` 之後印 `Arrays.toString(ar2)`，得到的也是排好的 `[Abrham, Adam, Ali, Barak, John, Lincoln, Mohammad, Obama]`。
- **長度固定，不能 add / remove**：`in2.add("X")` 會丟 `UnsupportedOperationException`。`sort` 可以，是因為它只是換位置，沒有改長度。想要能增減，就複製一份：`new ArrayList<>(Arrays.asList(ar2))`。

### Random 和 shuffle 的關係（老師提到，後續程式待補）

- `Collections.shuffle(list)`：把 list 隨機打亂，內部用一個 `java.util.Random` 產生亂數，所以每次跑結果都不同。
- `Collections.shuffle(list, new Random(seed))`：自己給一個 `Random`。同樣的 seed、同樣的起始 list，打亂的結果就一樣，方便測試和重現。第 0 節洗牌用的 `new Random(6200)` 就是這個。
- 實測：`[1, 2, 3, 4, 5]` 用 `shuffle` 跑兩次，得到 `[2, 3, 1, 5, 4]` 和 `[1, 3, 2, 5, 4]`（每次不同）；用 `new Random(42)` 從同一個起始 list 打亂，跑兩次都是 `[2, 3, 4, 5, 1]`。

### 第二部分：shuffle、max、frequency、binarySearch

老師接著加的幾行（`in` = `[1, 2, 3, 3, 3, 5, 5, 5]`，已經排好序，共 8 個）。repo 裡是**課堂版本**：

```java
Collections.shuffle(in2);
System.out.println(in2);
System.out.println(Collections.max(in));
System.out.println(Collections.frequency(in,5));
System.out.println(Collections.binarySearch(in, 9));
System.out.println(Collections.binarySearch(in, 2));
```

實際輸出（第一行是亂數，每次不同）：

```text
[Lincoln, Abrham, Barak, Obama, John, Adam, Ali, Mohammad]
5
3
-9
1
```

**課堂版本是怎麼來的**：上課抄下來的程式是 `max(in2)`，最後兩行都是 `binarySearch(in, 9)`，照抄跑出來是 `Obama`、`3`、`-9`、`-9`。但課堂 console 顯示的是 `5`、`3`、`-9`、`1`，所以從輸出反推改了兩行：

| 抄下來的 | 課堂版本 | 輸出 |
|---|---|---|
| `Collections.max(in2)` | `Collections.max(in)` | `Obama` → `5` |
| 第二個 `Collections.binarySearch(in, 9)` | `Collections.binarySearch(in, 2)` | `-9` → `1` |

逐行說明：

| 程式 | 結果 | 為什麼 |
|---|---|---|
| `shuffle(in2)` | 隨機順序 | 內部用 `Random` 打亂（見上一小節） |
| `max(in2)` | `Obama` | `String` 照字母比，`O` 最後面 |
| `max(in)` | `5` | 數字最大 |
| `frequency(in, 5)` | `3` | `5` 出現 3 次 |
| `binarySearch(in, 9)` | `-9` | 找不到，見下面 |
| `binarySearch(in, 2)` | `1` | 找到了，`2` 在 index 1 |

### binarySearch 的回傳值：找到回傳 index，找不到回傳負數

**規則**：

- **找到**：回傳那個元素的 **index**（從 0 開始）。
- **找不到**：回傳 **`-(insertion point) - 1`**。insertion point = 如果要把它插進去、還保持排序，應該放在哪個 index。

**為什麼 `binarySearch(in, 2)` 是 1**：`in` 的 index 0 是 `1`，index 1 是 `2`，找到了就回傳 index `1`。

用 binary search 的步驟走一次（每次看中間那格，比它大往右、比它小往左）：

| 範圍 | 中間 index | 中間的值 | 比較 |
|---|---|---|---|
| 0–7 | 3 | 3 | 2 < 3，往左 |
| 0–2 | 1 | 2 | 相等，回傳 **1** |

**為什麼 `binarySearch(in, 9)` 是 -9**：

| 範圍 | 中間 index | 中間的值 | 比較 |
|---|---|---|---|
| 0–7 | 3 | 3 | 9 > 3，往右 |
| 4–7 | 5 | 5 | 9 > 5，往右 |
| 6–7 | 6 | 5 | 9 > 5，往右 |
| 7–7 | 7 | 5 | 9 > 5，往右 |
| 8–7 | — | — | 範圍空了，找不到 |

9 比所有元素都大，要插的話放在最後面，也就是 index **8**（insertion point = 8）。回傳 `-(8) - 1 = -9`。

**為什麼要再減 1**：如果只回傳 `-(insertion point)`，insertion point 是 0 的時候會回傳 `0`，就分不清是「找到了，在 index 0」還是「找不到，應該插在 index 0」。多減 1 之後，**找不到一定是負數**，看正負就知道有沒有找到。反過來，`-(回傳值) - 1` 就能算回 insertion point。

更多實測（`in` = `[1, 2, 3, 3, 3, 5, 5, 5]`）：

```text
binarySearch(in, 9) = -9  insertion point 8
binarySearch(in, 2) = 1
binarySearch(in, 1) = 0
binarySearch(in, 3) = 3
binarySearch(in, 5) = 5
binarySearch(in, 0) = -1  insertion point 0
binarySearch(in, 4) = -6  insertion point 5
```

- `0` 比全部都小，insertion point 0 → `-1`。這就是「多減 1」的例子：沒減的話會是 `0`。
- `4` 應該插在 3 和 5 中間（index 5）→ `-6`。
- **有重複時不保證回傳哪一個**：`5` 在 index 5、6、7 都有，這次回傳 `5`；`3` 回傳 `3`，不一定是第一個出現的位置。

**使用前提**：list 必須**已經排好序**（`in` 本來就是排好的）。`in2` 剛被 `shuffle` 打亂，對它用 `binarySearch` 結果不可靠，要先 `Collections.sort(in2)`。

### 第三部分：`in.add(...)` 與 autoboxing（p.9）

老師接著講 `in.add` 和 p.9 的 autoboxing（課堂程式待補，以下是自己測的）。

**Autoboxing（p.9）**：List 只存 <ins>references</ins>，不能存 `int`。所以寫 `list.add(7)` 時，編譯器自動把 `int` 的 `7` 包成 `Integer` 物件（等於 `Integer.valueOf(7)`），這叫 **autoboxing**。反過來，`int x = list.get(8);` 會自動把 `Integer` 拆回 `int`，叫 **unboxing**。

**但是 `in.add(7)` 會出錯**：`in` 是 `Arrays.asList(ar1)` 做出來的，長度固定（上面「`Arrays.asList` 的兩個陷阱」）。autoboxing 沒問題，編譯也會過，但**執行時**丟 exception：

```java
List<Integer> in = Arrays.asList(ar1);
in.add(7);                                // 執行時 UnsupportedOperationException

List<Integer> copy = new ArrayList<>(in); // 複製一份真正的 ArrayList
copy.add(7);                              // OK：7 autoboxing 成 Integer
int x = copy.get(8);                      // unboxing：Integer -> int

in.set(0, 100);                           // 可以：只換值，不改長度；ar1[0] 也跟著變
```

實際輸出：

```text
in.add(7) -> java.lang.UnsupportedOperationException
copy.add(7): [1, 2, 3, 3, 3, 5, 5, 5, 7]
int x = copy.get(8) -> 7
in.set(0,100): [100, 2, 3, 3, 3, 5, 5, 5], ar1[0] = 100
```

重點：

- 這是 **run time** 錯誤，不是 compile time：`in` 的型別是 `List<Integer>`，`List` 有 `add` 方法，所以編譯器不會擋。實際物件是 `Arrays.asList` 回傳的固定長度 list，它的 `add` 直接丟 exception（又是多型：執行時看實際物件）。
- `set` 可以、`add` / `remove` 不行：差別在會不會改變長度。
- `set` 改的是背後的陣列，所以 `ar1[0]` 也變成 100。
- 和範例開頭的 `Integer ar1[]` 是同一件事：陣列宣告成 `Integer[]`，元素才是物件，`Arrays.asList` 才會得到 `List<Integer>`。

## 18. 課堂即時紀錄（2026-11-24）

上課時依順序記下老師講的內容和自己的疑問，詳細說明連到前面各節。之後的內容會繼續往下加。

### 1. 開場：今天的範圍

- 今天討論 **Set、List、Queue**；**不討論 Map（hashing）**，也不談 hash 的數學。
- p.3 的三個例子（手上的牌、電腦裡的歌、球隊隊員），下一行的 <ins>references</ins> 畫線：collection 放的是物件的 reference。→ 第 0 節
- 重點句：*Lists allow duplicate elements, while sets don't.* → 第 3 節
- *Queue is a waiting line.* → 第 9 節
- *Stack is last in, first out.* → 第 7 節
- Generic = 任何一種資料？→ 任何 reference type 都可以，但一個 collection 只裝一種。→ 第 3 節

### 2. Collection 的方法與工具 class

- 老師問到 **iterator**：`hasNext()`、`next()`、`remove()`；Set 沒有 index 所以要靠 iterator；for-each 背後就是 iterator。→ 第 3 節
- **static 與 class、parameter**：`Collections.sort(list)` 用 class 名稱呼叫，list 從 parameter 傳進去。→ 第 4 節
- Priority queue 用**星巴克**當例子（優先規則待補）。→ 第 11 節

### 3. 白板：陣列怎麼變大

- 長度 5 的陣列 A 滿了 → 建長度 10 的 B → 一格格複製 → A 改指向 B。
- `Arrays.copyOf(A, A.length * 2);`，`Arrays` 下面畫線：static method，用 class 名稱呼叫。→ 第 5 節

### 4. 課堂範例 CollectionsExample.java

- 第一部分：`Arrays.asList` 把 `Integer[]` 和 `String[]` 轉成 List，`Collections.sort` 照字母排名字。老師說的是 **Collections**（不是 connections）。→ 第 17 節
- 老師提到 **Random 和 shuffle 有關**：`shuffle` 內部用 `Random`；給固定 seed 結果就固定。→ 第 17 節
- 第二部分：`shuffle`、`max`、`frequency`、`binarySearch`，console 是 `5`、`3`、`-9`、`1`。→ 第 17 節

**老師解釋 binarySearch 的 1 和負數（講得有點快，整理如下）**：

- 找到 → 回傳 index。`binarySearch(in, 2)`：`2` 在 index 1 → `1`。
- 找不到 → 回傳 `-(insertion point) - 1`。`binarySearch(in, 9)`：9 比全部都大，應該插在 index 8 → `-8 - 1 = -9`。
- 多減 1 是為了讓「找不到」一定是負數，不會和「找到了，在 index 0」混在一起。
- 前提：list 要先排好序。

### 5. `in.add` 與 autoboxing（p.9）

- `list.add(7)`：`int` 自動包成 `Integer`（autoboxing）；`int x = list.get(i)` 自動拆回（unboxing）。
- `in` 是 `Arrays.asList` 做出來的，長度固定：`in.add(7)` 編譯會過，執行時丟 `UnsupportedOperationException`。要能加就 `new ArrayList<>(in)`。→ 第 17 節第三部分

**自己的疑問與解答**：

- **List 會自己彈性分配空間嗎？** `ArrayList`、`Vector` 會（滿了就建新陣列再複製，第 3 點的白板）。`Arrays.asList` 做出來的不會，所以 `in.add` 失敗。
- **為什麼需要 2 個 array？** `ar1` 放數字、`ar2` 放名字。一個 collection 只裝一種型別，所以分開，各自變成 `List<Integer>` 和 `List<String>`。（白板上的 A、B 是另一回事：B 是變大用的新陣列。）

### 6. Vector 與 synchronized（p.10）

老師的說法：Vector 存了 data 以後，希望**另一個輸入不能（同時）修改它**。

白板：一個 box（共用的資料，例如餘額 100），左邊箭頭 **read**，右邊箭頭 **withdraw 100**，box 裡的 100 變成 0。

- 兩個 **thread** 同時用同一份資料：左邊剛讀到 100，右邊就改成 0，左邊還以為有 100。兩邊都要領 100 的話，兩邊都讀到 100、都覺得夠，就領了兩次。
- 這叫 **race condition**（聽到的 read problem 可能是 race problem）。
- **synchronized**（聽到的 syschomize）：一次只讓一個 thread 進去，其他的排隊等。Vector 的方法都是 synchronized，所以多個 thread 共用時安全，但比 ArrayList 慢。
- 實測 [`SyncDemo.java`](../src/SyncDemo.java)：沒 synchronized 時兩個人都領到 100；有 synchronized 時第二個人領不到。兩個 thread 各 add 100,000 次，ArrayList 只剩 12–18 萬個，Vector 剛好 200000。→ 第 5 節

### 7. Linked list：用點名比喻（p.12–16）

- 老師用點名解釋 linked list：整間教室每個人記住**前一位**的名字（pointer / reference），再把自己的名字傳給**下一個人**。
- 每位同學 = node，名字 = data，前一位 = previous link，下一位 = next link；第一位前面是 `null`，最後一位後面是 `null`。前後都記就是 doubly linked list（Java 的 `LinkedList`）。
- 和陣列比：不能直接跳到第 n 個（要一個傳一個）；插入只要改兩個人記的名字，其他人不用動。→ 第 6 節「課堂比喻」

### 8. LinkedList：node 是切成兩半的 box（p.12–13）

- 老師畫一個 box 切成兩半：一半 **data**，一半 **link to the next node**。這個 box 就是 **node**（聽到的 nord）。
- 講到 *random order* / *sequential*：資料在邏輯上是 sequential order（一個接一個），但 node 在記憶體裡的位置是隨意、不連續的，所以拿第 n 個只能 sequential access（順著 link 走），不像陣列可以 random access 直接跳。→ 第 6 節「白板：node 是切成兩半的 box」
- **疑問：generic 是什麼？**（p.15 的 `Node` 裡 `private T data;` 的 `T`）把型別當成參數：寫 class 時用 `T` 代表某種型別，使用時才決定，例如 `Node<String>` 存名字、`Node<Integer>` 存數字。只能用 reference type，型別在編譯時檢查。→ 第 6 節「Generic 是什麼」、第 3 節（p.6）

### 9. LinkedList 怎麼連接：head 和 next（p.14 Terminology）

- **head node = header**：第一個 node。list 只記住 `head`，後面靠每個 node 的 `next` 一個接一個，最後一個的 `next` 是 `null`。
- **白板：heap**：老師畫了 heap，每個 node 的位置各自不同、不一定相鄰，所以要存它們的位置（reference）。每個 node 是用 `new` 建在 heap 上的物件；`head` 存第一個 node 的位置，每個 `next` 存下一個的位置。「連接」就是 `a.next = b;`。
- `java.util.LinkedList` 存 `first`、`last`、`size`，每個 node 有 `item`、`next`、`prev`（doubly linked）。
- 自己寫的單向版 [`MyLinkedList.java`](../src/MyLinkedList.java)：`addFirst`、`addLast`、插入、`get(i)` 各改哪些 link。→ 第 6 節「Terminology（p.14）」和「從 head 開始怎麼接下去」

### 10. 課堂示範：自己寫 Node 和 LinkedList

老師現場示範兩個 class。第一個（`Node`）課堂版本比較長，只抄到骨架，以下依講義 p.13–15 補齊；第二個（`LinkedList`）的 constructor 和 `add` 是課堂版本（修正了抄寫時的筆誤）。

第一個 class：[`Node.java`](../src/Node.java)，一個 node = data + link。p.15 列了 constructors 和 `getData`、`setData`、`getNextNode`、`setNextNode`，所以課堂版本比較長，應該就是多了這些。老師的程式用的是 `setNext`，所以這裡的名稱照課堂改成 `getNext` / `setNext`：

```java
public class Node<T> {
    public T data;          // data portion
    public Node<T> next;    // link portion：下一個 node 的 reference（null = 最後一個）

    public Node(T data) { this(data, null); }
    public Node(T data, Node<T> next) { this.data = data; this.next = next; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
    public Node<T> getNext() { return next; }
    public void setNext(Node<T> next) { this.next = next; }
}
```

**老師問：linked list 有幾個 operation？**（你聽到的 operator 應該是 **operation**，也就是 list 要提供哪些方法）

基本的四類：

| 類別 | 方法 | 做什麼 |
|---|---|---|
| 新增 insert / add | `addFirst`、`add`（加在最後）、加在指定位置 | 改 `head` 或前一個 node 的 `next` |
| 刪除 delete / remove | 刪第一個、刪最後一個、刪指定的值 | 讓前一個的 `next` 跳過它 |
| 搜尋 search | `contains`、`get(i)` | 從 `head` 一個個比對 |
| 走訪 traverse | `print`、`size` | 從 `head` 走到 `null` |

另外常見的輔助方法：`isEmpty()`（`head == null`）、`clear()`（`head = null`）。

p.15 的標題是「A Linked Implementation of the **ADT Bag**」。如果老師問的是 Bag 的 operations，課本的 Bag ADT 一般列這幾個：`getCurrentSize`、`isEmpty`、`add`、`remove()`、`remove(anEntry)`、`clear`、`getFrequencyOf`、`contains`、`toArray`（共 9 個，`remove` 有兩個版本）。老師講的數字如果不同，以課堂為準。

第二個 class：[`LinkedList.java`](../src/LinkedList.java)，課堂版本

```java
public class LinkedList<T> {
    public Node<T> head;

    public LinkedList() { head = null; }

    public void add(T data) {
        Node<T> newNode = new Node<>(data);

        if (head == null) head = newNode;
        else {
            newNode.setNext(head);
            head = newNode;
        }
    }
}
```

抄寫時的筆誤（照抄會有 3 個編譯錯誤，實測）：

| 抄到的 | 正確 | 照抄的編譯錯誤 |
|---|---|---|
| `if (head = null)` | `if (head == null)` | `incompatible types: Node<T> cannot be converted to boolean`：`=` 是指定，`==` 才是比較 |
| `newNode.setNode(head)` | `newNode.setNext(head)` | `cannot find symbol`：`Node` 的方法叫 `setNext` |
| `head = NewNode` | `head = newNode` | `cannot find symbol`：Java 大小寫有別 |

讀這段程式：

- **constructor**：`head = null`，一開始是空 list。（不寫也一樣，reference 型別的 field 預設就是 `null`，寫出來比較清楚。）
- **`add` 是加在最前面**：每個新 node 都變成新的 `head`。所以依序 `add("Amy")`、`add("Ben")`、`add("Cara")`，印出來是 **`Cara -> Ben -> Amy`**，和加入順序相反（很像 stack 的 push）。
- **兩個分支**：
  - list 是空的：新 node 直接當 `head`。
  - 不是空的：先 `newNode.setNext(head)` 接上舊的第一個，再 `head = newNode`（順序見下面）。
- 補充：其實 `else` 那兩行在空 list 時也成立（`setNext(null)` 後 `head = newNode`），所以 `if` 分支可以省略；老師分開寫是為了把「空 list」這個情況講清楚。
- repo 裡的版本另外加了 `addLast`（加在最後面，要從 `head` 走到 `next == null`）、`remove`、`size`、`print`，不是課堂內容，給練習用。

**加入新 element：執行順序很重要（老師特別強調）**

在最前面加一個新 node，步驟是：

1. 先把新 node 的 `next` 接到原本的第一個 node（`head` 現在指的那個）。
2. 再讓 `head` 指向新 node。

```java
newNode.setNext(head);   // 1. 新 node → 舊的第一個
head = newNode;          // 2. head → 新 node
```

```text
開始：   head → [Amy] → [Ben] → null
步驟 1： [New] ─┐
         head → [Amy] → [Ben] → null      （New 和 head 都指向 Amy）
步驟 2： head → [New] → [Amy] → [Ben] → null
```

**順序反過來會怎樣**：

```java
head = newNode;          // head 先移走：已經沒有任何 reference 指向 Amy
newNode.setNext(head);   // head 現在就是 newNode，所以 newNode 指向自己
```

- 第一行執行完，原本的 Amy、Ben 沒有任何變數或 node 指向它們，程式再也找不到，之後會被 **garbage collector（GC）** 回收。資料就這樣弄丟了。
- 第二行的 `head` 已經是 `newNode`，所以 `newNode.next` 指向自己，變成一個繞圈的 list，走訪時會停不下來。

實測（`LinkedListTest.java`，最多印 6 個 node）：

```text
right order: New -> Amy -> Ben -> null
wrong order: New -> New -> New -> New -> New -> New -> ...
```

原則：**改 link 時，先接上新的，再拆掉舊的。** 只要舊的資料還有 reference 指著，就不會被 GC 回收。插在中間時也一樣：先 `newNode.setNext(prev.getNext())`，再 `prev.setNext(newNode)`。

測試：[`LinkedListTest.java`](../src/LinkedListTest.java)，實際輸出：

```text
add Amy, Ben, Cara:     Cara -> Ben -> Amy -> null
addLast Zoe:            Cara -> Ben -> Amy -> Zoe -> null
remove Ben: true
Cara -> Amy -> Zoe -> null
size = 3, head = Cara
right order: New -> Amy -> Ben -> null
wrong order: New -> New -> New -> New -> New -> New -> ...
20 -> 10 -> null
```

重點：

- `Node<T>` 和 `LinkedList<T>` 都是 generic class：同一份程式可以存 `String` 也可以存 `Integer`（`numbers.add(10)` 有 autoboxing）。
- `next` 的型別是 `Node<T>` 自己（self-referential class），所以 node 可以一個指一個。
- 課堂的 `add` 加在前面，所以最後加的 `Cara` 是 `head`；數字 `10`、`20` 印出來也是 `20 -> 10`。
- `addLast`、`size`、`print` 的核心都是同一個迴圈：`current = current.next`，直到 `null`。
- `remove` 刪中間的 node：讓前一個的 `next` 跳過它（`current.next = current.next.next`），被跳過的 node 沒人指向，之後被 garbage collector 回收。
- 自己的 class 也叫 `LinkedList`，和 `java.util.LinkedList` 同名。其他範例用 `import java.util.LinkedList;` 時，import 的那個優先，所以不會打架；但實際寫程式最好取不同名字，避免搞混。

#### `display()`：從 head 走到最後（課堂程式與除錯）

一開始寫成：

```java
public void display() {
    T value = head.getData();   // 只拿到第一個 node 的資料，也沒有印出來
}
```

只讀了 `head` 這一個 node，沒有往下走，也沒有印。所以改成用迴圈走訪：

```java
public void display() {
    Node currentNode = head;
    while (currentNode.getNext() != null) {
        system.out.print(currentNode.getData()+" ");
    }
}

public static void main(String rags[]) {
    LinkedList<Integer> in = new LinkedList<>();
    in.add(12);
    in.add(21);
    in.add(55);
    in.add(25);
    in.add(10);
    in.display();
}
```

**課堂結果：只印出 `10 25 55 21`，`12` 不見了。** 這個更正版還有幾個問題：

| # | 問題 | 結果（實測） | 修正 |
|---|---|---|---|
| 1 | `system` 小寫 | 編譯錯誤 `package system does not exist` | `System`（抄寫筆誤，課堂上應該是對的） |
| 2 | 迴圈裡 `currentNode` 從來沒有往前走 | 一直印 `10 10 10 10 …`，停不下來 | 迴圈最後加 `currentNode = currentNode.getNext();` |
| 3 | 條件 `currentNode.getNext() != null` 少走一個 | 印出 `10 25 55 21`，**最後一個 `12` 沒印** | 條件改成 `currentNode != null` |
| 4 | list 是空的時候 | `head` 是 `null`，呼叫 `currentNode.getNext()` 丟 `NullPointerException` | 同 #3：條件改成 `currentNode != null` 就不會 |
| 5 | `Node` 沒寫 `<T>`（raw type） | 編譯警告 `found raw type: Node` | `Node<T> currentNode = head;` |

**為什麼 12 不見（問題 3）**：`add` 是加在最前面，所以 list 是 `10 → 25 → 55 → 21 → 12 → null`。

| `currentNode` | `getNext()` | 條件 `getNext() != null` | 印出 |
|---|---|---|---|
| 10 | 25 | true | `10` |
| 25 | 55 | true | `25` |
| 55 | 21 | true | `55` |
| 21 | 12 | true | `21` |
| 12 | `null` | **false，跳出迴圈** | （沒印） |

走到 `12` 時，它的 `next` 是 `null`，條件已經是 false，所以還沒印 `12` 就離開迴圈了。`getNext() != null` 問的是「**後面還有沒有人**」，但我們要的是「**現在這個人存不存在**」，也就是 `currentNode != null`。

（`getNext() != null` 適合用在「要停在最後一個 node」的情況，例如 `addLast` 要找到最後一個再接上新 node。）

**修正後**（repo 的 [`LinkedList.java`](../src/LinkedList.java)）：

```java
public void display() {
    Node<T> currentNode = head;
    while (currentNode != null) {                    // 現在這個 node 存在就印
        System.out.print(currentNode.getData() + " ");
        currentNode = currentNode.getNext();         // 往下一個走
    }
    System.out.println();
}
```

實際輸出：

```text
10 25 55 21 12 
```

- 順序是 `10 25 55 21 12`，和 `add` 的順序相反，因為課堂的 `add` 每次都加在最前面。
- `String rags[]` 沒有錯，`rags` 只是參數名稱（一般寫 `args`）；`String rags[]` 和 `String[] rags` 意思一樣。

### 11. Linked list 和 Array 比較

- 老師的重點句：**Array is fixed, linked list is dynamic.** array 建立時長度就固定，要變大只能建新陣列再複製；linked list 要加就 `new` 一個 node 接上，大小隨時變。
- 老師要我們 compare with array。重點：array 記憶體連續、靠 index、可以 random access 直接拿第 i 個，但大小固定，插在前面或中間要挪動其他元素；linked list 的 node 散在 heap、靠 `next` 串起來、只能 sequential access，但大小不固定，插入、刪除只要改 link。
- 走訪的對照：`i = 0` ↔ `current = head`，`i < arr.length` ↔ `current != null`，`i++` ↔ `current = current.getNext()`。課堂 `display()` 的錯誤就是忘了 `i++`，以及條件少算最後一個。→ 第 6 節「Linked list vs Array 總比較」

### 12. Stack：push、pop、top（p.17–19）

- 老師畫 stack 的結構圖：一個大盒子裡一格一格的小盒子，最上面是 **top**。
- `push()` 放到最上面；`pop()` 從最上面拿出第一個，也就是最後放進去的。→ **LIFO**
- 和剛剛的 linked list 一樣：`top` 就像 `head`，`push` 像課堂的 `add`（加在前面），所以 `display()` 印出 `10 25 55 21 12` 就是由上往下的順序。→ 第 7 節「白板：Stack 的結構圖」
- **Stack 是 Vector 的 subclass**。老師問 Vector 的缺點：每個方法都是 synchronized，每次都要上鎖、解鎖，單一 thread 的程式也要付這個成本，所以慢；Stack 繼承了它，所以也慢。另外 Stack 還繼承了 `get(i)`、`add(index, x)` 這些方法，可以破壞 LIFO。新程式建議用 `ArrayDeque` 當 stack。→ 第 7 節「Stack 是 Vector 的 subclass」
- **Stack example（p.18–19）**：push Jim、Jess、Jill、Jane、Joe，`peek` 看到 Joe，`pop` 拿走 Joe，再 `peek` 看到 Jane，`pop` 拿走 Jane，最後剩 Jim、Jess、Jill。圖 (a)–(g) 和每一步的表格見第 7 節「課堂：Stack example 逐步圖解」。

### 13. Set（p.20–21）

- Set：不能有重複元素（*Lists allow duplicate elements, while sets don't.*）。實作有 `HashSet`（hash table，順序不保證）和 `TreeSet`（排好序）。
- 範例 `SetTest`：顏色陣列 → `Arrays.asList` 變成 List（12 個，有重複）→ `new HashSet<>(collection)` 去掉重複（9 個）。完整程式、和講義的差別、流程見第 8 節。

### 14. Queue：星巴克排隊，和 Stack 比較（p.22–28）

- **Queue a waiting line**：星巴克排隊，第一個點餐的人第一個走出店。
- `enqueue()` 加入（放到 back），`dequeue()` 拿出（從 front 拿），**FIFO**。
- 和 Stack 比較：`push()` 放到 top、`pop()` 從 top 拿，**LIFO**。Queue 兩端進出，Stack 同一端進出。
- 下節課：stack 會和 **recursion** 一起講（方法呼叫靠 call stack，最後呼叫的最先結束）。→ 第 9 節「課堂：星巴克排隊，和 Stack 比較」

### 15. Process queue：Task Manager 裡的 processes

- 老師打開 Task Manager 的 Processes：每個執行中的程式是一個 process，等 CPU 的 process 在 queue 裡排隊，一個一個進入 CPU 執行（queue 用在 operating systems，p.24）。
- 一個 process 裡有一個或多個 thread；thread 共用記憶體，所以會有 race condition，需要 synchronized（第 5 節 Vector 白板）。→ 第 9 節「Task Manager 的 processes 也在排隊」

**名詞對照：台灣、中國大陸、英文**（自己整理的疑問：「執行緒」是台灣的說法，「線程」是大陸的說法）

| 英文 | 台灣 | 中國大陸 |
|---|---|---|
| process | 行程、處理程序（Windows 工作管理員的分頁名稱） | 進程 |
| thread | **執行緒**（「緒」，不是「序」） | 線程 |
| multithreading | 多執行緒 | 多線程 |
| concurrency | 並行、並發 | 并发 |
| parallelism / parallel computing | 平行、平行運算 | 并行、并行计算 |
| CPU scheduling | CPU 排程 | CPU 調度 |
| synchronized / synchronization | 同步 | 同步 |
| race condition | 競爭條件、競態 | 競態條件 |
| queue | 佇列 | 隊列 |
| stack | 堆疊 | 棧、堆棧 |
| heap（記憶體） | 堆積、heap | 堆 |
| linked list | 鏈結串列 | 鏈表 |
| array | 陣列 | 數組 |
| recursion | 遞迴 | 遞歸 |
| object | 物件 | 對象 |
| interface | 介面 | 接口 |
| reference | 參考、參照 | 引用 |
| pointer | 指標 | 指針 |
| iterator | 迭代器 | 迭代器 |
| generic | 泛型 | 泛型 |
| default | 預設 | 默認 |

### 16. 補充：作業系統（OS）課的架構，和實際 OS 怎麼運作（自己的延伸問題）

不是本課內容，是聽到 process queue 之後的延伸整理。作業系統課常用的課本是 *Operating System Concepts*（俗稱恐龍書），大致分成這幾塊：

| 單元 | 在學什麼 | 和今天的關係 |
|---|---|---|
| 1. 概論 | OS 是硬體和程式中間的管理者；kernel（核心）、user mode / kernel mode、system call（系統呼叫） | — |
| 2. Process（行程） | process 是什麼、PCB（記錄 process 狀態的資料結構）、process 的狀態、context switch | process queue |
| 3. Thread（執行緒） | 一個 process 裡的多個執行單位，共用記憶體 | Vector 白板 |
| 4. CPU scheduling（排程） | 下一個誰用 CPU：FCFS、SJF、priority、round robin | queue、priority queue |
| 5. Synchronization（同步） | race condition、critical section、lock、semaphore、deadlock（死結） | synchronized |
| 6. Memory（記憶體管理） | 每個 process 的 stack / heap、paging、virtual memory（虛擬記憶體） | stack、heap |
| 7. Storage / File system | 硬碟、檔案和資料夾怎麼存 | — |
| 8. I/O | 鍵盤、網路、硬碟等裝置；interrupt（中斷） | 等 I/O 的 queue |
| 9. Protection / Security | 誰可以存取什麼 | — |

**實際 OS 怎麼運作：從按下執行到程式跑起來**

1. **建立 process**：按下執行（例如 `java LinkedList`），OS 建立一個 process，給它一塊記憶體（程式碼、資料、**heap**、每個 thread 一個 **stack**），並建一份 PCB 記錄它的狀態。
2. **排進 ready queue**：準備好的 thread 進入 ready queue 排隊等 CPU。
3. **scheduler 挑一個上 CPU**：照排程規則（例如輪流、看優先順序）挑一個，給它一小段時間（time slice，大約幾毫秒）。
4. **時間到就換人**：計時器發出 interrupt，OS 把目前 thread 的狀態（暫存器等）存回 PCB，載入下一個的狀態，這叫 **context switch**。被換下來的回到 ready queue 後面。因為換得很快，看起來像所有程式同時在跑。
5. **要等 I/O 就先讓位**：程式要讀檔、等網路時，OS 把它移到 **waiting queue**，CPU 先給別人用。I/O 完成後裝置發 interrupt，它回到 ready queue。
6. **system call**：程式要開檔案、印到螢幕、開新 thread，都要請 OS 幫忙（從 user mode 切到 kernel mode）。`System.out.println` 最後也是靠 system call 把字送到螢幕。
7. **結束**：程式跑完，OS 收回記憶體和資源，process 消失（Task Manager 裡就不見了）。

process 的狀態變化：

```text
 new ──→ ready ──(被 scheduler 挑中)──→ running ──(做完)──→ terminated
           ↑  ↖                         │   │
           │    └──(時間到 / interrupt)──┘   │
           │                                 │(等 I/O)
           └────(I/O 完成)──── waiting ←─────┘
```

**和這學期學的東西連起來**：

- **Queue**：ready queue、waiting queue 都是 queue；最簡單的排程 FCFS（first come, first served）就是 FIFO。
- **Priority queue**：priority scheduling，重要的先跑。
- **Stack**：每個 thread 有自己的 **call stack**，每呼叫一個方法 push 一層、結束 pop 一層（下節課的 recursion）。
- **Heap**：Java 用 `new` 建的物件（例如 linked list 的 node）都在 heap 上。
- **Linked list**：OS 核心常用 linked list 串起所有 process（例如 Linux 用 doubly linked list 串 process）。
- **synchronized**：就是 OS 課 synchronization 單元講的 lock。
- **JVM**：執行 Java 程式時，JVM 本身就是一個 process；Java 的 `Thread` 對應到 OS 的 thread。

**平行執行也是一門課嗎？** 是。OS 課會講 thread 和同步的基礎，但「平行」通常另外開課，名稱常見的有 Parallel Computing / Parallel Programming（平行運算 / 平行程式設計）、Concurrent Programming，以及範圍更大的 Distributed Systems（分散式系統，很多台電腦一起做事）。

先分清楚兩個常被混用的詞：

| | Concurrency（並行、並發） | Parallelism（平行） |
|---|---|---|
| 意思 | 好幾件事**輪流**進行，時間上重疊 | 好幾件事**真的同時**進行 |
| 需要幾個 CPU 核心 | 1 個也可以（快速切換，就是 context switch） | 至少 2 個 |
| 比喻 | 一個咖啡師輪流做三杯飲料 | 三個咖啡師各做一杯 |
| 今天的例子 | process queue 輪流用 CPU | 多核心 CPU 上兩個 thread 同時 `add`（`SyncDemo` 裡 ArrayList 掉資料） |

用詞陷阱：台灣常把 concurrency 叫「並行」、parallel 叫「平行」；但大陸的「并行」是 parallel，concurrency 叫「并发」。看到「並行」要確認是哪一個。

### 17. Queue interface 與 enqueue 範例（p.26–28）

- p.26 範例：enqueue Jim、Jess、Jill、Jane、Joe → `getFront` 是 Jim → `dequeue` 拿走 Jim → enqueue Jerry（排最後）→ `getFront` 是 Jess → `dequeue` 拿走 Jess，最後剩 Jill、Jane、Joe、Jerry。
- p.28 Interface Queue：Java 的方法是 `add`/`offer`、`remove`/`poll`、`element`/`peek`、`isEmpty`、`clear`、`size`；`Queue` 是 interface，用 `new LinkedList<>()` 或 `new ArrayDeque<>()` 建。圖 (a)–(h) 和每一步的表格見第 9 節「課堂：enqueue 範例逐步圖解」。
- **疑問：`element()` 和 `peek()` 差在哪？** 都回傳 front、都不拿走；空的時候 `element()` 丟 `NoSuchElementException`，`peek()` 回傳 `null`。`remove`/`poll`、`add`/`offer` 也是同樣的「丟 exception / 回傳特殊值」兩套。→ 第 9 節「為什麼有 `T element()` 和 `T peek()`」

### 18. Double ended queue（Deque，p.29–33）

- Deque：前面和後面都能**加入、拿走、查看**，唸作 "deck"。有 queue 的操作也有 stack 的操作：`addToBack` + `removeFront` = queue；`addToFront` + `removeFront` = stack。
- p.30 的圖：stack 的 top、queue 的 front、deque 的 front 是同一端。
- p.31 Output：最後 front → back 是 **Jill、Jim、Jess、Jane**；第 8 行的 `removeBack()` 先執行，再 `addToFront`。
- Java：`Deque` interface（extends `Queue`）用 `addFirst`/`addLast`、`removeFirst`/`removeLast`、`getFirst`/`getLast`（和 `offer`/`poll`/`peek` 的 First / Last 版本）；實作 class 是 `ArrayDeque`。→ 第 10 節（含 p.30 圖說明、p.31 逐步圖）
- **Java 有現成的 deque 嗎？** `Deque` 只是 interface，`new Deque<>()` 會編譯錯誤；要用實作 class：`ArrayDeque`（內部是 array）或 `LinkedList`（內部是 doubly linked list）。同一段 p.31 程式兩種都得到 `[Jill, Jim, Jess, Jane]`。→ 第 10 節「Java 有沒有現成的 Deque」
- **疑問：什麼叫沒有實作？** interface 只列出方法的名稱、參數、回傳型別，沒有 `{ }` 裡做事的程式碼，也沒有存資料的地方；實作 class 才把每個方法寫出來。比喻：`Deque` 是菜單，`ArrayDeque` / `LinkedList` 是真的會做飲料的咖啡師。→ 第 10 節「什麼叫沒有實作」

### 19. Priority Queue 與 Comparable（p.34–36）

- **What is Comparable?** Java 內建的 interface，只有一個方法 `int compareTo(T other)`：負數 = 我排前面、0 = 一樣、正數 = 我排後面。
- **How to implement Comparable?**（聽到的 compliment = implement）class 寫 `implements Comparable<自己>`，再把 `compareTo` 寫出來。例：星巴克 `Drink` 依製作時間比，`PriorityQueue` 出杯順序 Drip → Latte → Frappuccino。
- 沒 implement：`PriorityQueue.add` 執行時 `ClassCastException`；`Collections.sort` 編譯錯誤。→ 第 11 節「什麼是 Comparable？怎麼 implement」

### 20. Priority Queue 範例（p.35–36）

- 老師講 p.35 範例：`add` Jane、Jim、Jill → `name = remove()` 拿到 **`"Jane"`** → `add(name)` 放回 → `add("Jess")`；之後依序拿出 **Jane、Jess、Jill、Jim**。
- 關鍵：新元素依 `compareTo`（字串 = 字母順序）插到它該在的位置，不是排在最後；`remove()` 永遠拿優先權最高的。
- 陷阱：Java 的 `PriorityQueue` 內部是 heap，`println` 不一定是排好的順序（`[1, 2, 4, 5, 3]`），要一個個 `poll()` 才看得到真正順序。→ 第 11 節「p.35 的例子」（含逐步圖）

# Week 11 — Collection Framework

## 筆記

[Collection Framework](notes/collections.zh-TW.md)（English 尚未整理）

對應 `11_Collection Framework Classes.pdf` p.1–36（2026-11-24 課前預習版）。開頭用 p.3 的三個例子（手上的牌、電腦裡的歌、球隊隊員）對照 List、Set、Map、Stack、Queue；接著是 Collection framework 的好處、Collection 與 Map 兩個 root interface、`Collection` 方法、`Collections` 工具 class、ArrayList／LinkedList／Vector、linked list 與 node、Stack、HashSet／TreeSet（依老師說明不談 hash 的數學）、Queue（ADT 名稱與 `java.util.Queue` 方法對照）、Deque（含 p.31「Output?」答案）、PriorityQueue（含 p.35 答案與急診例子）、講義語法更正。

## 程式

| 檔案 | 內容 |
|---|---|
| [CollectionsExample.java](src/CollectionsExample.java) | 老師的課堂範例第一部分（拿掉 `package week11;`）：`Integer[]` 和 `String[]` 用 `Arrays.asList` 轉成 List，`Collections.sort` 照字母排名字；後續（`Random`、`shuffle`）待補 |
| [CollectionExamples.java](src/CollectionExamples.java) | p.3 的三個例子：牌用 `List` + `Collections.sort`／`reverse`／`shuffle`／`frequency`／`min`／`max`；歌用 List 與 `TreeSet` 對照；球隊用 `HashSet`、`TreeMap`、`Collections.disjoint` |
| [IteratorDemo.java](src/IteratorDemo.java) | p.7 `iterator()`（老師上課問到）：`hasNext()`／`next()` 走訪 List 和 Set、for-each、`iterator.remove()` 刪掉 7、for-each 裡 `list.remove()` 丟 `ConcurrentModificationException`、Stack 的 iterator 是底部 → 頂端 |
| [ListDemo.java](src/ListDemo.java) | p.9–16：`ArrayList`、`LinkedList`（`addFirst`／`addLast`）、autoboxing、Vector capacity 10 → 20、`Vector(4, 3)` → 7 |
| [Node.java](src/Node.java)、[LinkedList.java](src/LinkedList.java)、[LinkedListTest.java](src/LinkedListTest.java) | 課堂示範：`Node<T>{data, next}` 與 `getNext`／`setNext`；`LinkedList<T>` 的 constructor 和 `add`（加在最前面）是課堂版本，另加 `addLast`、`remove`、`size`、`print` 練習；示範 `setNext` 和 `head = newNode` 順序寫反會弄丟資料；課堂 `display()` 修正版（條件 `currentNode != null` 並往下走），`main` 輸出 `10 25 55 21 12` |
| [MyLinkedList.java](src/MyLinkedList.java) | 課堂講解 linked list 怎麼連接：自己寫的單向 generic linked list，`head` + `Node{data, next}`；`addFirst`、`addLast`、`insertAfter`、`get(i)` 各改哪些 link |
| [GrowArray.java](src/GrowArray.java) | 白板：陣列滿了怎麼變大。長度 5 的陣列用 for 迴圈和 `Arrays.copyOf(A, A.length * 2)` 複製到長度 10 的新陣列；新舊不是同一個物件；`String[]` 多出的格子是 `null` |
| [SetTest.java](src/SetTest.java) | p.21 的修正版（加上 `main`）：`Arrays.asList` 轉 List，用 `HashSet` 去掉重複（12 → 9），另印 `TreeSet` 排序版 |
| [SyncDemo.java](src/SyncDemo.java) | 白板：Vector 為什麼要 synchronized。餘額 100 兩個 thread 同時領 100（沒 synchronized 兩邊都成功；有的話第二個失敗）；兩個 thread 各 add 100,000 次，ArrayList 會掉資料、Vector 剛好 200000 |
| [StackDemo.java](src/StackDemo.java) | p.18–19：push 五個名字，`peek`／`pop` 依序得到 Joe、Jane；另示範 `empty()`、`search()` |
| [QueueDemo.java](src/QueueDemo.java) | p.26–27 改用 `java.util.Queue`：`offer`／`peek`／`poll`；空 queue 上 `poll`／`peek` 回 `null`、`remove`／`element` 丟 `NoSuchElementException` |
| [DequeDemo.java](src/DequeDemo.java) | p.31「Output?」逐步印出，最後是 `[Jill, Jim, Jess, Jane]`；同一個 `ArrayDeque` 當 stack 和 queue |
| [ComparableDemo.java](src/ComparableDemo.java) | 課堂：What is Comparable / how to implement。星巴克 `Drink implements Comparable<Drink>` 依製作時間比；`compareTo` 回傳 -1/0/1；`Collections.sort`、`max`、`PriorityQueue` 都靠它；沒 implement 的 `Cup` 加進 `PriorityQueue` 丟 `ClassCastException` |
| [PriorityQueueDemo.java](src/PriorityQueueDemo.java) | p.35：`remove()` 回傳 `Jane`，之後依序 Jane、Jess、Jill、Jim；`println` 不一定排好（`[1, 2, 4, 5, 3]`）；急診 `Patient implements Comparable<Patient>` |

## 編譯與執行

從 repository 根目錄執行：

```sh
javac -encoding UTF-8 -d week-11/bin week-11/src/*.java
java -cp week-11/bin CollectionsExample
java -cp week-11/bin CollectionExamples
java -cp week-11/bin IteratorDemo
java -cp week-11/bin ListDemo
java -cp week-11/bin LinkedList
java -cp week-11/bin LinkedListTest
java -cp week-11/bin MyLinkedList
java -cp week-11/bin GrowArray
java -cp week-11/bin SetTest
java -cp week-11/bin SyncDemo
java -cp week-11/bin StackDemo
java -cp week-11/bin QueueDemo
java -cp week-11/bin DequeDemo
java -cp week-11/bin ComparableDemo
java -cp week-11/bin PriorityQueueDemo
```

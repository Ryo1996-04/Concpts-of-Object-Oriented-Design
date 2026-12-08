# Week 12 — Recursion；Sorting and Searching

## 筆記

- [Recursion](notes/recursion.zh-TW.md)（English 尚未整理）
- [Sorting and Searching](notes/sorting-searching.zh-TW.md)（English 尚未整理）：對應 `13_Sorting+and+Searching+Algorithms.pptx` p.1–41（課前預習版）。Comparable 與 `<T extends Comparable<? super T>>`、selection sort（含 recursive 版）、insertion sort、merge sort（p.27 每一步 merge）、`Arrays.sort`、sequential search、binary search（p.39 trace），講義三個練習的答案、複雜度表、講義語法更正。
- [排序與搜尋複習：Trace、Base Case、Best / Worst Case、複雜度怎麼算](notes/sorting-complexity-review.zh-TW.md)（English 尚未整理）：2026-12-08 從 p.10 開始的問答整理。selection、insertion、merge sort 和 sequential、binary search 都照「實際跑一次 → base case → best / worst case → 時間複雜度 → 空間複雜度」整理；base case 和 best case 的差別、`compareTo` 速查、實際數過的比較次數。

### Recursion

對應 `12_Recursion.pdf` p.1–33（2026-12-01 上課中整理，課堂講到 p.32 tail recursion，之後換到 Sorting 投影片）。開頭補 p.1–3（iterative vs recursive、divide and conquer、base case 的觀念）；接著是 factorial（trace、0!、overflow）、p.7–8 設計規則、sumOf、call stack 與 activation record、stack overflow、array 的三種遞迴拆法、x 的 n 次方、Towers of Hanoi（2ⁿ - 1）、Fibonacci 重複計算與 memo、tail / indirect / mutual recursion、講義用字更正。

## 程式

| 檔案 | 內容 |
|---|---|
| [RecursiveExample.java](src/RecursiveExample.java) | 課堂程式（design guidelines）：`fact` 用 recursion、`fact2` 用 for 迴圈，`fact(10)` 和 `fact2(10)` 都是 `3628800` |
| [NewYearCountDown.java](src/NewYearCountDown.java) | 課堂例子：新年倒數，用 p.6 的 `countDown(10)` 倒數再印 `Happy New Year!` |
| [ProgramStack.java](src/ProgramStack.java) | 課堂：program stack，`main` → `methodA` → `methodB` → `methodC` 一般 method 互相呼叫，最深處印出 JVM 真正的 stack 與每層停在哪一行 |
| [Factorial.java](src/Factorial.java) | p.4：recursive 與迴圈版 factorial、`fact(4)` 往下呼叫往上回傳的 trace、`int` 13! 和 `long` 21! overflow |
| [CountDown.java](src/CountDown.java) | p.6、p.11、p.32 三種 `countDown`；p.12–13 push / pop trace；輸入 0 時三個版本的差別 |
| [SumOf.java](src/SumOf.java) | p.9–10：`sumOf` 回傳值的組成過程、`sumOf(0)` 和沒有 base case 的 `StackOverflowError`、stack 大約能疊幾層 |
| [DisplayArray.java](src/DisplayArray.java) | p.15–16：用第一個、最後一個、中間元素印 array；倒著印；遞迴加總；空陣列時哪個版本會出錯 |
| [Power.java](src/Power.java) | p.17：`x^n` 一次減一 vs 每次減半，數乘法次數 |
| [TowersOfHanoi.java](src/TowersOfHanoi.java) | p.18–28：`solveTowers`，3 個盤子的 7 步（和 p.22 相同），1–10 個盤子驗證 `2ⁿ - 1` |
| [Fibonacci.java](src/Fibonacci.java) | p.29–31：兩個 call 的版本在 `fib(6)` 裡 F2 算 5 次；迴圈版與 memo 版呼叫次數比較 |
| [Sort.java](src/Sort.java) | 課堂程式：generic `selectSort(T[] data)`（`<T extends Comparable<T>>`），驗證資料寫在同一個檔案的 `main`：`{-9, 99, 25, 74, -99, 0, 25, 88}` |
| [BubbleSort.java](src/BubbleSort.java) | 課堂：bubble sort（相鄰比、錯了就換、沒交換就提早結束），`15 2 10 8 5` 和 p.9 的 trace；和 selection sort 比較次數、交換次數 |
| [SelectionSort.java](src/SelectionSort.java) | Sorting p.5–12：selection sort 每一輪印出 min 與交換，p.6 `15 2 10 8 5` 和 p.9 練習；recursive 版（修正 `frist` 與 `scan <= last`） |
| [InsertionSort.java](src/InsertionSort.java) | Sorting p.13–20：insertion sort 每一輪插在哪裡，p.16、p.17 和 p.19 練習 |
| [MergeSort.java](src/MergeSort.java) | Sorting p.21–30：merge sort 每一次 merge，p.27 `7 5 9 3 6 0 2 4` 和 p.28 練習；補上 private 方法缺的 generic 宣告 |
| [MergeSortAnnotated.java](src/MergeSortAnnotated.java) | Sorting p.22–30：完整 merge sort，每一步中文註解對照 p.23 的 ①–④ 步驟、p.26 虛擬碼變數名稱；執行時印出 p.27 圖上的步驟編號 1–21（切分與合併） |
| [Searching.java](src/Searching.java) | Sorting p.31–41：sequential search 迴圈與 recursive 版、binary search 印出每次看的 `a[mid]`（p.39 找 8、找不到的 16）、`Arrays.sort` 與 `Arrays.binarySearch` |
| [IndirectRecursion.java](src/IndirectRecursion.java) | p.32–33：tail recursion 改迴圈、tail 版 factorial、`isEven` / `isOdd` mutual recursion、A → B → C → A |

## 編譯與執行

從 repository 根目錄執行：

```sh
javac -encoding UTF-8 -d week-12/bin week-12/src/*.java
java -cp week-12/bin RecursiveExample
java -cp week-12/bin NewYearCountDown
java -cp week-12/bin ProgramStack
java -cp week-12/bin Factorial
java -cp week-12/bin CountDown
java -cp week-12/bin SumOf
java -cp week-12/bin DisplayArray
java -cp week-12/bin Power
java -cp week-12/bin TowersOfHanoi
java -cp week-12/bin Fibonacci
java -cp week-12/bin IndirectRecursion
java -cp week-12/bin Sort
java -cp week-12/bin BubbleSort
java -cp week-12/bin SelectionSort
java -cp week-12/bin InsertionSort
java -cp week-12/bin MergeSort
java -cp week-12/bin MergeSortAnnotated
java -cp week-12/bin Searching
```

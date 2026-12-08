# Week 12：Recursion（遞迴）

**繁體中文版** · English（尚未整理）

> 個人學習筆記，課堂內容以自己的話重新整理。本文不含投影片原文或圖片（p.6 的 `countDown` 短程式碼除外），標註的頁碼只用來對照課程講義；`RecursiveExample.java` 是課堂示範程式，其他範例程式都是自己寫的，輸出都是實際用 `javac` / `java`（JDK 25）跑出來的。

- 課程：CSYE6200（Fall 2026）
- 單元：Recursion（`12_Recursion.pdf`，共 34 頁；p.1–33 都有整理）
- 日期：2026-12-01（上課中整理；課堂講到 p.32 tail recursion，之後換到 Sorting 投影片，課後再補課堂討論）
- 講義大綱（p.2）：什麼是 recursion → 怎麼 trace 一個 recursive method → 會回傳值的 recursive method → 用 recursion 處理 array
- 可執行的範例程式：[`../src/`](../src)（RecursiveExample、NewYearCountDown、Factorial、CountDown、SumOf、DisplayArray、Power、TowersOfHanoi、Fibonacci、IndirectRecursion）
- 先備：Week 11 [Stack（LIFO）](../../week-11/notes/collections.zh-TW.md#7-stack後進先出p1719)。recursion 在電腦裡就是靠一個 call stack 在跑（見第 5 節）

## 目錄

0. [遲到補課：p.1–3 在講什麼](#0-遲到補課p13-在講什麼)
1. [Factorial：第一個例子（p.4）](#1-factorial第一個例子p4)
2. [定義：method 呼叫自己（p.5–6）](#2-定義method-呼叫自己p56)
3. [怎麼設計一個 recursive solution（p.7–8）](#3-怎麼設計一個-recursive-solutionp78)
4. [會回傳值的 recursive method：sumOf（p.9–10）](#4-會回傳值的-recursive-methodsumofp910)
5. [Trace：call stack 一層一層疊上去再拿下來（p.11–14）](#5-tracecall-stack-一層一層疊上去再拿下來p1114)
6. [用 recursion 印出 array（p.15–16）](#6-用-recursion-印出-arrayp1516)
7. [x 的 n 次方（p.17）](#7-x-的-n-次方p17)
8. [Towers of Hanoi：困難問題的簡單解法（p.18–28）](#8-towers-of-hanoi困難問題的簡單解法p1828)
9. [Fibonacci：簡單問題的爛解法（p.29–31）](#9-fibonacci簡單問題的爛解法p2931)
10. [Tail recursion 和 indirect recursion（p.32–33）](#10-tail-recursion-和-indirect-recursionp3233)
11. [講義裡講到 complexity 的部分（p.14、p.27–28）](#11-講義裡講到-complexity-的部分p14p2728)
12. [總整理：recursion vs iteration](#12-總整理recursion-vs-iteration)
13. [講義語法與用字更正](#13-講義語法與用字更正)
14. [常見錯誤](#14-常見錯誤)
15. [檢查清單](#15-檢查清單)
16. [課堂即時紀錄（2026-12-01）](#16-課堂即時紀錄2026-12-01)

---

## 0. 遲到補課：p.1–3 在講什麼

p.1 是封面，p.2 是大綱（上面列過）。真正的內容從 p.3 開始，三個重點：

1. **重複（repetition）是很多演算法的核心**，而重複有兩種寫法：
   - **Iterative**（迭代）：用迴圈 `for` / `while`，同一段程式跑很多次。
   - **Recursive**（遞迴）：method 呼叫自己，每次處理「小一號」的問題。
2. **Divide and conquer**（分治）：遇到大問題，把它拆成幾個小問題分別解決。
3. 當拆出來的小問題**和原本的問題長得一模一樣，只是規模變小**，這就叫 **recursion**。一直往下拆，直到碰到一個**已經知道答案的小問題**為止（這就是後面說的 base case）。

我的理解：recursion 不是新的「功能」，而是一種**想問題的方式**。不問「怎麼一步一步做完」，而問「如果比我小一號的問題已經有人幫我解好了，我只要再多做哪一步？」

生活例子：排隊時想知道自己是第幾個。不用自己從頭數，只要問前面的人「你是第幾個？」，他再問他前面的人……一直問到最前面那個人（他知道自己是第 1 個，這就是 base case），答案再一路傳回來，每個人加 1。

---

## 1. Factorial：第一個例子（p.4）

階乘的定義：`n! = n × (n-1) × … × 2 × 1`。

p.4 把它寫成「一樣的問題，小一號」：

```text
fact(4) = 4 * fact(3)
        = 4 * (3 * fact(2))
        = 4 * (3 * (2 * fact(1)))
        = 4 * (3 * (2 * 1))      <- fact(1) 不用再拆，直接知道是 1
        = 4 * (3 * 2)
        = 4 * 6
        = 24
```

一般式：`fact(n) = n * fact(n-1)`。

講義 p.4 的圖要注意**兩個方向**：

- **往下（呼叫）**：`fact(4)` → `fact(3)` → `fact(2)` → `fact(1)`，每一層都還**算不出來**，要等下一層的答案。
- **往上（回傳）**：`fact(1)` 回傳 1 → `fact(2)` 得到 2 → `fact(3)` 得到 6 → `fact(4)` 得到 24。真正的乘法是在**回來的路上**才做的。

講義 p.4 沒有給程式，我自己寫成 Java（[`Factorial.java`](../src/Factorial.java)）：

```java
public static long fact(int n) {
    if (n <= 1) {           // base case：0! = 1! = 1
        return 1;
    }
    return n * fact(n - 1); // recursive call：一樣的問題，小一號
}
```

把每一層印出來：

```text
fact(4) called
    fact(3) called
        fact(2) called
            fact(1) called
            base case -> return 1
        fact(2) = 2 * 1 = 2
    fact(3) = 3 * 2 = 6
fact(4) = 4 * 6 = 24
```

縮排越深 = 越裡面的呼叫。可以看到 `called` 是一路往下，`=` 算出答案是一路往上。

### 同一件事用迴圈寫

```java
long result = 1;
for (int i = 2; i <= n; i++) {
    result *= i;
}
```

兩種寫法答案一樣（`0!` 到 `5!` 都是 1, 1, 2, 6, 24, 120）。Factorial 用迴圈其實更省記憶體，課堂用它當例子是因為它**最容易看出「小一號的同一個問題」**。

### 兩個容易忽略的地方

- **`0! = 1`**：base case 寫 `n <= 1` 而不是 `n == 1`，`fact(0)` 才不會變成無限遞迴。
- **Overflow**：`int` 只能算到 `12!`，`13!` 就錯了；`long` 只能到 `20!`。

```text
12! int  = 479001600
13! int  = 1932053504   <- wrong, overflow
13! long = 6227020800
20! long = 2432902008176640000
21! long = -4249290049419214848   <- long overflows too
```

overflow 時 Java **不會丟 exception**，只是默默給錯的數字（甚至變負的）。要更大可以用 `java.math.BigInteger`。

---

## 2. 定義：method 呼叫自己（p.5–6）

p.5 的三個名詞：

| 名詞 | 意思 |
|---|---|
| **Recursion** | 把問題拆成「一樣但更小」的問題來解的過程 |
| **Recursive method** | 會呼叫自己的 method |
| **Recursive call** / recursive invocation | method 裡面呼叫自己的那一行 |

### p.6 程式碼：countDown

```java
public static void countDown(int integer)
{
   if (integer == 1)
      System.out.println(integer);
   else
   {
      System.out.println(integer);
      countDown(integer - 1);
   } // end if
} // end countDown
```

- `if (integer == 1)`：**base case**，倒數到 1 就只印出來，不再呼叫自己。
- `else`：先印出現在的數字，再呼叫 `countDown(integer - 1)`，也就是「剩下的倒數交給小一號的自己」。
- `countDown(3)` 印出 3、2、1。

### 課堂例子：新年倒數

老師用**新年倒數**解釋這段程式：10、9、8……1，然後新年快樂。每喊一個數字，剩下的倒數就是「一樣的事，少一秒」；喊到 1 就停，這就是 base case。

[`NewYearCountDown.java`](../src/NewYearCountDown.java) 用 p.6 的 `countDown`，倒數完再印一行：

```java
public static void main(String[] args) {
    countDown(10);
    System.out.println("Happy New Year!");
}
```

```text
10
9
8
7
6
5
4
3
2
1
Happy New Year!
```

`Happy New Year!` 一定在最後，因為 `main` 要等 `countDown(10)` 整串（包括裡面的 `countDown(9)`、`countDown(8)`……）全部結束、回到 `main` 之後，才會執行下一行（見第 5 節的 call stack）。

注意：這個版本只能從正整數開始倒數。`countDown(0)` 永遠碰不到 `integer == 1`，會 `StackOverflowError`（見第 14 節）。

### 老師用 factorial 和新年倒數一起解釋

| | factorial | 新年倒數 |
|---|---|---|
| 這一層做的事 | 乘上 `n` | 印出現在的數字 |
| 小一號的問題 | `fact(n - 1)` | `countDown(integer - 1)` |
| base case | `n == 1` 回傳 1 | `integer == 1` 印出 1 就停 |
| 有沒有回傳值 | 有（`long`），回程時把答案乘起來 | 沒有（`void`），往下的路上就印完了 |

---

## 3. 怎麼設計一個 recursive solution（p.7–8）

p.7 是寫 recursion 前要問自己的問題，我整理成三個：

1. **我這一層直接能做哪一部分？**（例如 factorial：乘上 `n`）
2. **哪一個「小一號的同一個問題」的答案，加上我這一部分，就是原本問題的答案？**（例如 `fact(n-1)`）
3. **什麼時候停？** 哪一個小問題的答案是已知的？現在已經到那裡了嗎？（例如 `n <= 1` 時答案是 1）

p.8 把它變成寫程式的規則：

- method 一定要**收到一個輸入值**（parameter）。
- method 裡要有**根據這個值分情況**的邏輯（通常是 `if / else`）。
- **至少一種情況不需要 recursion 就能給答案** → **base case**（stopping case，停止條件）。
- **至少一種情況要呼叫自己** → **recursive call**，而且傳進去的值要**往 base case 靠近**。

用這個規則檢查 factorial：

| 規則 | factorial |
|---|---|
| 輸入值 | `int n` |
| 分情況 | `if (n <= 1) ... else ...` |
| base case | `n <= 1` 時 `return 1` |
| recursive call | `n * fact(n - 1)`，`n - 1` 越來越接近 1 |

### 老師特別強調：一定要有 input value

為什麼 recursive method **一定要收 parameter**？

- recursion 靠的是「每次呼叫，問題都小一號」。**變小的就是那個 input value**（`n` → `n - 1`）。
- base case 也是**用 input value 判斷**的（`n == 1`）。
- 如果 method 沒有 parameter（例如 `static long fact()`），每次呼叫自己都是一模一樣的呼叫，沒有東西在變小，也就永遠碰不到 base case → infinite recursion → `StackOverflowError`。

一句話：**input value 是 recursion 的「進度條」**，每次呼叫往 base case 前進一格。

### 課堂程式：RecursiveExample.java

老師在 design guidelines 這段示範的程式（[`RecursiveExample.java`](../src/RecursiveExample.java)），同一個 factorial 寫兩種：

```java
public class RecursiveExample {
    public static long fact(int n)
    {
        if (n == 1)    // 要先設置停止條件
            return 1;
        else
            return n * fact(n - 1);
    }

    public static long fact2(int n)
    {
        long f = 1;
        for (int i = 1; i <= n; i++) f *= i;
        return f;
    }

    public static void main(String[] args) {
        System.out.println(fact(10));
        System.out.println(fact2(10));
    }
}
```

```text
3628800
3628800
```

用 p.8 的規則對照 `fact`：

| 規則 | `fact` 裡的哪一行 |
|---|---|
| 收到 input value | `int n` |
| 依 input value 分情況 | `if (n == 1) ... else ...` |
| base case（不用 recursion） | `return 1;`，老師說**要先設置停止條件** |
| recursive call | `return n * fact(n - 1);`，`n - 1` 往 1 靠近 |

`fact2` 沒有呼叫自己，是用 `for` 迴圈的 iterative 版本。

### 哪一種比較好？

**在 Java 裡算 factorial，我覺得 `fact2`（迴圈）比較好**；`fact`（recursion）的好處是好讀，跟數學定義長得一樣。

| | `fact`（recursion） | `fact2`（loop） |
|---|---|---|
| 好不好讀 | 跟數學定義 `n! = n × (n-1)!` 一模一樣 | 要自己想 `f` 怎麼累積，但也很短 |
| 記憶體 | 每層一個 activation record，n 層就疊 n 個 | 只有 `f` 和 `i` 兩個變數 |
| 速度 | 每次呼叫 method 都有額外成本 | 通常比較快 |
| `n = 0` | `n == 1` 碰不到 → **`StackOverflowError`** | 迴圈一次都不跑，回傳 `1`，正確（0! = 1） |
| 太大的 n | 會 overflow，而且層數多會 stack overflow | 只會 overflow |

自己測的結果：

```text
fact2(0) = 1
fact(0)  = StackOverflowError
fact(20) = 2432902008176640000, fact2(20) = 2432902008176640000
fact(21) = -4249290049419214848 (overflow)
```

要公平地說：factorial 用 `long` 只能算到 `20!`，21 就 overflow 了，所以實際上 recursion 最多也只疊 20 層，**不會**真的 stack overflow。兩個版本真正的差別是：

1. **`fact` 的 base case 寫 `n == 1`，`fact(0)` 會出錯**；改成 `if (n <= 1)` 就修好了。
2. 迴圈不用多疊 stack，也不用一直呼叫 method。

### 和時間複雜度有關嗎？

課堂上我一開始以為 recursion 版本比較好，是因為時間複雜度比較低。算一下其實**一樣**：

| | 做幾次 | 時間複雜度 | 空間複雜度 |
|---|---|---|---|
| `fact`（recursion） | 呼叫 n 次，每次 1 個比較 + 1 個乘法 | **O(n)** | **O(n)**：stack 上同時有 n 個 activation record |
| `fact2`（loop） | 迴圈跑 n 次，每次 1 個乘法 | **O(n)** | **O(1)**：只有 `f`、`i` |

所以兩個的**時間複雜度一樣是 O(n)**，差在**空間**：recursion 是 O(n)，迴圈是 O(1)。

時間複雜度看的是**演算法怎麼拆問題**，不是用 recursion 還是用迴圈：

- 第 7 節的 `x^n` 每次把 n 砍一半，是 **O(log n)**。快是因為「砍一半」，用迴圈也能寫出一樣快的版本。
- 第 9 節的 Fibonacci 用兩個 recursive call，呼叫次數是**指數成長**；改成迴圈就變 O(n)。這裡 recursion 反而慢很多。
- 第 8 節的 Towers of Hanoi 是 O(2ⁿ)，因為問題本身就要搬 2ⁿ - 1 步，換成迴圈也一樣。

### 空間複雜度怎麼看

**空間複雜度 = n 變大時，程式「額外」要用的記憶體跟著長多快。** 一般不算 input 本身（例如傳進來的 array），只算自己多用的。

看兩個地方：

1. **自己開的變數和資料結構**
   - 幾個固定的變數（`f`、`i`），不管 n 多大都一樣多 → **O(1)**
   - `new int[n]`、`new ArrayList` 裝 n 個東西 → **O(n)**
2. **Recursion 的 call stack**：同一時間 stack 上**最多疊幾層**，每層的 activation record 大小固定，所以：**空間 = O(最大深度)**

最容易搞錯的是第 2 點：要看**最大深度**，不是**總共呼叫幾次**。因為一層結束就 pop 掉，記憶體會還回去。

| 例子 | 總共呼叫幾次（≈ 時間） | 最大深度（= 空間） |
|---|---|---|
| `fact2`（迴圈） | 沒有 recursive call，迴圈 n 次 → O(n) | 沒有疊 stack → **O(1)** |
| `fact(n)` | n 次 → O(n) | n 層 → **O(n)** |
| `countDown(n)` | n 次 | n 層 → **O(n)** |
| `power(x, n)` 砍一半（p.17） | 約 log n 次 | 約 log n 層 → **O(log n)** |
| `displayArray` 用中間元素（p.16） | 約 2n 次 → O(n) | 每次切一半，約 log n 層 → **O(log n)** |
| Fibonacci 兩個 call（p.30） | 指數成長（`fib(40)` 三億多次） | 最左邊那條路 `fib(n)`→`fib(n-1)`→…→`fib(1)`，n 層 → **O(n)** |
| Towers of Hanoi（p.26） | 2ⁿ - 1 步 → O(2ⁿ) | 每次 n 減 1，n 層 → **O(n)** |

Fibonacci 和 Hanoi 就是「呼叫很多次，但 stack 不深」的例子：時間是指數，空間只有 O(n)。

怎麼找最大深度：從第一次呼叫開始，**沿著 parameter 一路往 base case 走，數走幾步**。

- 每次 `n - 1` → 走 n 步 → O(n)
- 每次 `n / 2` → 走 log n 步 → O(log n)

結論：factorial 這種「從 1 乘到 n」**一條直線跑到底**的問題，用迴圈就好；課堂用它示範 recursion，是因為它最容易看出「一樣的問題，小一號」。等到 Towers of Hanoi 這種**自己套自己、還會分岔**的問題（第 8 節），用迴圈很難寫，recursion 的好處才明顯。

---

## 4. 會回傳值的 recursive method：sumOf（p.9–10）

題目：算 `1 + 2 + … + n`（[`SumOf.java`](../src/SumOf.java)）。

想法：`sumOf(n) = sumOf(n-1) + n`，base case `sumOf(1) = 1`。和 factorial 一模一樣的結構，只是 `*` 換成 `+`。

```java
public static int sumOf(int n) {
    int sum;
    if (n == 1) {
        sum = 1;                 // base case
    } else {
        sum = sumOf(n - 1) + n;  // recursive call
    }
    return sum;
}
```

回傳值在回程時一層一層組起來：

```text
sumOf(4) waits for sumOf(3)
  sumOf(3) waits for sumOf(2)
    sumOf(2) waits for sumOf(1)
      sumOf(1) = 1  (base case)
    sumOf(2) = 1 + 2 = 3
  sumOf(3) = 3 + 3 = 6
sumOf(4) = 6 + 4 = 10
```

`sumOf(100) = 5050`，和公式 `n(n+1)/2` 一樣。

### p.10：沒有 base case = logic error

- 沒寫 base case，或者 base case **永遠碰不到**，就會 **infinite recursion**（無限遞迴）。
- 這是 **logic error**：compiler 不會擋，要跑起來才會出事。
- 例子：`sumOf(0)` 違反「n > 0」的前提，0、-1、-2…永遠不會等於 1 → `StackOverflowError`。

```text
sumOf(0): StackOverflowError
sumNoBase(3): StackOverflowError
```

### 課堂：infinite loop 和 infinite recursion

老師講到停不下來的情況。兩種「停不下來」結果不一樣：

| | infinite loop（無限迴圈） | infinite recursion（無限遞迴） |
|---|---|---|
| 例子 | `while (true) { }`、`for (int i = 1; i > 0; i++)` 但 `i` 一直符合條件 | 沒有 base case，或 base case 碰不到（`sumOf(0)`） |
| stack | **不會變高**，一直用同一組變數 | 每次呼叫 **push 一個 frame**，一直往上疊 |
| 結果 | 程式**一直跑、卡住**，不會自己停，要手動按停止（Eclipse 的紅色方塊） | stack 滿了 → **`StackOverflowError`**，程式自己當掉 |
| 共同原因 | 停止條件寫錯，或變數沒有往停止條件靠近 | 同左 |

用白板的 program stack 來想：infinite recursion 就是 `m1`、`m2`、`m3`……一直 push、從來不 pop，疊到超過 stack 的大小，就是白板左下角紅字的 **Stack overflow**。

---

## 5. Trace：call stack 一層一層疊上去再拿下來（p.11–14）

> 這一節是課前先整理的（2026-12-01 上課講到 design guidelines 時寫的），上完 p.11–14 再補老師的說法。

### Program stack：method 互相呼叫、跳來跳去（課堂）

老師先不講 recursion，而是講**一般的 method 互相呼叫**時，程式怎麼「跳來跳去」。管這件事的就是 **program stack**（也叫 call stack、runtime stack）。

規則只有兩條：

1. **呼叫 method**：程式**跳進**那個 method 的第一行。跳之前，先在 stack 最上面 **push** 一個 activation record，記下這個 method 的 parameter、local variable，還有**做完要跳回哪一行**。
2. **method 結束（`return` 或走到 `}`）**：**pop** 最上面那個 record，程式**跳回**記下來的那一行，帶著回傳值繼續做。

所以「跳來跳去」其實很有規律：**往裡跳 = push，往回跳 = pop；永遠跳回最近一個還沒做完的 method**（後進先出）。

[`ProgramStack.java`](../src/ProgramStack.java)：`main` → `methodA` → `methodB` → `methodC`，都不是 recursion：

```java
public static void main(String[] args) {
    int result = methodA(5);          // 第 6 行
    ...
}
static int methodA(int a) {
    int b = methodB(a + 1);           // 第 13 行
    return b * 2;
}
static int methodB(int x) {
    int c = methodC(x);               // 第 20 行
    return c + 1;
}
static int methodC(int y) {
    return y * 10;                    // 最深處：在這裡印出 JVM 真正的 stack
}
```

```text
main: start
  methodA(5): start, calls methodB
    methodB(6): start, calls methodC
      methodC(6): deepest point, real stack (top first):
        methodC  (line 27)
        methodB  (line 20)
        methodA  (line 13)
        main  (line 6)
      methodC: return 60
    methodB: back from methodC, c = 60
  methodA: back from methodB, b = 61
main: back from methodA, result = 122
main: end
```

讀輸出：

- 中間那四行是用 `Thread.currentThread().getStackTrace()` 印出的 **JVM 真正的 program stack**，最上面是正在跑的 `methodC`，最下面是 `main`。
- 每一層後面的 **line 號碼，就是那一層「停在哪一行等」**：`methodB` 停在第 20 行等 `methodC`、`methodA` 停在第 13 行等 `methodB`、`main` 停在第 6 行等 `methodA`。這就是 activation record 裡的「回到哪裡」（return address）。
- 回傳值一路往回傳：`methodC` 回 60 → `methodB` 算 `60 + 1 = 61` → `methodA` 算 `61 * 2 = 122` → `main` 拿到 122。

stack 的變化：

```text
呼叫 methodA    呼叫 methodB    呼叫 methodC    C 結束         B 結束         A 結束
(push)          (push)          (push)          (pop)          (pop)          (pop)

                                ┌──────────┐
                ┌──────────┐    │ methodC  │    ┌──────────┐
┌──────────┐    │ methodB  │    ├──────────┤    │ methodB  │
│ methodA  │    ├──────────┤    │ methodB  │    ├──────────┤    ┌──────────┐
├──────────┤    │ methodA  │    ├──────────┤    │ methodA  │    │ methodA  │
│ main     │    ├──────────┤    │ methodA  │    ├──────────┤    ├──────────┤    ┌──────────┐
└──────────┘    │ main     │    ├──────────┤    │ main     │    │ main     │    │ main     │
                └──────────┘    │ main     │    └──────────┘    └──────────┘    └──────────┘
                                └──────────┘
```

**和 recursion 的關係**：recursion 用的是**同一套** program stack，只是疊上去的每一層剛好都是**同一個 method**（`fact(4)`、`fact(3)`、`fact(2)`……），每層的 parameter 不一樣。會一般 method 的跳法，就會 trace recursion。

### Program counter 和 register（課堂）

**Register（暫存器）**：CPU **裡面**幾個非常小、非常快的儲存格子，一格只放一個數字（例如一個位址或一個正在算的值）。它**不是**一顆小 CPU，而是 CPU 手邊的「便條紙」。比較：

| | 在哪裡 | 大小 | 速度 |
|---|---|---|---|
| Register | CPU 裡面 | 很少（幾十格） | 最快 |
| Memory（RAM，stack 和 heap 都在這裡） | CPU 外面 | 很大（GB） | 比較慢 |

**Program counter（PC，程式計數器）**：一個**特別用途的 register**，裡面放的是**下一個要執行的指令的位址**，也就是「程式現在跑到哪裡」。

- 名字有 counter，但它**不是在數總共跑了幾個指令**。叫 counter 是因為每跑完一個指令，它就自動 **+1**（往下一個指令走），像書籤一樣一直往後移。
- 遇到 `if` / 迴圈 / method 呼叫，PC 會被改成別的位址，程式就「跳」過去。

**PC 和 program stack 怎麼合作**（跳來跳去的真正機制）：

1. 呼叫 method 時：先把「呼叫完要回來的位址」（return address，就是 PC 本來要往下走的那個位址）**存進 stack** 的 activation record，再把 **PC 改成被呼叫 method 的第一行**，程式就跳進去了。
2. method `return` 時：從 stack 最上面那層把 return address **拿回來放進 PC**，pop 掉那一層，程式就跳回原本那一行的下一步。

一句話：**PC 記「現在跑到哪」，stack 記「等一下要回到哪」**。PC 只有一個，所以一定要用 stack 把每一層的回程位址存起來，不然跳進 `methodC` 之後就忘了怎麼回 `methodB`、`methodA`、`main`。

上面 `ProgramStack.java` 印出的 `line 20`、`line 13`、`line 6`，就是每一層存起來的「回到哪裡」，換成 Java 的行號給人看。

補充：JVM 也模仿這個設計，每個 thread 都有自己的 **pc register**（指向正在執行的 bytecode 指令）和自己的 **JVM stack**。

### 白板：Program stack、PC、LIFO、Stack overflow（課堂）

老師在白板左邊寫程式、右邊畫 stack，用紅色箭頭把「呼叫的那一行」連到 stack 上新疊出來的 frame。

**白板和 p.11–13 是同一個例子**：`main` 呼叫 `countDown(3)`，白板上的 `m1`、`m2`、`m3` 就是三次 `countDown` 呼叫：

| 白板 | 對應的呼叫 | `integer` | PC |
|---|---|---|---|
| `m3`（最上面） | `countDown(1)` | 1 | 正在跑，還沒有要回來的地方 |
| `m2` | `countDown(2)` | 2 | 4 |
| `m1` | `countDown(3)` | 3 | 4 |
| `main`（紅色） | `main` | — | 3 |

**左邊（程式）**：`main()` 有行號 1、2、3……，在第 3 行呼叫 `countDown(3)`；`countDown` 在第 4 行呼叫自己。

```text
 1  public static void main(String[] args) {
 2      ...
 3      countDown(3);                         <- main 停在這裡：PC = 3
 4  }

 1  public static void countDown(int integer) {
 2      System.out.println(integer);
 3      if (integer > 1)
 4          countDown(integer - 1);           <- 每一層 countDown 停在這裡：PC = 4
 5  } // end countDown
```

（行號依白板的 PC = 3、PC = 4 對齊 p.11 的程式。）

**右邊（program stack，旁邊寫 LIFO）**，由下往上：

```text
              ┌──────────────────┐
              │ m3  countDown(1) │   <- 最上面：正在跑的那一層
              ├──────────────────┤
              │ m2  countDown(2) │
              │ PC = 4           │
              ├──────────────────┤
              │ m1  countDown(3) │
              │ PC = 4           │
              ├──────────────────┤
              │ main             │   <- 紅色，最先放進去
              │ PC = 3           │
              └──────────────────┘
                Program Stack        LIFO
```

- 每一格是一個 **frame**（activation record），裡面寫的 **PC** 是「**回到這一層時要從哪一行繼續**」。例如 `main` 的 `PC = 3`：`main` 在第 3 行呼叫了 `countDown(3)`，等它做完，就回到第 3 行繼續。
- `m1`、`m2` 的 PC **都是 4**：因為它們是同一個 method `countDown`，都停在同一行（第 4 行的 recursive call）等；不一樣的只有 `integer`。
- `m3` 是 `countDown(1)`：印出 1 之後 `1 > 1` 不成立，不再呼叫，所以它不用記 PC，直接跑到第 5 行結束。
- 老師接著把 frame **從最上面開始一個一個打叉**，代表 return 時 pop：`m3` 最先結束 → `m2` → `m1` → 最後才是 `main`。最後放進去的最先拿出來，就是旁邊寫的 **LIFO**。
- 任何時候**只有最上面那個 frame 在跑**，下面的都停在自己的 PC 那一行等。
- 白板左下角的紅字 **Stack overflow**：stack 的大小是固定的，如果呼叫一層套一層一直往上疊、都不 return（通常是沒有 base case 的 recursion，或疊太深），stack 就滿了 → `StackOverflowError`（見下面 p.14）。
- 右下角寫了 **xⁿ**：應該是接著要回到 x 的 n 次方，用同一套 stack 去看 `powerRecursion` 一層一層疊上去（第 7 節的 trace）。

一步一步看（括號裡是那一層存的 PC）：

| 時間 | 發生什麼 | 印出 | stack（由下往上） |
|---|---|---|---|
| 1 | `main` 跑到第 3 行呼叫 `countDown(3)`，`main` 存 PC = 3 | | main(3) |
| 2 | `m1` = `countDown(3)`：印 3，第 4 行呼叫 `countDown(2)`，存 PC = 4 | `3` | main(3), m1(4) |
| 3 | `m2` = `countDown(2)`：印 2，第 4 行呼叫 `countDown(1)`，存 PC = 4 | `2` | main(3), m1(4), m2(4) |
| 4 | `m3` = `countDown(1)`：印 1，`1 > 1` 不成立，不再呼叫 | `1` | main(3), m1(4), m2(4), m3 |
| 5 | `m3` 結束 → pop，回到 `m2` 第 4 行，後面沒事 → 結束 | | main(3), m1(4), m2(4) |
| 6 | `m2` 結束 → pop，回到 `m1` 第 4 行，後面沒事 → 結束 | | main(3), m1(4) |
| 7 | `m1` 結束 → pop，回到 `main` 第 3 行，繼續往下 | | main(3) |
| 8 | `main` 結束 → pop，程式結束 | | （空） |

這個表就是 p.13 的 (a)–(g)（見下面「p.13」），也和上面 `ProgramStack.java` 印出的 `line 27 / 20 / 13 / 6` 是同一件事：每一層都記著自己停在哪一行。

#### 「m1 的 PC = 4」是什麼意思

白板上每個 frame 寫的 **PC = 數字**，意思是：**這個 method 跑到自己的第幾行時去呼叫了別的 method，所以先停在那一行等；別人做完之後，回到那一行繼續。**

以 `m1`（= `countDown(3)`）的 PC = 4 為例：

```text
 1  public static void countDown(int integer) {      integer = 3
 2      System.out.println(integer);                 印 3
 3      if (integer > 1)                             3 > 1 成立
 4          countDown(integer - 1);                  <- 跑到這裡，跳去 countDown(2)
 5  } // end countDown
```

1. `countDown(3)` 從第 1 行開始跑，印 3，跑到**第 4 行**遇到 `countDown(2)`。
2. 跳進 `countDown(2)` 之前，先在 `m1` 的 frame 記下「我停在第 4 行」→ **PC = 4**。
3. 程式跳進 `countDown(2)`（`m2`），`m1` 不動，在 stack 裡等。
4. `m2` 結束、pop 之後，程式看 `m1` 的 frame 寫著 4 → 回到第 4 行，把 `countDown(2)` 這個呼叫收尾，接著跑第 5 行 `}`，`m1` 也結束。

三個容易誤會的地方：

- **數字是行號，不是次數**：不是「跑了 4 次」，也不是「第 4 個 method」，而是「停在第幾行」。
- **每個 method 的行號各算各的**：`main` 的 PC = 3 是 `main` 自己的第 3 行，`m1` 的 PC = 4 是 `countDown` 自己的第 4 行，兩個數字沒有關係。`m1`、`m2` 都是 4，因為是同一個 method 停在同一行。
- **白板的寫法是簡化版**：真正的 CPU 存的是「呼叫那一行的**下一個**指令」的位址（return address），回來時才會往下跑，不會再呼叫一次 `countDown`。白板寫「停在第 4 行」比較好懂，意思一樣：回到第 4 行收尾，再往下走。

這也解釋了 Week 9 的 **exception stack trace**：程式出錯時印出的 `at methodC(...)`、`at methodB(...)`、`at main(...)` 那一串，就是出錯當下的 program stack，從最上面一路列到 `main`。

### 先記三句話

1. **Trace** = 用紙筆一步一步模擬程式怎麼跑：現在在哪一層、這一層的變數是多少、下一步跳到哪裡。
2. **呼叫 method 就 push，method 結束就 pop。** 管這件事的是 **call stack**，它就是 Week 11 的 Stack，後進先出（LIFO）。
3. 每一層呼叫都有**自己的一份**變數（放在自己的 activation record 裡），互不干擾。

### Trace 的方法（每一步都問這四個問題）

1. 現在是**哪一層**？（`fact(4)`？`fact(3)`？）
2. 這一層的 **parameter 是多少**？
3. 有沒有碰到 **base case**？
   - 沒有 → 執行到 recursive call，**這一層停在這一行等**，push 新的一層。
   - 有 → 直接得到答案，pop 這一層，答案交回給下面那一層。
4. 答案回來後，**這一層還剩什麼要做**？（`fact` 還要乘 `n`；p.11 的 `countDown` 什麼都不剩）

### 用 fact(4) 練習：call stack 的變化

（以 `RecursiveExample.fact` 為例，stack 由下往上疊，最上面是正在跑的那一層）

```text
步驟 1          步驟 2          步驟 3          步驟 4          (base case)
main 呼叫       fact(4) 停在    fact(3) 停在    fact(2) 停在    fact(1)
fact(4)         n*fact(3)       n*fact(2)       n*fact(1)       直接 return 1

                                                                ┌──────────┐
                                                ┌──────────┐    │ fact(1)  │
                                ┌──────────┐    │ fact(2)  │    │ n = 1    │
                ┌──────────┐    │ fact(3)  │    │ n = 2    │    ├──────────┤
┌──────────┐    │ fact(4)  │    │ n = 3    │    ├──────────┤    │ fact(2)  │
│ fact(4)  │    │ n = 4    │    ├──────────┤    │ fact(3)  │    ├──────────┤
│ n = 4    │    ├──────────┤    │ fact(4)  │    ├──────────┤    │ fact(3)  │
├──────────┤    │ main     │    ├──────────┤    │ fact(4)  │    ├──────────┤
│ main     │    └──────────┘    │ main     │    ├──────────┤    │ fact(4)  │
└──────────┘                    └──────────┘    │ main     │    ├──────────┤
                                                └──────────┘    │ main     │
                                                                └──────────┘
```

接著一層一層 pop，答案往下傳：

| 步驟 | pop 哪一層 | 回傳值 | 交給誰、它接著做什麼 |
|---|---|---|---|
| 5 | `fact(1)` | `1` | `fact(2)`：`2 * 1 = 2` |
| 6 | `fact(2)` | `2` | `fact(3)`：`3 * 2 = 6` |
| 7 | `fact(3)` | `6` | `fact(4)`：`4 * 6 = 24` |
| 8 | `fact(4)` | `24` | `main`：印出 `24` |

stack 最高的時候有 5 層（`main` + 4 層 `fact`）。`fact(n)` 最多會疊 n 層，這就是 p.14 說 recursion 比迴圈吃記憶體的原因。

### 每一層的變數是分開的

stack 最高時同時有四個 `n`：4、3、2、1。它們名字一樣，但**住在不同的 activation record**，所以 `fact(1)` 的 `n = 1` 不會把 `fact(4)` 的 `n` 改掉。答案回到 `fact(4)` 時，它的 `n` 還是 4，才能算 `4 * 6`。

### activation record 裡有什麼（p.13 預習）

| 欄位 | 以 `fact(3)` 為例 |
|---|---|
| parameter | `n = 3` |
| local variable | （`fact` 沒有；`fact2` 的話就是 `f`、`i`） |
| 回到哪裡（return address） | 回到 `fact(4)` 裡 `n * fact(3)` 那一行，拿到答案繼續乘 |

### 新年倒數的 call stack

`countDown(10)` 會疊到 10 層 `countDown` 再一層層 pop。數字是**在 push 的時候印的**（往下的路上），pop 的時候每一層都沒事做了，直接結束。全部 pop 完回到 `main`，才印 `Happy New Year!`。

### Trace 常考的題型（預習）

- 給一段 recursive method 和輸入，問**印出什麼**、**順序是什麼**。關鍵：print 在 recursive call 的前面還是後面（第 6 節）。
- 問**總共呼叫幾次**、**stack 最深幾層**。`fact(n)`：呼叫 n 次、最深 n 層（不算 `main`）。
- 問**回傳值**：把每一層「停在哪一行、等什麼」寫下來，從 base case 一路往回代。

p.11 換了一個 `countDown` 寫法：**先印，再判斷要不要繼續**（`if (integer > 1)`）。結果和 p.6 一樣，但程式比較短。

### p.12：箭頭 1–6 的順序

`main` 呼叫 `countDown(3)` 後：

| 箭頭 | 發生什麼事 |
|---|---|
| 1 | `main` → `countDown(3)`，印出 3 |
| 2 | `countDown(3)` → `countDown(2)`，印出 2 |
| 3 | `countDown(2)` → `countDown(1)`，印出 1；`1 > 1` 不成立，不再呼叫 |
| 4 | `countDown(1)` 結束，回到 `countDown(2)` 呼叫它的地方 |
| 5 | `countDown(2)` 結束，回到 `countDown(3)` |
| 6 | `countDown(3)` 結束，回到 `main` |

重點：每一層結束後都是**回到「呼叫它的那一行」的下一步**繼續做，不是回到最開頭。

### p.13：activation record 和 call stack

每次呼叫 method，Java 會建一個 **activation record**（也叫 stack frame），裡面記著：

- 這一層的 **parameter 和 local variable**（例如 `integer: 2`）
- **回到哪裡**（return to calling point，回到 `main` 還是回到上一層 `countDown`）

這些 record 放在 **call stack** 上，就是 Week 11 學的 **Stack：後進先出（LIFO）**：

- 呼叫 = **push** 一個新的 record 到最上面
- 結束 = **pop** 最上面的 record，回到下面那一層

p.13 的 (a)–(g) 就是 stack 的樣子：`main` → 疊上 `countDown(3)` → 疊上 `countDown(2)` → 疊上 `countDown(1)`（最高）→ 拿掉 `(1)` → 拿掉 `(2)` → 拿掉 `(3)` → 只剩 `main`。

#### 圖上每一格怎麼讀

每一格是一個 frame，寫了三樣東西：

| 圖上寫的 | 意思 | 白板的說法 |
|---|---|---|
| `countDown(2):` | 這是哪一次呼叫 | `m2` |
| `integer: 2` | 這一層**自己的** parameter | （白板沒寫） |
| `Return to calling point in ...` | 做完要回到哪裡 | **PC**（`main` 是 3，`countDown` 是 4） |

顏色：**白底藍框、最上面那格** = 正在跑的那一層；**灰色**那幾格 = 停在自己的 PC 那一行等。

#### (a)–(g) 一步一步

行號用白板那一段（`main` 第 3 行呼叫 `countDown(3)`；`countDown` 第 4 行呼叫自己）：

| 圖 | stack（由下往上，**粗體** = 正在跑；括號 = 存的 PC） | 這一步發生什麼 | 印出 | p.12 箭頭 |
|---|---|---|---|---|
| (a) | **`main`** | 程式剛開始，準備在第 3 行呼叫 `countDown(3)` | | |
| (b) | `main`(3)、**`countDown(3)`** | push：`integer: 3`，return to calling point in **main**（`main` 存 PC = 3）。印 3；`3 > 1` 成立 → 第 4 行要呼叫 `countDown(2)` | `3` | 1 |
| (c) | `main`(3)、`countDown(3)`(4)、**`countDown(2)`** | push：`integer: 2`，return to calling point in **countDown**（`countDown(3)` 存 PC = 4）。印 2；`2 > 1` 成立 → 繼續呼叫 | `2` | 2 |
| (d) | `main`(3)、`countDown(3)`(4)、`countDown(2)`(4)、**`countDown(1)`** | push：`integer: 1`（`countDown(2)` 存 PC = 4）。印 1；`1 > 1` **不成立** → 不再呼叫（base case）。**stack 最高** | `1` | 3 |
| (e) | `main`(3)、`countDown(3)`(4)、**`countDown(2)`** | `countDown(1)` 結束 → pop。回到 `countDown(2)` 的 PC = 4，它的 `integer` 還是 2；第 4 行之後沒事 → 準備結束 | | 4 |
| (f) | `main`(3)、**`countDown(3)`** | `countDown(2)` 結束 → pop。回到 `countDown(3)` 的 PC = 4；後面沒事 → 準備結束 | | 5 |
| (g) | **`main`** | `countDown(3)` 結束 → pop。回到 `main` 的 PC = 3，繼續跑 `main` 後面的程式 | | 6 |

(d) 那一刻就是白板上畫的樣子：`main`(PC = 3)、`m1`(PC = 4)、`m2`(PC = 4)、`m3` 在最上面。

#### 五個重點

1. **(a)→(d) 一路 push，(d)→(g) 一路 pop**：圖先變高再變矮，就是 **LIFO**。`countDown(1)` 最後放進去，最先拿出來（白板從上往下打叉）。
2. **數字都在 push 的時候印**：`println` 寫在 recursive call **前面**，所以 (b)(c)(d) 各印一個；(e)(f)(g) 什麼都沒印，只是一層層收尾。如果把 `println` 搬到 recursive call **後面**，就會在 (e)(f)(g) 才印，順序變成 1、2、3（和第 6 節「用最後一個元素」同一個道理）。
3. **每一層的 `integer` 是分開的**：(d) 時 stack 上同時有三個 `integer`（3、2、1）。到 (e) 時 `countDown(2)` 那格還是 `integer: 2`，沒被 `countDown(1)` 改掉，因為它們在不同的 frame。
4. **「Return to calling point」就是 PC**：
   - `countDown(3)` 寫 **in main**：呼叫它的是 `main`，回到 `main` 第 3 行（PC = 3）。
   - `countDown(2)`、`countDown(1)` 寫 **in countDown**：呼叫它們的是上一層 `countDown`，回到 `countDown(integer - 1);` 那一行（PC = 4）。
   - 圖上只寫「in countDown」而不寫「in countDown(3)」，因為程式碼是同一份，回到的是**同一行**；差別只在回到**哪一個 frame**（哪一份 `integer`）。
5. **(b)–(g) 就是 p.12 的箭頭 1–6**：p.12 是「程式碼 + 箭頭」的畫法，p.13 是同一件事的「stack」畫法。箭頭往下跳 = push，箭頭往回跳 = pop。

[`CountDown.java`](../src/CountDown.java) 把 push / pop 印出來：

```text
push countDown(3)  -> display 3
  push countDown(2)  -> display 2
    push countDown(1)  -> display 1
    pop  countDown(1)  return to caller
  pop  countDown(2)  return to caller
pop  countDown(3)  return to caller
back in main
```

注意每一層都有**自己的** `integer`。`countDown(2)` 裡的 `integer` 是 2，不會被 `countDown(1)` 改掉，因為它們在不同的 activation record。

### p.14：recursion 比較吃記憶體 → stack overflow

- 一般來說 recursion 比迴圈**用更多記憶體**，因為每一次呼叫都多一個 activation record；迴圈只用同一組變數。
- Stack 的空間有限，疊太多層就 **stack overflow**，Java 丟 `StackOverflowError`。
- 兩個常見原因：**infinite recursion**（沒有 base case 或碰不到），或者**問題太大**（就算有 base case，層數也太多）。

我的電腦上大約疊到 19,000 到 28,000 層左右就爆了（數字會隨 JVM、每層 frame 多大和 `-Xss` 設定改變）。所以 `sumOf(100000)` 就算邏輯正確也會 overflow，這種情況用迴圈比較好。p.14 和記憶體（空間複雜度）的詳細整理在第 11 節。

`StackOverflowError` 是 `Error` 不是 `Exception`（Week 9 學過），一般不應該 catch 它，而是修好程式；範例裡 catch 只是為了示範。

---

## 6. 用 recursion 印出 array（p.15–16）

[`DisplayArray.java`](../src/DisplayArray.java) 三種拆法，parameter 都是 `(array, first, last)`，代表「要處理 `array[first]` 到 `array[last]` 這一段」：

| 拆法 | 這一層做什麼 | 小一號的問題 | base case |
|---|---|---|---|
| **用第一個元素**（p.15 上） | 先印 `array[first]` | `first + 1` 到 `last` | `first == last` 時不再呼叫 |
| **用最後一個元素**（p.15 下） | 先處理 `first` 到 `last - 1`，**再**印 `array[last]` | `first` 到 `last - 1` | `first > last`（空的一段，什麼都不做） |
| **用中間元素**（p.16） | 切成兩半 | `first..mid` 和 `mid+1..last`（**兩個** recursive call） | `first == last`（只剩一個） |

三個都印出 `2 4 6 8 10`。

「用最後一個元素」那個很值得想：**recursive call 寫在 print 前面**，所以要等前面全部印完才印最後一個，順序還是從頭到尾。如果把兩行對調（先印 `array[last]` 再遞迴），就變成倒著印：

```text
backward      : 10 8 6 4 2
```

這說明 **print 放在 recursive call 前面還是後面，結果完全不同**：放前面 = 往下的路上做；放後面 = 回程時做。

### Trace：array `{2, 4, 6}`（first = 0，last = 2）

**用第一個元素**（先印，再遞迴）：印的動作在**往下**的路上。

```text
displayFirst(0, 2): 印 array[0] = 2，0 < 2 → 呼叫 displayFirst(1, 2)
  displayFirst(1, 2): 印 array[1] = 4，1 < 2 → 呼叫 displayFirst(2, 2)
    displayFirst(2, 2): 印 array[2] = 6，2 < 2 不成立 → 不再呼叫，結束
  displayFirst(1, 2) 結束（沒有剩下的事）
displayFirst(0, 2) 結束
輸出：2 4 6
```

**用最後一個元素**（先遞迴，再印）：一路往下**什麼都沒印**，印的動作全在**回程**。

```text
displayLast(0, 2): 0 <= 2 → 先呼叫 displayLast(0, 1)，停在這行等（PC 記在這）
  displayLast(0, 1): 0 <= 1 → 先呼叫 displayLast(0, 0)，停著等
    displayLast(0, 0): 0 <= 0 → 先呼叫 displayLast(0, -1)，停著等
      displayLast(0, -1): 0 <= -1 不成立 → 什麼都不做，結束（base case）
    回到 displayLast(0, 0)：印 array[0] = 2
  回到 displayLast(0, 1)：印 array[1] = 4
回到 displayLast(0, 2)：印 array[2] = 6
輸出：2 4 6
```

stack 最高的時候（`displayLast(0, -1)` 那一刻）有 4 層 `displayLast` + `main`，而且**一個數字都還沒印**。每一層都停在「呼叫完要印 `array[last]`」那一行，pop 回來時才一個一個印，所以最先印的是最底層（`last = 0`）的 2。

**用中間元素**（切兩半）：`{2, 4, 6}`，`mid = (0 + 2) / 2 = 1`

```text
displayMiddle(0, 2): mid = 1 → 左半 (0, 1)，再右半 (2, 2)
  displayMiddle(0, 1): mid = 0 → 左半 (0, 0)，再右半 (1, 1)
    displayMiddle(0, 0): first == last → 印 2
    displayMiddle(1, 1): first == last → 印 4
  displayMiddle(2, 2): first == last → 印 6
輸出：2 4 6
```

一層呼叫兩次，畫出來是一棵樹，但深度只有約 log₂ n 層（見第 3 節空間複雜度）。

「用中間元素」是 divide and conquer 的雛形，下週的 merge sort、binary search 都是這樣切一半。

### 空陣列的差別（自己測的）

```text
last element  : (prints nothing, OK)
first element : ArrayIndexOutOfBoundsException
middle element: ArrayIndexOutOfBoundsException (mid = (0 + -1) / 2 = 0)
```

只有「用最後一個元素」的版本 base case 是「空的就不做」，所以空陣列安全。另外兩個都假設至少有一個元素。

---

## 7. x 的 n 次方（p.17）

### 課堂練習：把迴圈改成 recursion

老師先給迴圈版，再問怎麼改成 recursion：

```java
long prod = 1;
for (int i = 1; i <= n; i++)
    prod *= x;
```

改寫的想法和 factorial 一樣：**x^n = x 乘上「小一號的同一個問題」x^(n-1)**。

```text
x^n = 1               n = 0      (base case)
      x * x^(n - 1)   n >= 1     (recursive case)
```

| 迴圈版 | recursion 版 |
|---|---|
| `prod = 1`（起始值） | base case：`n == 0` 時 `return 1` |
| 每圈 `prod *= x` | 每層 `x * powerRecursion(x, n - 1)` |
| `i` 從 1 跑到 n | `n` 從 n 減到 0 |

### 我第一次寫的版本（編譯不會過）

```java
public static void powerRecursion(int x, int n) {
    if (n = 0) return 1;
    else return x *  powerRecursion(x, n-1);
}
```

想法對，但 `javac` 報 4 個 error，來自兩個錯：

1. **回傳型別寫成 `void`**：`void` 代表不回傳值，但裡面有 `return 1`；而且 `void` 沒有值，不能拿來乘（`'void' type not allowed here`）。要改成 `long`。
2. **`if (n = 0)` 要寫 `n == 0`**：`=` 是指定，`==` 才是比較。`if` 裡一定要是 `boolean`，所以報 `int cannot be converted to boolean`。

### 修正版

（Eclipse 練習版放在 `eclipse-work/Week12/src/week12/Power.java`，和迴圈版 `powerLoop` 放在一起；本 repo [`Power.java`](../src/Power.java) 的 `powerSimple` 是同一個寫法）

```java
public static long powerRecursion(int x, int n) {
    if (n == 0)                              // base case：x^0 = 1
        return 1;
    else
        return x * powerRecursion(x, n - 1); // x^n = x * x^(n-1)
}
```

```text
2^10 loop      = 1024
2^10 recursion = 1024
3^4  recursion = 81
5^0  recursion = 1
```

### Trace：powerRecursion(2, 3)

```text
powerRecursion(2, 3) = 2 * powerRecursion(2, 2)    <- 停在這行等
  powerRecursion(2, 2) = 2 * powerRecursion(2, 1)
    powerRecursion(2, 1) = 2 * powerRecursion(2, 0)
      powerRecursion(2, 0) = 1                     <- base case
    powerRecursion(2, 1) = 2 * 1 = 2
  powerRecursion(2, 2) = 2 * 2 = 4
powerRecursion(2, 3) = 2 * 4 = 8
```

stack 最深 4 層（n = 3, 2, 1, 0）。

### 複雜度和要注意的地方

| | 迴圈 `powerLoop` | recursion `powerRecursion` |
|---|---|---|
| 時間 | O(n)，乘 n 次 | O(n)，呼叫 n + 1 次 |
| 空間 | O(1) | O(n)，stack 疊 n + 1 層 |

- **n 是負數**：`n - 1` 永遠碰不到 0 → `StackOverflowError`（和 `fact(0)` 同一種問題）。
- **用 `long` 回傳**：`int` 到 2^31 就 overflow；`long` 可以到 2^62。

### p.17 更快的寫法：每次砍一半

上面那種一次減 1 要乘 n 次。p.17 更聰明：**每次把 n 砍一半**。

- n 是偶數：`x^n = (x^(n/2))²`
- n 是奇數：`x^n = x · (x^((n-1)/2))²`
- `x^0 = 1`（base case）

例如 `2^10 = (2^5)²`，`2^5 = 2·(2^2)²`，`2^2 = (2^1)²`，`2^1 = 2·(2^0)²`。只要幾層。

[`Power.java`](../src/Power.java) 數乘法次數：

```text
2^10 = 1024                 simple: 10 mults, halving:  6 mults, same? true
2^32 = 4294967296           simple: 32 mults, halving:  7 mults, same? true
2^62 = 4611686018427387904  simple: 62 mults, halving: 11 mults, same? true
```

n 每次減半 → 大約 `log₂ n` 層。寫程式時關鍵是**半次方只算一次，存進變數**：

```java
long half = power(x, n / 2);   // 奇數時 n / 2 在 int 除法下就是 (n-1)/2
return (n % 2 == 0) ? half * half : x * half * half;
```

如果寫成 `power(x, n/2) * power(x, n/2)`，每層呼叫兩次，就白砍一半了。

---

## 8. Towers of Hanoi：困難問題的簡單解法（p.18–28）

### 規則（p.19）

三根柱子，盤子一開始全在第 1 根，大的在下。目標：全部移到第 3 根。

1. 一次只能移**一個**盤子，而且只能拿**最上面**那個。
2. **大盤子不能放在小盤子上面**。
3. 第 2 根柱子可以暫放，只要遵守上面兩條。

### 3 個盤子的解（p.20–22）

[`TowersOfHanoi.java`](../src/TowersOfHanoi.java) 跑出來的 7 步，和 p.22 列的一模一樣（disk 1 是最小的）：

```text
  move 1: disk 1 from pole 1 to pole 3
  move 2: disk 2 from pole 1 to pole 2
  move 3: disk 1 from pole 3 to pole 2
  move 4: disk 3 from pole 1 to pole 3
  move 5: disk 1 from pole 2 to pole 1
  move 6: disk 2 from pole 2 to pole 3
  move 7: disk 1 from pole 1 to pole 3
```

### Recursive 的想法（p.23–24）：請朋友幫忙

要搬 n 個盤子：

- 請一個朋友先把**上面 n-1 個**搬走；他又請另一個朋友搬 n-2 個……一直到只剩 1 個（直接搬，base case）。
- 每個朋友做完就通知上一個人。

p.24 的四張圖就是三步：

1. (a)→(b)：上面 n-1 個從 1 搬到 **2**（借 3 暫放）
2. (b)→(c)：最大那個從 1 直接搬到 **3**
3. (c)→(d)：那 n-1 個從 2 搬到 **3**（借 1 暫放）

### 演算法（p.25–26）

```java
public static void solveTowers(int numberOfDisks, int startPole, int tempPole, int endPole) {
    if (numberOfDisks == 1) {
        // 直接把盤子從 startPole 移到 endPole
    } else {
        solveTowers(numberOfDisks - 1, startPole, endPole, tempPole); // n-1 個先讓開，暫放到 tempPole
        // 把最底下的盤子從 startPole 移到 endPole
        solveTowers(numberOfDisks - 1, tempPole, startPole, endPole); // n-1 個再搬回最大那個上面
    }
}
```

最容易搞混的是**每次呼叫時三根柱子的角色互換**：

- 第一個 call：目的地變成 `tempPole`，所以參數順序是 `(start, end, temp)`，原本的 end 變成暫放的柱子。
- 第二個 call：起點變成 `tempPole`，原本的 start 變成暫放的柱子。

### 先熱身：2 個盤子

只有 2 個盤子（小的 disk 1 在上，大的 disk 2 在下），從 1 搬到 3：

1. 小的 1 → **2**（先讓開，暫放）
2. 大的 1 → **3**（最底下的直接到終點）
3. 小的 2 → **3**（疊回大的上面）

這三步就是演算法的三行：「上面的先讓開 → 最大的過去 → 上面的再疊回來」。3 個、4 個……n 個盤子都是同一招，只是「上面的」從 1 個變成 n-1 個。

### Trace：solveTowers(3, 1, 2, 3) 的呼叫樹

參數順序是 `(盤子數, start, temp, end)`。每一個 `move` 都標上它是 p.22 的第幾步：

```text
solveTowers(3, 1, 2, 3)                      3 個從 1 到 3（借 2）
├─ solveTowers(2, 1, 3, 2)                   上面 2 個先從 1 到 2（借 3）
│  ├─ solveTowers(1, 1, 2, 3)  → 第 1 步：disk 1  1 → 3
│  ├─ move                     → 第 2 步：disk 2  1 → 2
│  └─ solveTowers(1, 3, 1, 2)  → 第 3 步：disk 1  3 → 2
├─ move                        → 第 4 步：disk 3  1 → 3   ← 最大的過去
└─ solveTowers(2, 2, 1, 3)                   那 2 個再從 2 到 3（借 1）
   ├─ solveTowers(1, 2, 3, 1)  → 第 5 步：disk 1  2 → 1
   ├─ move                     → 第 6 步：disk 2  2 → 3
   └─ solveTowers(1, 1, 2, 3)  → 第 7 步：disk 1  1 → 3
```

讀這棵樹：

- **由上往下、由左往右**讀，就是實際搬的順序，剛好是 p.22 的 7 步。
- 第 4 步（最大的 disk 3）剛好在**正中間**：前 3 步是「讓開」，後 3 步是「疊回來」。
- 每往下一層，**三根柱子的角色就換一次**：`(1, 2, 3)` → 左邊子問題變 `(1, 3, 2)`、右邊子問題變 `(2, 1, 3)`。
- `solveTowers` 一共被呼叫 7 次，跟步數一樣（每次呼叫剛好搬一個盤子）。
- 同一時間 stack 上最多只有 3 層 `solveTowers`（樹的高度 = 盤子數 n）→ 空間 O(n)，但時間是 2ⁿ - 1 步。

### 用 program stack 看第 1 步之前

```text
┌───────────────────────────┐
│ solveTowers(1, 1, 2, 3)   │  <- 正在跑：搬 disk 1 從 1 到 3
├───────────────────────────┤
│ solveTowers(2, 1, 3, 2)   │  停在「第一個 recursive call」那行等
├───────────────────────────┤
│ solveTowers(3, 1, 2, 3)   │  停在「第一個 recursive call」那行等
├───────────────────────────┤
│ main                      │
└───────────────────────────┘
```

`solveTowers(1, ...)` 搬完 pop 掉，回到 `solveTowers(2, ...)` 的 PC，接著執行「搬 disk 2」（第 2 步），再呼叫第二個 recursive call……和白板上 `m1`、`m2`、`m3` 的跳法一樣。

自己寫的時候不用去想 n-1 個「怎麼搬」，**相信 recursive call 會做好**，只要確定：大問題 = 小問題 + 一步 + 小問題，而且有 base case。這就是 p.18 標題「困難問題的簡單解法」的意思。

### 要搬幾步（p.27–28）

p.27–28 在回答一個問題：**n 個盤子，總共要搬幾步？** 講義用四個步驟：列式子 → 算幾個值 → 猜公式 → 證明，最後得到 big-O。

#### 步驟 1：從演算法列出式子（p.27 上）

設 **`m(n)` = 搬 n 個盤子需要的步數**。看 p.26 演算法的三行：

| 演算法這一行 | 要幾步 |
|---|---|
| `solveTowers(n-1, start, end, temp)`：上面 n-1 個先讓開 | `m(n-1)` |
| 把最底下那個從 start 搬到 end | `1` |
| `solveTowers(n-1, temp, start, end)`：n-1 個疊回來 | `m(n-1)` |

三行加起來：

```text
m(n) = m(n-1) + 1 + m(n-1)
     = 2·m(n-1) + 1
```

再加上 base case：只有 1 個盤子直接搬，`m(1) = 1`。

這種「用小一號的自己來定義自己」的式子叫 **recurrence relation**（遞迴關係式），它和 recursive method 長得一樣：有 base case，也有 recursive case。

#### 步驟 2：算幾個值（p.27 左下）

從 `m(1)` 一路代進去：

| n | 怎麼算 | m(n) |
|---|---|---|
| 1 | base case | 1 |
| 2 | 2·1 + 1 | 3 |
| 3 | 2·3 + 1 | 7 |
| 4 | 2·7 + 1 | 15 |
| 5 | 2·15 + 1 | 31 |
| 6 | 2·31 + 1 | 63 |

#### 步驟 3：猜公式（p.27 右下，conjecture）

1、3、7、15、31、63 每一個都是「**2 的次方再減 1**」：2−1、4−1、8−1、16−1、32−1、64−1。所以猜：

```text
m(n) = 2ⁿ − 1
```

**conjecture** 的意思是「猜想」：從幾個例子看出規律，但還沒證明一定對。

#### 步驟 4：證明（proved by induction）

講義只寫「用數學歸納法證明」，沒有寫過程。數學歸納法（**mathematical induction**）的兩步和 recursion 一樣：

1. **Base case**：n = 1 時對。`m(1) = 1`，`2¹ − 1 = 1` ✓
2. **Inductive step**：假設 n = k 時對（`m(k) = 2ᵏ − 1`），證明 n = k+1 也對：

```text
m(k+1) = 2·m(k) + 1            ← 用遞迴式
       = 2·(2ᵏ − 1) + 1        ← 代入假設
       = 2ᵏ⁺¹ − 2 + 1
       = 2ᵏ⁺¹ − 1  ✓
```

n = 1 對 → n = 2 對 → n = 3 對 → ……一直推下去，所有 n 都對。（像骨牌：第一張會倒，而且每一張倒都會推倒下一張。）

**另一種推法：把式子一直展開**（不用先猜）

```text
m(n) = 2·m(n-1) + 1
     = 2·(2·m(n-2) + 1) + 1          = 4·m(n-2) + 2 + 1
     = 4·(2·m(n-3) + 1) + 2 + 1      = 8·m(n-3) + 4 + 2 + 1
     ...
     = 2ⁿ⁻¹·m(1) + 2ⁿ⁻² + ... + 4 + 2 + 1
     = 2ⁿ⁻¹ + 2ⁿ⁻² + ... + 4 + 2 + 1
     = 2ⁿ − 1
```

最後一行是等比級數：1 + 2 + 4 + … + 2ⁿ⁻¹ = 2ⁿ − 1（例如 1 + 2 + 4 = 7 = 2³ − 1）。

程式也驗證了 1 到 10 都對（[`TowersOfHanoi.java`](../src/TowersOfHanoi.java)）：

```text
m(1) = 1   2^1 - 1 = 1
m(5) = 31   2^5 - 1 = 31
m(10) = 1023   2^10 - 1 = 1023
```

#### p.28：所以是 O(2ⁿ)，exponential

- big-O 只看 n 很大時**長多快**，常數 `−1` 可以丟掉：`2ⁿ − 1` → **O(2ⁿ)**。
- 講義寫成 `O(2n)` 是 PDF 把上標弄掉了，**一定是 2 的 n 次方**。兩個差非常多：

| n | 2n（linear，線性） | 2ⁿ − 1（exponential，指數） |
|---|---|---|
| 3 | 6 | 7 |
| 10 | 20 | 1,023 |
| 20 | 40 | 1,048,575 |
| 30 | 60 | 1,073,741,823 |
| 64 | 128 | 18,446,744,073,709,551,615 |

- **Exponential 的感覺**：每多 **1 個**盤子，步數就**翻倍**（再多 1 步）。從 `m(n) = 2·m(n-1) + 1` 也看得出來。
- 64 個盤子要 2⁶⁴ − 1 ≈ 1.8 × 10¹⁹ 步；就算一秒搬一個，也要大約 5,800 億年。
- 這**不是程式寫得不好**，是**問題本身**就至少要這麼多步（最大的盤子要動一次，上面 n-1 個要搬走再搬回來），換成迴圈也一樣。這就是 p.18 的「困難問題的簡單解法」：程式很短，但工作量本來就是指數。
- 同理，`solveTowers` 每次呼叫剛好搬一個盤子，所以**呼叫次數也是 2ⁿ − 1**；但 stack 最深只有 n 層，空間是 **O(n)**（第 3 節）。

#### 拿來對照 Fibonacci（p.29–31）

| | Hanoi | Fibonacci（兩個 call） |
|---|---|---|
| 遞迴式 | `m(n) = 2·m(n-1) + 1` | `F(n) = F(n-1) + F(n-2)`，兩個 call |
| 時間 | O(2ⁿ) | 也是指數成長 |
| 能不能變快 | **不能**，每一步都是真的要搬 | **能**，重複算的部分用迴圈或 memo 就變 O(n) |

---

## 9. Fibonacci：簡單問題的爛解法（p.29–31）

數列：1, 1, 2, 3, 5, 8, 13, …，每一項是前兩項相加。

p.30 的 recursive 寫法看起來很漂亮：

```java
public static long fib(int n) {
    if (n <= 1) {
        return 1;
    }
    return fib(n - 1) + fib(n - 2);   // 注意：兩個 recursive call
}
```

問題就出在**兩個 recursive call**。p.31 (a) 畫出 `F6` 的呼叫樹：同一個值被算了很多次。[`Fibonacci.java`](../src/Fibonacci.java) 實際數出來：

```text
F6 computed 1 time(s)
F5 computed 1 time(s)
F4 computed 2 time(s)
F3 computed 3 time(s)
F2 computed 5 time(s)
F1 computed 8 time(s)
F0 computed 5 time(s)
fib(6) = 13, total calls = 25
```

和 p.31 一樣：F2 算 5 次、F3 算 3 次、F4 算 2 次。n 變大時爆炸得很快：

```text
n=10  two-call recursion: 177 calls          memo: 19 calls
n=20  two-call recursion: 21,891 calls       memo: 39 calls
n=30  two-call recursion: 2,692,537 calls    memo: 59 calls
n=40  two-call recursion: 331,160,281 calls  memo: 79 calls
```

`fib(40)` 要三億多次呼叫（我的電腦約半秒），`fib(50)` 就要等很久。呼叫次數也是 exponential 成長。

p.31 (b) 才是正確的想法：**從小算到大，每個只算一次**（F0 → F1 → F2 → … → F6）。兩種改法：

- **迴圈**：只記前兩個數，一路往上加（`fibLoop`）。
- **Memoization**（記憶化）：還是 recursion，但把算過的答案存進陣列，下次直接拿（`fibMemo`，`fib(40)` 只要 79 次呼叫）。

### Hanoi vs Fibonacci：兩個都 exponential，差在哪？

| | Towers of Hanoi | Fibonacci（兩個 call 版本） |
|---|---|---|
| 呼叫次數 | O(2ⁿ) | 也是指數成長 |
| 有沒有重複算 | **沒有**，每一步都是真的要搬 | **有**，同一個 F(k) 算很多次 |
| 能不能變快 | 不能，問題本身就要 2ⁿ - 1 步 | 能，迴圈或 memo 就變 O(n) |
| 講義的評價 | 困難問題的**簡單**解法 | 簡單問題的**爛**解法 |

結論：**recursion 寫起來簡潔，不代表跑起來有效率**。看到一個 method 裡有多個 recursive call，就要檢查小問題有沒有重疊。

另外，講義用 `F0 = F1 = 1`。很多數學課本是 `F0 = 0, F1 = 1`（0, 1, 1, 2, 3, 5…），考試看清楚題目的定義。

---

## 10. Tail recursion 和 indirect recursion（p.32–33）

### Tail recursion（p.32）

**Recursive call 是 method 最後一個動作**，呼叫回來之後沒有別的事要做。

p.32 的 `countDown`：`if (integer >= 1) { 印出; countDown(integer - 1); }`，遞迴呼叫在最後 → tail recursion。

對照：

| method | 是 tail recursion 嗎？ | 原因 |
|---|---|---|
| p.32 `countDown` | 是 | call 之後沒事了 |
| `fact`：`return n * fact(n - 1);` | **不是** | call 回來後還要乘 `n` |
| p.15 用最後一個元素 | **不是** | call 回來後還要印 `array[last]` |

講義說 tail recursion 就是「換個參數值再呼叫一次」，所以很容易改成迴圈：參數的變化變成迴圈的更新。

```java
while (integer >= 1) {
    System.out.print(integer + " ");
    integer = integer - 1;   // 原本的 countDown(integer - 1)
}
```

factorial 也可以改成 tail recursion：用一個 parameter 把目前的乘積帶下去。

```java
public static long factTail(int n, long accumulator) {
    if (n <= 1) {
        return accumulator;
    }
    return factTail(n - 1, n * accumulator);   // 最後一個動作就是 call
}
// factTail(5, 1) = 120
```

#### 用 stack 看 tail 和 not tail 的差別

`fact(4)`（不是 tail）：每一層在 call 回來後**還要乘**，所以每一層都得留在 stack 上等。

```text
fact(4) = 4 * fact(3)          <- 等回來還要 *4
            = 3 * fact(2)      <- 等回來還要 *3
                = 2 * fact(1)  <- 等回來還要 *2
                    = 1
        回程：2*1 = 2 → 3*2 = 6 → 4*6 = 24
```

`factTail(4, 1)`（tail）：答案在**往下的路上**就已經算進 `accumulator`，回程只是把同一個答案原封不動往回傳。

```text
factTail(4, 1)
  factTail(3, 4)        4 * 1
    factTail(2, 12)     3 * 4
      factTail(1, 24)   2 * 12  -> base case，回傳 24
    回傳 24（沒有要做的事）
  回傳 24
回傳 24
```

所以 tail recursion 的每一層**回來之後都沒事做**，下面那一層的 frame 其實不需要留著，這就是「可以直接改成迴圈」的原因：

| tail recursion | 迴圈 |
|---|---|
| parameter `n`、`accumulator` | 迴圈變數 |
| 呼叫時傳 `n - 1`、`n * accumulator` | 每圈更新 `n = n - 1; acc = n * acc;` |
| base case | 迴圈結束條件 |

#### 本週的例子哪些是 tail recursion

| method | tail？ | 判斷 |
|---|---|---|
| p.6 `countDown`（`else` 裡先印再呼叫） | 是 | 呼叫是 `else` 區塊最後一行 |
| p.11 `countDown`（先印，`if (integer > 1)` 再呼叫） | 是 | 呼叫是最後一個動作 |
| p.32 `countDown`（`if (integer >= 1)`） | 是 | 講義的例子 |
| p.15 用第一個元素印 array | 是 | 印完才呼叫，呼叫在最後 |
| p.15 用最後一個元素印 array | 否 | 呼叫回來還要印 `array[last]` |
| `fact`、`sumOf` | 否 | 回來還要 `*n`、`+n` |
| `powerRecursion` | 否 | 回來還要 `x *` |
| Hanoi、Fibonacci | 否 | 兩個 call，第一個 call 之後還有事 |

判斷口訣：**看 recursive call 那一行回來之後，還有沒有任何運算或動作**。`return n * fact(n-1)` 雖然寫在 `return` 後面，但 call 回來還要乘，**不算**最後一個動作。

**補充**：有些語言的 compiler 會把 tail recursion 自動變成迴圈，不會多疊 stack。**Java 不會**，所以 tail recursion 在 Java 裡一樣會 `StackOverflowError`（範例裡 `isEven(1000000)` 就爆了）。

### Indirect recursion（p.33）

Method 不是直接呼叫自己，而是**繞一圈回來**：

- A 呼叫 B，B 呼叫 C，C 又呼叫 A。
- **Mutual recursion**（互相遞迴）：A 呼叫 B，B 呼叫 A。

[`IndirectRecursion.java`](../src/IndirectRecursion.java) 的例子：

```text
isEven(10) = true, isOdd(7) = true
A(7) -> B(6) -> C(5) -> A(4) -> B(3) -> C(2) -> A(1) -> stop
```

`isEven(n)` 問 `isOdd(n-1)`，`isOdd(n)` 問 `isEven(n-1)`，一直到 0。規則和直接 recursion 一樣：每個 method 都要往 base case 靠近，否則也會無限繞圈。

---

## 11. 講義裡講到 complexity 的部分（p.14、p.27–28）

整份 Recursion 講義裡，真正在談「效率」的只有兩個地方，剛好一個講**空間**、一個講**時間**：

| 頁 | 講什麼 | 對應的 complexity |
|---|---|---|
| p.14 | recursion 通常比迴圈**吃記憶體**，可能 stack overflow | **空間**（記憶體用多少） |
| p.27–28 | Towers of Hanoi 要**搬幾步**，m(n) = O(2ⁿ) | **時間**（要做幾次基本動作） |

### 11.1 先搞懂：complexity 在量什麼

- **Complexity（複雜度）** 不是量「跑了幾秒」，因為秒數會隨電腦、JVM、同時開的程式改變。它量的是：**問題變大（n 變大）時，工作量或記憶體跟著長多快**。
- **時間複雜度**：數**基本動作**做了幾次。Hanoi 的基本動作是「搬一個盤子」；factorial 是「乘一次」；搜尋是「比一次」。
- **空間複雜度**：數**額外用了多少記憶體**。recursion 最主要的額外記憶體就是 call stack 上的 activation record。
- **Big-O**：只留下「長多快」的那一項，常數和比較小的項都丟掉。例如 `2ⁿ − 1` → `O(2ⁿ)`；`3n + 5` → `O(n)`；`n(n−1)/2` → `O(n²)`。

### 11.2 p.14：recursion 為什麼比較吃記憶體（空間）

p.14 有兩句話，拆開來看。

#### 第一句：一般來說 recursion 比 iterative 用更多記憶體，因為每次 recursive call 都會產生一個 activation record

**activation record 是什麼**（第 5 節 p.13）：每呼叫一次 method，就在 program stack 上 push 一格，裡面放：

| 內容 | 以 `fact(3)` 為例 |
|---|---|
| parameter | `n = 3` |
| local variable | （`fact` 沒有；`sumOf` 有 `sum`） |
| 回到哪裡（return address，白板上的 PC） | 回到 `fact(4)` 裡 `n * fact(3)` 那一行 |

**為什麼 recursion 比較多**：

- recursion：呼叫 `fact(n)` 時，`fact(n)`、`fact(n-1)`、……、`fact(1)` 會**同時**疊在 stack 上（每一層都還在等下一層的答案），所以有 **n 格** activation record。
- 迴圈：`fact2(n)` 從頭到尾只有**一格**（`fact2` 自己那格），裡面固定只有 `f` 和 `i` 兩個變數，n 再大也一樣。

| | `fact(n)`（recursion） | `fact2(n)`（迴圈） |
|---|---|---|
| stack 上最多幾格 | n 格（+ `main`） | 1 格（+ `main`） |
| n = 10 | 10 格 | 1 格 |
| n = 10,000 | 10,000 格 | 1 格 |
| 空間複雜度 | **O(n)** | **O(1)** |

所以「吃記憶體」說得精確一點就是：**recursion 的空間 = stack 最多同時疊幾層（最大深度）× 每層 frame 的大小**。每層大小固定，所以只看最大深度（第 3 節「空間複雜度怎麼看」）。

**為什麼講義說「in general（一般來說）」**：不是每個 recursion 都很深。

| 例子 | 最大深度 | 空間 |
|---|---|---|
| `fact(n)`、`sumOf(n)`、`countDown(n)` | n | O(n)，比迴圈多 |
| `power(x, n)` 每次砍一半（p.17） | 約 log₂ n | O(log n)，很淺 |
| `displayArray` 用中間元素（p.16） | 約 log₂ n | O(log n) |
| Hanoi（p.26） | n | O(n) |

每次減 1 的 recursion 會很深；每次砍一半的就很淺，n = 1,000,000 也只有 20 層左右。

#### 第二句：結果可能是 stack overflow，常見原因是 infinite recursion 或問題太大

program stack 的大小是**固定**的（Java 每個 thread 一塊）。疊滿了就 `StackOverflowError`。兩種原因：

1. **Infinite recursion（無限遞迴）**：沒有 base case，或 base case 永遠碰不到。不管 stack 多大都一定會爆。
   - `sumOf(0)`：0、-1、-2…永遠不會等於 1。
   - `fact(0)`（`RecursiveExample` 用 `n == 1` 當 base case）。
   - p.6 的 `countDown(0)`。
2. **Large-size problem（問題太大）**：base case 寫對了，但層數太多，還沒走到 base case stack 就滿了。

我實際測 `sumOf(n)`（每次減 1，深度 = n）：

```text
sumOf(1000) = 500500
sumOf(10000) = 50005000
sumOf(100000): StackOverflowError
loop 1..100000 = 5000050000
```

- 用預設的 stack 大小，`sumOf` 大約到 n = 28,000 左右就會 overflow（每次跑、每台電腦會有點不同）。
- 同樣的加總用迴圈，n = 100,000 一點問題都沒有，因為迴圈不疊 stack。
- 用 `java -Xss16m` 把 stack 調大，可以撐到 n = 500,000 左右。但這只是延後爆掉，不是真的解決；而且 infinite recursion 調多大都沒用。

**怎麼避免**：

| 原因 | 解法 |
|---|---|
| infinite recursion | 檢查 base case 有沒有寫、input value 有沒有往 base case 靠近（第 3 節 p.8 設計規則） |
| 問題太大、每次只減 1 | 改用迴圈（tail recursion 特別好改，第 10 節） |
| 問題太大、但可以切半 | 改成每次砍一半，深度變 log n（例如 p.17 的 `x^n`） |

### 11.3 p.27–28：Towers of Hanoi 要搬幾步（時間）

p.27 的標題就是 **Algorithm Efficiency（演算法效率）**。它量的是時間：**n 個盤子要搬幾次**（基本動作 = 搬一個盤子）。推導過程（列式子 → 算值 → 猜 → 歸納法證明 → 展開）完整寫在第 8 節「要搬幾步（p.27–28）」，這裡整理重點：

1. **從程式數出遞迴式**：`solveTowers` 做三件事：n−1 個讓開（`m(n−1)` 步）、最大的搬一次（1 步）、n−1 個疊回來（`m(n−1)` 步）。

   ```text
   m(n) = 2·m(n−1) + 1,   m(1) = 1
   ```

   這是分析 recursion 時間複雜度的標準做法：**看每層做幾件事、呼叫自己幾次、每次小多少**，寫成遞迴式。

2. **解出公式**：`m(n) = 2ⁿ − 1`（1, 3, 7, 15, 31, 63…，用數學歸納法證明）。

3. **寫成 big-O**：丟掉 `−1` → **`m(n) = O(2ⁿ)`**。p.28 的話是：搬的次數隨著盤子數 n **exponentially（指數）** 成長。講義印成 `O(2n)` 是上標掉了。

#### 「指數成長」到底多可怕

| 盤子數 n | 要搬幾步 2ⁿ − 1 | 一秒搬一個要多久 |
|---|---|---|
| 3 | 7 | 7 秒 |
| 10 | 1,023 | 約 17 分鐘 |
| 20 | 1,048,575 | 約 12 天 |
| 30 | 1,073,741,823 | 約 34 年 |
| 64 | 約 1.8 × 10¹⁹ | 約 5,800 億年 |

- 每多 **1** 個盤子，步數就**翻倍**（再多 1）：這是 `m(n) = 2·m(n−1) + 1` 直接看得出來的。
- 比較：O(n) 是多 1 個就多 1 步；O(n²) 是 n 變 2 倍、步數變 4 倍；O(2ⁿ) 是 n **加 1** 步數就變 2 倍，所以差最多。

#### 這是程式的問題還是問題本身的問題

- Hanoi 的 2ⁿ − 1 是**最少**需要的步數：最大的盤子至少要動一次，而動它之前，上面 n−1 個一定要先全部移開、之後再全部疊回來。所以**換成迴圈、換任何寫法都不可能更少**。
- 這就是 p.18 的「困難問題的簡單解法」：程式只有幾行，但問題本身就是指數級的工作量。
- 對照 p.29–31 的 Fibonacci：兩個 recursive call 的版本呼叫次數也是指數成長，但那是**重複算同樣的東西**造成的，改用迴圈就變 O(n)，所以講義叫它「簡單問題的爛解法」。

### 11.4 把兩頁放在一起看：Hanoi 的時間和空間

p.14 和 p.27–28 合起來，就能把同一個 recursion 的時間和空間都講清楚：

| | 怎麼看 | Hanoi | `fact(n)` |
|---|---|---|---|
| 時間（p.27–28 的想法） | 總共做幾次基本動作 = 總共呼叫幾次 × 每次做多少 | 2ⁿ − 1 次搬 → **O(2ⁿ)** | n 次乘法 → **O(n)** |
| 空間（p.14 的想法） | stack 最多同時疊幾層 | 每次 n−1，最深 n 層 → **O(n)** | 最深 n 層 → **O(n)** |

Hanoi 是「時間很大、空間很小」的例子：總共要呼叫 2ⁿ − 1 次，但一層做完就 pop，stack 上同時最多只有 n 層。所以**時間看總共呼叫幾次，空間看同時疊幾層**，兩個不能混在一起。

---

## 12. 總整理：recursion vs iteration

| | Recursion | Iteration（迴圈） |
|---|---|---|
| 重複的方式 | method 呼叫自己 | `for` / `while` |
| 停止條件 | base case | 迴圈條件變成 false |
| 忘記停止 | `StackOverflowError` | 無限迴圈（程式卡住） |
| 記憶體 | 每層一個 activation record | 同一組變數 |
| 適合 | 問題本身是「自己套自己」：Hanoi、樹、切一半（merge sort、binary search） | 單純從頭跑到尾：加總、factorial、Fibonacci |

本週例子一覽：

| 例子 | 頁碼 | 每層 recursive call 數 | 停止條件 |
|---|---|---|---|
| factorial | p.4 | 1 | `n <= 1` |
| countDown | p.6、11、32 | 1 | `integer == 1` / `> 1` / `>= 1` |
| sumOf | p.9 | 1 | `n == 1` |
| displayArray（頭 / 尾） | p.15 | 1 | `first < last` / `first <= last` |
| displayArray（中間） | p.16 | 2 | `first == last` |
| x 的 n 次方 | p.17 | 1（存成 `half`） | `n == 0` |
| Towers of Hanoi | p.26 | 2 | `numberOfDisks == 1` |
| Fibonacci | p.30 | 2（重疊） | `n <= 1` |

---

## 13. 講義語法與用字更正

| 頁 | 講義寫法 | 應該是 / 說明 |
|---|---|---|
| p.9 標題 | Recursive Method **the** returns a value | Recursive method **that** returns a value |
| p.9 題目 | Write a recursive method that **displays** the sum | 程式是 `return sum`，是**回傳**不是印出；應為 *returns the sum* |
| p.4 | 只寫 `fact(n) = n * fact(n-1)` | 沒寫 base case；應補 `fact(0) = fact(1) = 1` |
| p.28 | `m(n) = O(2n)` | 是 `O(2ⁿ)`（2 的 n 次方），PDF 把上標弄掉了，和 `2n` 意思完全不同 |
| p.30 | `if (n <= 1) return 1` | 這是 `F0 = F1 = 1` 的定義；數學上常見 `F0 = 0` |

---

## 14. 常見錯誤

1. **沒有 base case**，或 base case 永遠碰不到（`sumOf(0)`、p.6 的 `countDown(0)`）→ `StackOverflowError`。
2. **Recursive call 沒有把問題變小**：例如寫成 `fact(n)` 而不是 `fact(n - 1)`。
3. **base case 寫 `n == 1` 卻可能收到 0**：寫 `n <= 1` 比較保險，或在 JavaDoc 寫清楚 precondition。
4. **忘記 `return` 遞迴的結果**：寫了 `fact(n - 1);` 但沒有用到它的回傳值。
5. **print 放錯位置**：放在 recursive call 前面和後面順序相反（第 6 節）。
6. **同一個小問題算兩次**：`power(x, n/2) * power(x, n/2)`、兩個 call 的 Fibonacci。
7. **Overflow 沒注意**：factorial 用 `int` 到 13! 就錯，而且不會報錯。
8. **以為 tail recursion 在 Java 不會疊 stack**：Java 不做 tail call optimization。
9. **有 `return` 值卻把回傳型別寫成 `void`**：例如 `void powerRecursion(...)` 裡 `return 1`，編譯錯誤（第 7 節）。
10. **條件裡把 `==` 寫成 `=`**：`if (n = 0)` 編譯錯誤 `int cannot be converted to boolean`（第 7 節）。

---

## 15. 檢查清單

- [ ] 能用自己的話說 recursion 是「一樣的問題，小一號」，並說出 base case 是什麼
- [ ] 能手寫 `fact(n)`，並 trace `fact(4)` 往下呼叫、往上回傳的過程
- [ ] 能說出 p.8 的四條設計規則，並用它檢查一個 recursive method
- [ ] 能解釋 activation record 存了什麼，為什麼 call stack 是 LIFO
- [ ] 能說出 `StackOverflowError` 的兩個原因
- [ ] 能說出 p.15 兩個版本的 print 和 recursive call 順序差別，以及怎麼改成倒著印
- [ ] 能寫出 Towers of Hanoi 的 `solveTowers`，說出兩次呼叫時柱子怎麼換位置
- [ ] 能推出 `m(n) = 2m(n-1) + 1 = 2ⁿ - 1`
- [ ] 能說出 Fibonacci 兩個 call 的版本為什麼慢，以及兩種改法
- [ ] 能判斷一個 method 是不是 tail recursion
- [ ] 能分辨 direct、indirect、mutual recursion

---

## 16. 課堂即時紀錄（2026-12-01）

- 遲到，p.1–3 沒聽到，依講義補在第 0 節。
- 進教室時老師正在講 **factorial（p.4）**，第 1 節。
- 老師用 **factorial** 和 **新年倒數** 解釋 recursion；p.6 的 `countDown` 程式碼和新年倒數範例在第 2 節。
- **Design guidelines（p.8）**：老師特別強調 method **一定要有 input value**（第 3 節）。
- 課堂程式 `RecursiveExample.java`：`fact`（recursion，「要先設置停止條件」）和 `fact2`（for 迴圈），`fact(10)` 和 `fact2(10)` 都是 `3628800`；兩種寫法的比較在第 3 節。
- Trace 和 call stack（p.11–14）先預習整理在第 5 節。
- 課堂練習：老師給 x^n 的迴圈版（`prod *= x`），問怎麼改成 recursion。我第一次寫的版本有 `void` 和 `n = 0` 兩個語法錯誤，修正版和 trace 在第 7 節。
- **Program stack**：老師解釋一般 method 互相呼叫時程式怎麼跳來跳去（呼叫 = push 並跳進去，結束 = pop 並跳回原本那一行），筆記在第 5 節開頭，範例 `ProgramStack.java`。
- **Program counter（PC）**：CPU 裡的一個 register，放「下一個要執行的指令位址」；呼叫 method 時回程位址存進 stack、PC 跳進新 method，return 時從 stack 拿回位址（第 5 節）。
- **白板**：左邊 `main()` 帶行號，在第 3 行呼叫 `countDown(3)`；右邊 program stack 由下往上 `main`（PC = 3，紅色）、`m1`（PC = 4）、`m2`（PC = 4）、`m3`，和 p.11–13 是同一個 `countDown(3)` 例子（`m1`/`m2`/`m3` = `countDown(3)`/`(2)`/`(1)`），標 LIFO，從上往下打叉表示 pop；紅字 Stack overflow；右下角寫 xⁿ，接著回到次方的例子（第 5 節「白板」）。
- **Infinite loop**：老師講停不下來的情況；infinite loop 卡住不會自己停，infinite recursion 會 `StackOverflowError`，比較表在第 4 節。
- 進到 **Display an array recursively（p.15）**：三種拆法和 `{2, 4, 6}` 的 trace 在第 6 節。
- 講完 Hanoi 的 **m(n) = O(2ⁿ)**（講義寫 `O(2n)`，是 2 的 n 次方），接著進到 **Fibonacci（p.29）**。p.27–28 的遞迴式、猜公式、數學歸納法證明、展開推導、2n vs 2ⁿ 比較在第 8 節。
- 講完 **Fibonacci（p.29–31）** 和 **tail recursion（p.32）**：tail 和 not tail 的 stack 對照、本週例子哪些是 tail，補在第 10 節。
- 接著換到下一份投影片 **Sorting and Searching**（另一份筆記 [sorting-searching.zh-TW.md](sorting-searching.zh-TW.md)）。
- 回頭複習 **p.13**：(a)–(g) 每一步的 stack、印出、PC、對應 p.12 箭頭，和五個重點，整理在第 5 節「p.13」。
- 進到 **Towers of Hanoi（河內塔，p.18）**：規則、2 個盤子熱身、3 個盤子的呼叫樹（對到 p.22 的 7 步）、program stack、2ⁿ - 1 在第 8 節。
- （以下課堂內容待補）

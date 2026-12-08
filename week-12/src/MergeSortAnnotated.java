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

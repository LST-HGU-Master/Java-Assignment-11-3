import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * 課題 11-3 (改訂版) Farmer クラス toString / equals オーバーライド単体テスト
 * 
 * @version (20220610)
 * @version (20261202) revised for half-width colon spec, new String() equality check, and partial-match cases
 */
public class FarmerTest {

    /**
     * オーバーライドした toString() のフォーマット検証（半角コロン統一）
     */
    @Test
    public void testToString() {
        Farmer fm1 = new Farmer("農家サトウ", 20);
        Farmer fm2 = new Farmer("農家スズキ", 80);

        String msg = "オーバーライドした toString() の出力が仕様（\"Name:名前/HP:数値\"、すべて半角コロン）と異なります!";
        assertEquals("Name:農家サトウ/HP:20", fm1.toString(), msg);
        assertEquals("Name:農家スズキ/HP:80", fm2.toString(), msg);
    }

    /**
     * オーバーライドした equals(Object) の基本比較検証
     * （同一参照・全フィールド一致・new String()による文字列比較・片方のみ一致・両方不一致）
     */
    @Test
    public void testEquals() {
        Farmer fm1 = new Farmer("農家サトウ", 20);
        Farmer fm2 = new Farmer("農家スズキ", 80);
        // 文字列比較に == を使っている誤答を検出するため、あえて new String() で別インスタンスを生成
        Farmer fm3 = new Farmer(new String("農家スズキ"), 80);
        Farmer fmSameNameDiffHp = new Farmer("農家スズキ", 20);
        Farmer fmDiffNameSameHp = new Farmer("農家タカハシ", 80);

        assertTrue(fm1.equals(fm1), "同じインスタンス同士の equals() は true を返す必要があります!");
        assertTrue(fm2.equals(fm3), "name と hp がすべて一致する別インスタンス同士の equals() は true を返す必要があります（文字列比較に == を使っていないか確認してください）!");
        assertFalse(fm1.equals(fm2), "name も hp も異なる場合の equals() は false を返す必要があります!");
        assertFalse(fm2.equals(fmSameNameDiffHp), "name が同じでも hp が異なる場合の equals() は false を返す必要があります!");
        assertFalse(fm2.equals(fmDiffNameSameHp), "hp が同じでも name が異なる場合の equals() は false を返す必要があります!");
    }

    /**
     * equals(Object) に null や Farmer 以外のオブジェクトを渡した際の安全性検証
     */
    @Test
    public void testEqualsEdgeCases() {
        Farmer fm = new Farmer("農家サトウ", 20);

        assertFalse(fm.equals(null), "equals(null) を呼び出したときは例外を出さずに false を返す必要があります!");
        assertFalse(fm.equals("農家サトウ"), "Farmer 以外のクラスのインスタンスを渡したときは例外を出さずに false を返す必要があります!");
    }
}
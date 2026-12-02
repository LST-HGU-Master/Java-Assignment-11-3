# 課題11-3: オブジェクトクラス

### 課題の説明
Java のすべてのクラスは `Object` クラスを継承しており、宣言なしに `toString()` メソッドや `equals()` メソッドを呼び出すことができる。
しかし、デフォルトのままでは「変更前の実行例」のようにオブジェクトの型とハッシュコードが表示されたり、中身が同じでも別のインスタンスだと「違う人」と判定されたりする。

次に示す`Farmer` クラスに `toString()` と `equals()` をオーバーライドし、「変更後の実行例」と同じ結果になるように完成させなさい。

#### 【実装のルール】
1. **`toString()` メソッド**
   * `public String toString()` をオーバーライドし、`"Name:" + this.name + "/HP:" + this.hp` の形式で文字列を返すこと（コロン `:` はすべて**半角**）。
2. **`equals()` メソッド**
   * `public boolean equals(Object obj)` をオーバーライドすること（引数の型を `Farmer` に変えないこと）。
   * 引数 `obj` が `Farmer` のインスタンスであり、かつ **`name` と `hp` の両方が一致している場合のみ `true`** を返し、それ以外は `false` を返すこと。
   * **ヒント**：文字列（`String`）が同じかどうかを調べるときは `==` ではなく `this.name.equals(f.name)` を使用します。

---

### 提出・編集対象ファイル

| ファイル名 | 扱い | 内容 |
| :--- | :--- | :--- |
| `Farmer.java` | **編集・提出対象** | `toString()` と `equals(Object obj)` を完成させる。 |
| `ProgB3.java` | **変更・提出不要** | 下記のコードをそのまま使用する。 |

---

### Farmer.java（toString()とequals()をオーバーライドする）
```java
public class Farmer {
    String name;
    int hp;

    Farmer(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public void run() {
        System.out.println(this.name + "は逃げ出した！");
    }

    @Override
    public String toString() {
        // ここに toString() の処理を書く
        
    }

    @Override
    public boolean equals(Object obj) {
        // ここに equals() の処理を書く

    }
}
```

【実装のヒント】
- equals(Object obj) の引数 obj は Object 型で受け取るため、obj instanceof Farmer で型を確認したうえで Farmer 型へキャストしてからフィールドを比較します。
- 文字列（String）が同じかどうかを調べるときは == ではなく this.name.equals(f.name) を使用します。
- toString() のコロン : はすべて半角で記述してください（例：Name:農家サトウ/HP:20）。

### ProgB3.java（変更・提出不要）
```java
public class ProgB3
{
    public static void main(String arg[]){ 
        //４つのFarmerクラスのインスタンスの宣言と代入；
        Farmer fm1 = new Farmer("農家サトウ", 20);
        Farmer fm2 = new Farmer("農家スズキ", 28);
        Farmer fm3 = new Farmer("農家スズキ", 20);
        Farmer fm4 = new Farmer("農家スズキ", 28);

        // toStringメソッドを使う
        System.out.println(fm1.toString());
        System.out.println(fm2.toString());
        System.out.println(fm3.toString());
        System.out.println(fm4.toString());

        // equalsメソッドを使う
        System.out.print("fm2とfm1は");
        if (fm2.equals(fm1)) System.out.println("同じ人です。");
        else                 System.out.println("違う人です。");

        System.out.print("fm2とfm3は");
        if (fm2.equals(fm3)) System.out.println("同じ人です。");
        else                 System.out.println("違う人です。");

        System.out.print("fm2とfm4は");
        if (fm2.equals(fm4)) System.out.println("同じ人です。");
        else                 System.out.println("違う人です。");
    }
}
```

### 変更前の実行例
```
Farmer@6504e3b2
Farmer@379619aa
Farmer@cac736f
Farmer@5e265ba4
fm2とfm1は違う人です。
fm2とfm3は違う人です。
fm2とfm4は違う人です。
```

### 変更後の実行例
```
Name:農家サトウ/HP:20
Name:農家スズキ/HP:28
Name:農家スズキ/HP:20
Name:農家スズキ/HP:28
fm2とfm1は違う人です。
fm2とfm3は違う人です。
fm2とfm4は同じ人です。
```

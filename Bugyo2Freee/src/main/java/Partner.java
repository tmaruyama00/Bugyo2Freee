import com.orangesignal.csv.annotation.CsvColumn;
import com.orangesignal.csv.annotation.CsvEntity;

@CsvEntity(header = false)
public class Partner extends InputCsvs {

	/*
	名前通称 取引先コード ショートカット1 ショートカット2 正式名称帳票出力時に使用される名称 カナ名称 敬称 事業所種別
	地域 郵便番号 都道府県 市区町村番地 建物名部屋番号など 電話番号 営業担当者名 営業担当者メールアドレス
	請求書送付方法 入力候補 銀行名 銀行名カナ 銀行番号 支店名 支店名カナ 支店番号 口座種別 口座番号 受取人名 受取人名カナ
	締め日支払期日設定 支払月支払期日設定 支払日支払期日設定 締め日入金期日設定 入金月入金期日設定 入金日入金期日設定
	手数料負担 振込元口座
	*/
	@CsvColumn(position = 0)
    public String 名前通称;

	@CsvColumn(position = 1)
    public String 取引先コード;

    @CsvColumn(position = 2)
    public String ショートカット1;

    @CsvColumn(position = 3)
    public String ショートカット2;

    @CsvColumn(position = 4)
    public String 正式名称帳票出力時に使用される名称;

    @CsvColumn(position = 5)
    public String カナ名称;

    @CsvColumn(position = 6)
    public String 敬称;

    @CsvColumn(position = 7)
    public String 事業所種別;

    @CsvColumn(position = 8)
    public String 地域;

    @CsvColumn(position = 9)
    public String 郵便番号;

    @CsvColumn(position = 10)
    public String 都道府県;

    @CsvColumn(position = 11)
    public String 市区町村番地;

    @CsvColumn(position = 12)
    public String 建物名部屋番号など;

    @CsvColumn(position = 13)
    public String 電話番号;

    @CsvColumn(position = 14)
    public String 営業担当者名;

    @CsvColumn(position = 15)
    public String 営業担当者メールアドレス;

    @CsvColumn(position = 16)
    public String 請求書送付方法;

    @CsvColumn(position = 17)
    public String 入力候補;

    @CsvColumn(position = 18)
    public String 銀行名;

    @CsvColumn(position = 19)
    public String 銀行名カナ;

    @CsvColumn(position = 20)
    public String 銀行番号;

    @CsvColumn(position = 21)
    public String 支店名;

    @CsvColumn(position = 22)
    public String 支店名カナ;

    @CsvColumn(position = 23)
    public String 支店番号;

    @CsvColumn(position = 24)
    public String 口座種別;

    @CsvColumn(position = 25)
    public String 口座番号;

    @CsvColumn(position = 26)
    public String 受取人名;

    @CsvColumn(position = 27)
    public String 受取人名カナ;

    @CsvColumn(position = 28)
    public String 締め日支払期日設定;

    @CsvColumn(position = 29)
    public String 支払月支払期日設定;

    @CsvColumn(position = 30)
    public String  支払日支払期日設定;

    @CsvColumn(position = 31)
    public String  締め日入金期日設定;

    @CsvColumn(position = 32)
    public String  入金月入金期日設定;

    @CsvColumn(position = 33)
    public String  入金日入金期日設定;

    @CsvColumn(position = 34)
    public String  手数料負担;

    @CsvColumn(position = 35)
    public String  振込元口座;

}
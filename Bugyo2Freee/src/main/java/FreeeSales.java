import com.orangesignal.csv.annotation.CsvColumn;
import com.orangesignal.csv.annotation.CsvEntity;

@CsvEntity(header = false)

public class FreeeSales {

	/*
	収支区分 発生日 決済期日 勘定科目 金額 部門 税区分 取引先 メモタグ

	*/
	@CsvColumn(position = 0)
    public String 収支区分;

	@CsvColumn(position = 1)
    public String 発生日;

    @CsvColumn(position = 2)
    public String 決済期日;

    @CsvColumn(position = 3)
    public String 勘定科目;

    @CsvColumn(position = 4)
    public String 金額;

    @CsvColumn(position = 5)
    public String 部門;

    @CsvColumn(position = 6)
    public String 税区分;

    @CsvColumn(position = 7)
    public String 取引先;

    @CsvColumn(position = 8)
    public String メモタグ;

}
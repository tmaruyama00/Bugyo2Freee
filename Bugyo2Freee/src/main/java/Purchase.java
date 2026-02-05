import com.orangesignal.csv.annotation.CsvColumn;
import com.orangesignal.csv.annotation.CsvEntity;

@CsvEntity(header = false)
public class Purchase extends InputCsvs {

	/*
	OBCD001 CSJS005 CSJS007 CSJS200 CSJS201 CSJS202 CSJS222 CSJS220 CSJS206 CSJS213 CSJS300	CSJS301 CSJS302 CSJS322
	CSJS320 CSJS306 CSJS313 CSJS100
	*/
	@CsvColumn(position = 0)
    public String OBCD001;

	@CsvColumn(position = 1)
    public String CSJS005;

    @CsvColumn(position = 2)
    public String CSJS007;

    @CsvColumn(position = 3)
    public String CSJS200;

    @CsvColumn(position = 4)
    public String CSJS201;

    @CsvColumn(position = 5)
    public String CSJS202;

    @CsvColumn(position = 6)
    public String CSJS222;

    @CsvColumn(position = 7)
    public String CSJS220;

    @CsvColumn(position = 8)
    public String CSJS206;

    @CsvColumn(position = 9)
    public String CSJS213;

    @CsvColumn(position = 10)
    public String CSJS300;

    @CsvColumn(position = 11)
    public String CSJS301;

    @CsvColumn(position = 12)
    public String CSJS302;

    @CsvColumn(position = 13)
    public String CSJS322;

    @CsvColumn(position = 14)
    public String CSJS320;

    @CsvColumn(position = 15)
    public String CSJS306;

    @CsvColumn(position = 16)
    public String CSJS313;

    @CsvColumn(position = 17)
    public String CSJS100;

}
import com.orangesignal.csv.annotation.CsvColumn;
import com.orangesignal.csv.annotation.CsvEntity;

@CsvEntity(header = false)
public class Sales extends InputCsvs {

	/*
	OBCD001,CSJS003,CSJS004,CSJS005,CSJS201,CSJS202,CSJS220,CSJS206,CSJS207,CSJS213,CSJS214,CSJS300,CSJS301,CSJS302,
	CSJS320,CSJS306,CSJS307,CSJS313,CSJS314,CSJS100
	*/
	@CsvColumn(position = 0)
    public String OBCD001;

	@CsvColumn(position = 1)
    public String CSJS003;

    @CsvColumn(position = 2)
    public String CSJS004;

    @CsvColumn(position = 3)
    public String CSJS005;

    @CsvColumn(position = 4)
    public String CSJS201;

    @CsvColumn(position = 5)
    public String CSJS202;

    @CsvColumn(position = 6)
    public String CSJS220;

    @CsvColumn(position = 7)
    public String CSJS206;

    @CsvColumn(position = 8)
    public String CSJS207;

    @CsvColumn(position = 9)
    public String CSJS213;

    @CsvColumn(position = 10)
    public String CSJS214;

    @CsvColumn(position = 11)
    public String CSJS300;

    @CsvColumn(position = 12)
    public String CSJS301;

    @CsvColumn(position = 13)
    public String CSJS302;

    @CsvColumn(position = 14)
    public String CSJS320;

    @CsvColumn(position = 15)
    public String CSJS306;

    @CsvColumn(position = 16)
    public String CSJS307;

    @CsvColumn(position = 17)
    public String CSJS313;

    @CsvColumn(position = 18)
    public String CSJS314;

    @CsvColumn(position = 19)
    public String CSJS100;

}
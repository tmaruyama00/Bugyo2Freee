import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Utility {

	protected static String getLastDayNextMonth(String dateString) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/[]M/dd");
		LocalDate ld = LocalDate.parse(dateString, dtf);
		LocalDate nextMonth = ld.plusMonths(1L);
		LocalDate lastDayOfNextMonth = nextMonth.withDayOfMonth(nextMonth.lengthOfMonth());
		return (dtf.format(lastDayOfNextMonth));
    }

	protected static String getTimestamp() {
        return new SimpleDateFormat("YYMMddHHmmss").format(new Timestamp(System.currentTimeMillis()));
    }

	protected static String getTimestamp2() {
        return new SimpleDateFormat("HH:mm:ss").format(new Timestamp(System.currentTimeMillis()));
    }

	protected static String getDatestamp() {
        return new SimpleDateFormat("yyyy/MM/dd").format(new Timestamp(System.currentTimeMillis()));
    }

	protected static String changeDateFormat(String dateString) {
		DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("yyyyMMdd");
		DateTimeFormatter dtf2 = DateTimeFormatter.ofPattern("y/M/d");

		LocalDate ld = LocalDate.parse(dateString, dtf1);
		return (dtf2.format(ld));
	}

	protected static String digtitString(Integer digit, String sdata) {
		Integer idata = Integer.parseInt(sdata);
		String result = null;
		switch (digit) {
		case 3:
			result = String.format("%03d", idata);
			break;
		case 4:
			result = String.format("%04d", idata);
			break;
		}

		return result;
	}

	protected static void adjustHeader(int target, String inputFile, String outputFile) {
		String[] header = {
			/*
			 * freee取引先の括弧なしヘッダー
			 */
			"名前通称,取引先コード,ショートカット1,ショートカット2,正式名称帳票出力時に使用される名称,カナ名称,敬称,事業所種別,"
			+ "地域,郵便番号,都道府県,市区町村番地,建物名部屋番号など,電話番号,営業担当者名,営業担当者メールアドレス,"
			+ "請求書送付方法,入力候補,銀行名,銀行名カナ,銀行番号,支店名,支店名カナ,支店番号,口座種別,口座番号,受取人名,受取人名カナ,"
			+ "締め日支払期日設定,支払月支払期日設定,支払日支払期日設定,締め日入金期日設定,入金月入金期日設定,入金日入金期日設定,"
			+ "手数料負担,振込元口座",
			/*
			 * freee仕入仕分け取込CSVのヘッダー
			 */
			"収支区分,発生日,決済期日,勘定科目,金額,税区分,部門,取引先",
			/*
			 * freee売上仕分け取込CSVのヘッダー
			 */
			"収支区分,発生日,決済期日,勘定科目,金額,部門,CSJS320,取引先,メモタグ"

		};

		try {
			File iFile = new File(inputFile);

			String format = "SHIFT_JIS";

			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(iFile), format));
			ArrayList<String> strArray = new ArrayList<String>();

			String s;
			while ((s = br.readLine()) != null)
				strArray.add(s);
			br.close();

			File oFile = new File(outputFile);
			BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(oFile), format));

			boolean flag = true;
			for (String str: strArray) {
				if (flag) {
					bw.write(header[target]);
					flag = false;
				} else {
 					/*
 					 * if (pComma.matcher(str).find() && pOtherThanComma.matcher(str).find())
 					 */
					bw.write(str);
				}
				bw.newLine();
			}
			bw.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

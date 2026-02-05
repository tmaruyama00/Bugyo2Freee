import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import com.orangesignal.csv.CsvConfig;
import com.orangesignal.csv.manager.CsvManager;
import com.orangesignal.csv.manager.CsvManagerFactory;

/**
 * @author tmaruyama
 *
 */
public class Bugyo2Freee {

	/**
	 * @param args
	 */
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {


		String target = null;
		if (args.length >= 1 && (1 <= Integer.valueOf(args[0]) && Integer.valueOf(args[0]) <= 3)) {
			target = args[0];
		} else {
			Scanner scan = null;
			do {
				System.out.println("Enter 1: 仕入, 2: 売上");
				scan = new Scanner(System.in);
				target = scan.next();
			} while (Integer.valueOf(target) < 1 || 1 < Integer.valueOf(target));
			scan.close();
		}

		CsvConfig cfg = new CsvConfig(',', '"', '"');
		cfg.setIgnoreEmptyLines(true);

		CsvManager csvManager = CsvManagerFactory.newCsvManager().config(cfg);

		List<FreeePurchase> freeePurchases = null;
		List<FreeeSales> freeeSaleses = null;
		List<? extends InputCsvs> inputcsvs = null;
		/*
		 * Read order csv file to associate with Sukeneko list
		 */
		String inputFile = null, type = null;
		try {
			switch (target) {
			case "1": // 仕入2Freee
				inputFile = (args.length == 2 ? args[1] : "purchase.csv");
				inputcsvs = csvManager.load(Purchase.class).from(new File(inputFile), "Windows-31J");
				freeePurchases = FreeePurchases.toFreees((List<Purchase>) inputcsvs);
				type = "PU";
				break;
			case "2": // 売上2Freee
				inputFile = (args.length == 2 ? args[1] : "salse.csv");
				inputcsvs = csvManager.load(Sales.class).from(new File(inputFile), "Windows-31J");
				freeeSaleses = FreeeSaleses.toFreees((List<Sales>) inputcsvs);
				type = "SA";
				break;
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		/*
		 * Write sukeneko.csv
		 */
		String timestamp = Utility.getTimestamp();
		String outputFile = "freee" + type + timestamp + ".csv";

		try {
			switch (target) {
			case "1": // 仕入2FreeePurchases
				csvManager.save(freeePurchases, FreeePurchase.class).to(new File(outputFile), "Windows-31J");
				break;
			case "2": // 売上2FreeeSales
				csvManager.save(freeeSaleses, FreeeSales.class).to(new File(outputFile), "Windows-31J");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		/*
		 * ヘッダーを追加
		 */
		int index = Integer.valueOf(target);
		Utility.adjustHeader(index, outputFile, outputFile);
	}
};

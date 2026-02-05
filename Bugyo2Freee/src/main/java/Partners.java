import java.io.File;
import java.io.IOException;
import java.util.List;

import com.orangesignal.csv.CsvConfig;
import com.orangesignal.csv.manager.CsvManager;
import com.orangesignal.csv.manager.CsvManagerFactory;

public class Partners {

	protected static String getPartnerName(String code) {

		if (code == null || code.isEmpty())
			return "";

		List<Partner> inputcsvs = setPartner();

		String partnerName = "";
		for (Partner partner : inputcsvs) {
			if (code.equals(partner.ショートカット2)) {
				partnerName = partner.名前通称;
				break;
			}
		}
		return partnerName;
	}

	protected static String getPartnerNameB(String name) {

		if (name == null || name.isEmpty())
			return "";

		List<Partner> inputcsvs = setPartner();

		String partnerName = "";
		for (Partner partner : inputcsvs) {
			if (partner.名前通称.startsWith(name)) {
				partnerName = partner.名前通称;
				break;
			}
		}
		return partnerName;
	}

	private static List<Partner> setPartner() {

		CsvConfig cfg = new CsvConfig(',', '"', '"');
		cfg.setIgnoreEmptyLines(true);

		CsvManager csvManager = CsvManagerFactory.newCsvManager().config(cfg);

		List<Partner> inputcsvs = null;

		/*
		 * Read partner.csv to associate with Sukeneko list
		 */
		Utility.adjustHeader(0, "partner.csv", "partnerB.csv");
		try {
			inputcsvs = csvManager.load(Partner.class).from(new File("partnerB.csv"), "Windows-31J");
		} catch (IOException e) {
			e.printStackTrace();
		}

		return inputcsvs;
	}
}
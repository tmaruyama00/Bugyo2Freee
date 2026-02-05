import java.util.ArrayList;
import java.util.List;

public class FreeeSaleses {

	protected static List<FreeeSales> toFreees(List<Sales> saleses) {

		List<FreeeSales> freeeSaleses = new ArrayList<FreeeSales>();

		for (Sales sales : saleses) {
			FreeeSales freeeSales = new FreeeSales();

			freeeSales.収支区分 = "収入";
			freeeSales.発生日 = sales.CSJS005;
			freeeSales.決済期日 = Utility.getLastDayNextMonth(sales.CSJS005);
			freeeSales.勘定科目 = "売上高";
			freeeSales.金額 = sales.CSJS213;

			if (sales.CSJS220.equals("8"))
				freeeSales.税区分 = "課税売上8%（軽）";
			else if (sales.CSJS220.equals("10"))
				freeeSales.税区分 = "課税売上10%";

			String[] names = sales.CSJS100.split("_");

			switch (sales.CSJS300) {
			case "0":
				freeeSales.部門 = "卸";
				String partner = Partners.getPartnerNameB(names[1].trim());
				if (partner.isEmpty())
					partner = names[1];
				freeeSales.取引先 = partner;
				freeeSales.メモタグ = "売掛," + partner + ",卸";
				break;
			case "1":
			case "2":
				freeeSales.部門 = "通販";
				freeeSales.取引先 = "一般個人（" + names[1] + "）";
				freeeSales.メモタグ = names[0] + "," + names[1] + ",常温";
				if (sales.CSJS300.equals("1"))
					freeeSales.メモタグ = names[0] + "," + names[1] + ",冷凍";
				break;
			case "3":
				freeeSales.部門 = "店舗";
				freeeSales.取引先 = "一般個人（店舗）";
				freeeSales.メモタグ = names[0] + ",ごとショップ";
			}

			freeeSaleses.add(freeeSales);
		}
		return freeeSaleses;
	}
}

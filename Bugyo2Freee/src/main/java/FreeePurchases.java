import java.util.ArrayList;
import java.util.List;

public class FreeePurchases {

	protected static List<FreeePurchase> toFreees(List<Purchase> purchases) {

		List<FreeePurchase> freees = new ArrayList<FreeePurchase>();
		int price = 0;
		String account = "";
		boolean flag = false;

		for (Purchase purchase : purchases) {
			if ((purchase.CSJS005 == null) || (purchase.CSJS005.isEmpty()))
				continue;

			switch (purchase.CSJS201.trim()) {
			case "611":
			case "621":
				if (flag == true && price > 0)
					setFreeesList(account, price, purchase,freees);
				account = "商品仕入高";
				if (purchase.CSJS201.trim().equals("621"))
					account = "[製]材料仕入高";
		    	price = Integer.parseInt(purchase.CSJS213.trim());
		    	flag = true;
		    	continue;
			case "176":
				if (flag) {
					price = price + Integer.parseInt(purchase.CSJS213.trim());
					flag = false;
				}
				break;
			case "310":
				if (purchase.CSJS100.trim().equals("仕入")) {
					if (flag) {
						price = price + Integer.parseInt(purchase.CSJS213.trim());
						// flag = false;
					} else {
						account = "買掛金";
						price = Integer.parseInt(purchase.CSJS213.trim());
						flag = true;
					}
			    	continue;
				} else if (purchase.CSJS100.substring(0,3).equals("支払-"))
					continue;
			}
			setFreeesList(account, price, purchase,freees);
		}
		return freees;
	}
	private static void setFreeesList(String account, int price, Purchase purchase, List<FreeePurchase> freees) {
		FreeePurchase freee = new FreeePurchase();

		freee.勘定科目 = account;
		freee.金額 = String.valueOf(price);
		freee.発生日 = purchase.CSJS005;
		freee.収支区分 = "支出";
		if (purchase.CSJS220.trim().equals("8"))
			if (purchase.CSJS100.trim().equals("仕入（控80）"))
				freee.税区分 = "課対仕入（控80）8%（軽）";
			else
				freee.税区分 = "課対仕入8%（軽）";
		else if (purchase.CSJS220.trim().equals("10"))
			if (purchase.CSJS100.trim().equals("仕入（控80）"))
				freee.税区分 = "課対仕入（控80）10%";
			else
				freee.税区分 = "課対仕入10%";
		freee.決済期日 = Utility.getLastDayNextMonth(purchase.CSJS005);
		freee.取引先 = Partners.getPartnerName(purchase.CSJS302.trim());

		freees.add(freee);

	}
}

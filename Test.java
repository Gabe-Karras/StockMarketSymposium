package stockMarketProject;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class Test {
	public static void main(String[] args) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");
		// Start amount, annual percent/contribution, start alloc, end alloc, yield (int), annual increase (int), start date, end date
		WithdrawSimulator w = new WithdrawSimulator(1000000, 0.04, 0.8, 0.8, 2, 0, YearMonth.parse("05/1985", formatter), YearMonth.parse("05/2015", formatter));
		InvestSimulator i = new InvestSimulator(0, 1000, 0.8, 0.8, 2, 0, YearMonth.parse("05/1985", formatter), YearMonth.parse("05/2015", formatter));
		
		i.runSimulation();
		//w.runSimulation();
	}
}

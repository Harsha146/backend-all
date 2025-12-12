package in.in60minutes.beans;

import org.springframework.stereotype.Component;

@Component("excel")
public class ExcelPresentation implements IReport {

	@Override
	public void getPresentation() {
		System.out.println("getPresentation");
	}

}

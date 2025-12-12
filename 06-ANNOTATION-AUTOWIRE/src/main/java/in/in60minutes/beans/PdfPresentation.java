package in.in60minutes.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("pdf")
//@Primary
public class PdfPresentation implements IReport{

	/*
	 * public PdfPresentation() { // TODO Auto-generated constructor stub }
	 */

	@Override
	public void getPresentation() {
		System.out.println("PdfPresentation");
		
	}

}

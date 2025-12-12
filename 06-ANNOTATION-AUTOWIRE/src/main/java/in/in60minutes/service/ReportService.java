package in.in60minutes.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import in.in60minutes.beans.IReport;

@Service
public class ReportService {
	
	@Autowired
	@Qualifier("excel")
	private IReport report;
	
	public void getPresent() {
		System.out.println("....." +report.getClass().getName());
		report.getPresentation();
	}

}

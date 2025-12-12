package in.in60minutes.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.in60minutes.config.AppConfig;
import in.in60minutes.service.ReportService;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		ReportService bean = ctx.getBean(ReportService.class);
		
		bean.getPresent();

	}

}

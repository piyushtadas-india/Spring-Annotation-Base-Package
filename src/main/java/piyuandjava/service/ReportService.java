package piyuandjava.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.piyuandjava.dao.ReportDao;

@Component
public class ReportService {

	@Autowired
	@Qualifier("Orcale")
	ReportDao oracle;

	public void generateReport() {

		oracle.getReport();
		System.out.println("report generated... Thank you");
	}

}

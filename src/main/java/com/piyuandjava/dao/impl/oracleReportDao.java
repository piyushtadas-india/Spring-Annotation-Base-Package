package com.piyuandjava.dao.impl;

import org.springframework.stereotype.Component;

import com.piyuandjava.dao.ReportDao;

@Component("oracle")
public class oracleReportDao implements ReportDao {

	@Override
	public void getReport() {

		System.out.println("getting report form oracle DB..");

	}

}

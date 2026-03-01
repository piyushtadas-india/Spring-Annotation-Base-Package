package com.piyuandjava.dao.impl;

import org.springframework.stereotype.Component;

import com.piyuandjava.dao.ReportDao;

@Component("mysql")
public class MySQLReportDao implements ReportDao {

	@Override
	public void getReport() {

		System.out.println("getting report form Mysql DB..");

	}

}

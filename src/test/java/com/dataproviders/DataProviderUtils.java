package com.dataproviders;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.api.request.model.CreateJobPayload;
import com.api.request.model.UserCredentials;
import com.api.tests.CreateJobBeanMapper;
import com.api.utils.CSVReaderUtil;
import com.api.utils.ExcelReaderUtil;
import com.api.utils.FakerDataGenerator;
import com.api.utils.JsonReaderUtil;
import com.database.doa.CreateJobPayloadDao;
import com.dataproviders.api.bean.CreateJobBean;
import com.dataproviders.api.bean.UserBean;

public class DataProviderUtils {

	@DataProvider(name = "LoginApiDataProvider",parallel = true)
	public static Iterator<UserBean> loginApiDataProvider() {
		return CSVReaderUtil.loadCsv("testData/LoginCreds.csv",UserBean.class);
	}
	//Data provider needs to return something 
	// 1. []
	// 2.[][]
	//Iterator<>
	@DataProvider(name = "CreateJobAPIDataProvider",parallel = true)
	public static Iterator<CreateJobPayload> createJobDataProvider() {
		
		Iterator<CreateJobBean> createJobBeanIterator =CSVReaderUtil.loadCsv("testData/CreateJobData.csv", CreateJobBean.class);
		List<CreateJobPayload>  payLoadList= new ArrayList<CreateJobPayload>();
		CreateJobBean tempBean;
		CreateJobPayload tempPayload;
		while(createJobBeanIterator.hasNext()) {
			tempBean=createJobBeanIterator.next();
			tempPayload=CreateJobBeanMapper.mapper(tempBean);
			payLoadList.add(tempPayload);
			
		}
		return payLoadList.iterator();
	}
	
	
	@DataProvider(name = "CreateJobAPIFakerDataProvider",parallel = true)
	public static Iterator<CreateJobPayload> createJobFakeDataProvider() {
		String fakerCount=System.getProperty("fakerCount","5");
		int fakerCountInt = Integer.parseInt(fakerCount);
		Iterator<CreateJobPayload> payloadIterator =FakerDataGenerator.generateFakeCreateJobData(fakerCountInt);
		return payloadIterator;
	}
	
	@DataProvider(name = "LoginApiJsonDataProvider",parallel = true)
	public static Iterator<UserCredentials> loginApiJsonDataProvider() {
		return JsonReaderUtil.loadJson("testData/loginAPITestData.json",UserCredentials[].class);
	}
	@DataProvider(name = "CreateJobApiJsonDataProvider",parallel = true)
	public static Iterator<CreateJobPayload> createJobApiJsonDataProvider() {
		return JsonReaderUtil.loadJson("testData/CreateJobAPIData.json",CreateJobPayload[].class);
	}
	
	@DataProvider(name = "LoginApiExcelDataProvider",parallel = true)
	public static Iterator<UserCredentials> LoginApiExcelDataProvider() {
		return ExcelReaderUtil.loadTestData("testData/PhoenixTestData.xlsx","LoginTestData", UserCredentials.class);
	}
	@DataProvider(name = "createJobApiExcelDataProvider",parallel = true)
	public static Iterator<CreateJobPayload> createJobApiExcelDataProvider() {
		Iterator<CreateJobBean> iterator=ExcelReaderUtil.loadTestData("testData/PhoenixTestData.xlsx", "CreateJobTestData",CreateJobBean.class);
		
		List<CreateJobPayload>  payLoadList= new ArrayList<CreateJobPayload>();
		CreateJobBean tempBean;
		CreateJobPayload tempPayload;
		while(iterator.hasNext()) {
			tempBean=iterator.next();
			tempPayload=CreateJobBeanMapper.mapper(tempBean);
			payLoadList.add(tempPayload);
			
		}
		return payLoadList.iterator();
	}
	
	@DataProvider(name = "createJobApiDBDataProvider",parallel = true)
	public static Iterator<CreateJobPayload> createJobApiDBDataProvider() {
		List<CreateJobBean> beanList=CreateJobPayloadDao.getCreateJobPayloadData();
		List<CreateJobPayload> payloadList= new ArrayList<CreateJobPayload>();
		
		for(CreateJobBean createJobBean:beanList) {
			CreateJobPayload payload= CreateJobBeanMapper.mapper(createJobBean);
			payloadList.add(payload);
		}
		return payloadList.iterator();
	}
}

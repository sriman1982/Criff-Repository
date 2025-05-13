package com.springboot.sqlserver.controller;

import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.net.URLEncoder;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpressionException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.springboot.sqlserver.entity.Criff;
import com.springboot.sqlserver.service.CriffReportService;

@RestController
@RequestMapping(value = "/api/v1")
public class CriffController {
	private static final Logger logger = LoggerFactory.getLogger(CriffController.class);
	@Autowired
	private CriffReportService criffReportService;

	@GetMapping(value = "/test")
	@ResponseStatus(HttpStatus.OK)
	public String test() {
		logger.info("valid XML");
		return "woring";
	}

	@PostMapping(value = "/criffInfo")
	@ResponseStatus(HttpStatus.CREATED)
	public void criffObj(@RequestBody Criff criff) throws XPathExpressionException, ParserConfigurationException,
			SAXException, IOException, GeneralSecurityException, InterruptedException {
		criffReportService.praseXml(criff);
	}

	@PostMapping(value = "/xmlGen")
	@ResponseStatus(HttpStatus.CREATED)
	public void xmlGen(@RequestBody Criff criff) throws XPathExpressionException, ParserConfigurationException,
			SAXException, IOException, GeneralSecurityException, InterruptedException {
		criffReportService.xmlGeneration(criff);
	}

	/*
	 * @PostMapping(value = "/loanInfo") public int loanInfo(@RequestBody Criff
	 * criff) throws XPathExpressionException, ParserConfigurationException,
	 * SAXException, IOException, GeneralSecurityException, InterruptedException {
	 * return criffReportService.loanInfo(criff); }
	 */

	/*
	 * @GetMapping("/SinglecriffRecord") public void SinglecriffRecord() throws
	 * XPathExpressionException, ParserConfigurationException, SAXException,
	 * IOException, GeneralSecurityException, InterruptedException { Criff criff =
	 * criffReportService.getCriffRecords(); logger.info("total records::: "+
	 * criff.toString()); criffReportService.praseXml(criff); }
	 */

	/*
	 * private List<Criff> getCampDataAPAndROAP(String campaign_ListUrls) throws
	 * JsonMappingException, JsonProcessingException { List<Criff> responseData =
	 * null; try { responseData = getDataFromApi(campaign_ListUrls); } catch
	 * (Exception e) { logger.info("google sheet api response No records found:::" +
	 * e); } return responseData; }
	 */

	@GetMapping("/criffRest")
	public void CriffRestApi() throws XPathExpressionException, ParserConfigurationException, SAXException, IOException,
			GeneralSecurityException, InterruptedException {
		List<Criff> artist = criffReportService.getCriffTotalRecords();
		logger.info("total records::: " + artist.size());
		Criff criff = new Criff();
		for (int i = 0; i < artist.size(); i++) {
			logger.info("record::: " + i);
			criff = artist.get(i);
			// criffReportService.praseXml(criff);
			criffReportService.xmlGeneration(criff);
		}
	}

	@GetMapping("/googleRestApi")
	public void QuickCibilToCriffTableRestApi() throws XPathExpressionException, ParserConfigurationException,
			SAXException, IOException, GeneralSecurityException, InterruptedException {
		String AP_URL = "https://script.google.com/macros/s/AKfycbyrW0LN84Dry1fZLqLv-C5qY-DyApSjzTRcpg0UJS1NuUJETQYvSDXUSbthk9sIN_w0/exec";
		List<Criff> artist = getDataFromApi(AP_URL);
		logger.info("total records::: " + artist.size());
		Criff criff = new Criff();
		for (int i = 0; i < artist.size(); i++) {
			criff = artist.get(i);
			// criffReportService.praseXml(criff);
			// criffReportService.xmlGeneration(criff);
		}
	}

	private List<Criff> getDataFromApi(String c) throws JsonMappingException, JsonProcessingException {
		ResponseEntity<String> response = new RestTemplate().getForEntity(c, String.class);
		ObjectMapper objectMapper;
		List<Criff> responseDataObj = null;
		System.out.println("Response from API: " + response.getBody());

		if (response != null) {
			String stringArry = response.getBody().toString();
			objectMapper = new ObjectMapper();
			responseDataObj = objectMapper.readValue(stringArry, new TypeReference<List<Criff>>() {
			});
		}
		return responseDataObj;
	}

	public void tests() {
		String data = "Sep:2017,000/XXX|Aug:2017,177/XXX|Jul:2017,146/XXX|Jun:2017,115/XXX|May:2017,085/XXX|Apr:2017,054/XXX|Mar:2017,024/XXX|Feb:2017,000/XXX|Jan:2017,060/XXX|Dec:2016,030/XXX|Nov:2016,030/XXX|Oct:2016,000/XXX|Sep:2016,030/XXX|Aug:2016,000/XXX|Jul:2016,XXX/XXX|Jun:2016,XXX/XXX|May:2016,XXX/XXX|Apr:2016,XXX/XXX|Mar:2016,XXX/XXX|Feb:2016,XXX/XXX|Jan:2016,XXX/XXX|Dec:2015,XXX/XXX|Nov:2015,XXX/XXX|Oct:2015,XXX/XXX|Sep:2015,XXX/XXX|Aug:2015,XXX/XXX|";
		String[] arrOfStr = data.split("\\|");
		for (String w : arrOfStr) {
			String finalString = getSubFinatString(w);
			if (finalString.equalsIgnoreCase("XXX")) {

			}
			logger.info(finalString);
		}
	}

	private String getSubFinatString(String data) {
		int commaIndex = data.indexOf(",");
		int slashIndex = data.indexOf("/");
		String extractedSubstring = data.substring(commaIndex + 1, slashIndex);
		return extractedSubstring;
	}
}

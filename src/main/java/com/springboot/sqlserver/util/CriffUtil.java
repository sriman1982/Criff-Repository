package com.springboot.sqlserver.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CriffUtil {
	public int ranDomNum() throws InterruptedException {
		Random r = new Random(System.currentTimeMillis());
		Thread.sleep(200);
		return ((1 + r.nextInt(2)) * 10000 + r.nextInt(10000));
	}

	public String timeStamp() {
		String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
		return timestamp;
	}

	public String getFirstXmlPart(String xml) {
		String firstXml = null;
		try {
			URL url = new URL(xml);

			// Open a connection to the URL
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			// Check if the response code is OK (200)
			int responseCode = connection.getResponseCode();
			if (responseCode == HttpURLConnection.HTTP_OK) {
				// Read the response from the input stream
				BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				String inputLine;
				StringBuilder response = new StringBuilder();
				// Append each line from the response to the StringBuilder
				while ((inputLine = in.readLine()) != null) {
					response.append(inputLine).append("\n");
				}
				// Close the input stream
				in.close();
				firstXml = getFirstXmlPart(response);
//				System.out.println("first Oocr:  "+firstXml);
//				ByteArrayInputStream input = new ByteArrayInputStream(response.toString().getBytes());
//				 DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
//		         DocumentBuilder builder = factory.newDocumentBuilder();
//		         Document doc = builder.parse(input);
//		         doc.getDocumentElement().normalize();
//		         Element rootElement = doc.getDocumentElement();
//		         System.out.println("Root element: " + rootElement.getNodeName());
			} else {
				System.out.println("GET request failed, Response Code: " + responseCode);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return firstXml;
	}

	private static String getFirstXmlPart(StringBuilder response) {
		// TODO Auto-generated method stub
		String regex = "<INDV-REPORT-FILE>(.*?)</INDV-REPORT-FILE>";
		Pattern pattern = Pattern.compile(regex, Pattern.DOTALL);
		Matcher matcher = pattern.matcher(response);
		String firstOccurrence = null;
		if (matcher.find()) {
			firstOccurrence = matcher.group(0); // Group 0 is the entire match
			//System.out.println("First Occurrence of <INDV-REPORT-FILE>: \n" + firstOccurrence);
		} else {
			System.out.println("No match found.");
		}
		return firstOccurrence;
	}

}

package com.creatio.crm.framework.utilies;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class PdfUtil {

	public static String getText(String filepath) {

		String text = "";

		try {
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/File/" + filepath);

			PDDocument pdf = PDDocument.load(fis);

			PDFTextStripper tx = new PDFTextStripper();

			text = tx.getText(pdf);

		} catch (FileNotFoundException e) {

			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}

		return text;
	}

}

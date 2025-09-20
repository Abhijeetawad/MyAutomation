package intermediate;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Sparametrization {
	
	/**
	 * @param args
	 * @throws IOException 
	 * @throws EncryptedDocumentException 
	 */
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream file = new FileInputStream("C:\\Users\\abhij\\Desktop\\Automation files\\testdata.xlsx");
		
		String value= WorkbookFactory.create(file).getSheet("Creds").getRow(0).getCell(0).getStringCellValue();
		
		System.out.println(value);
	}

}
 
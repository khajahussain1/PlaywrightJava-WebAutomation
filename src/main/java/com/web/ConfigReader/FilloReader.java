package com.web.ConfigReader;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;

public class FilloReader {

    public static String filePath=".//src//test//resources//TestData//testData.xlsx";
    public static Connection con=null;
    public static Recordset rs=null;
    public static Fillo fillo=new Fillo();

        public static String readExcelValue(String testCaseName, String fieldName) throws FilloException {
            String fieldValue = null;
            // Use the actual path to your workbook
            try{
            con = fillo.getConnection(filePath);
            String query = "SELECT * FROM Sheet1 WHERE TestCaseName = '" + testCaseName + "'";
            rs = con.executeQuery(query);

            while (rs.next()) {
                fieldValue = rs.getField(fieldName);
            }
        }catch (Exception e){
                throw new FilloException(e.getMessage());
            }

//            records.close();
//            connection.close();
            return fieldValue;
        }

        public static void updateExcelValue(String testCaseName, String fieldName) throws FilloException {
            String query = "UPDATE Sheet1 SET Status = 'Pass' WHERE TestCaseName = 'Login'";

            try{
                con.executeUpdate(query);

            }catch (Exception e){
                throw new FilloException(e.getMessage());
            }
        }

    }



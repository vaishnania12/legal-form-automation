package com.sample.lawfirm.data;
import org.testng.annotations.DataProvider;
import java.io.*;import java.nio.charset.StandardCharsets;import java.util.*;
public class CsvDataProvider {
 @DataProvider(name="validationData") public static Object[][] data() throws IOException {
  List<Object[]> rows=new ArrayList<>();
  try(BufferedReader r=new BufferedReader(new InputStreamReader(Objects.requireNonNull(CsvDataProvider.class.getResourceAsStream("/test-data/intake-validation.csv")),StandardCharsets.UTF_8))){
   String line;boolean header=true;while((line=r.readLine())!=null){if(header){header=false;continue;}if(line.isBlank())continue;String[] c=line.split(",",-1);if(c.length!=8)throw new IllegalArgumentException("Expected 8 CSV columns: "+line);rows.add(new Object[]{c[0],c[1],c[2],c[3],c[4],c[5],Boolean.parseBoolean(c[6]),c[7]});}
  }return rows.toArray(new Object[0][]);
 }
}
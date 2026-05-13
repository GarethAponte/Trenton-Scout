import java.io.IOException;
import java.net.URL;
import java.util.Scanner;
//too many words printed!!!
public class MyProgram
{
  public static void main(String[] args)
  {
      String urlString ="https://pacf.org/grants-scholarships/scholarships/scholarships-for-students/";
      System.out.println("Trenton-Scout Pipeline: DONE!!!");
      // Initial setup for job and scholarship scraper
      try{
          URL url = new URL(urlString); //Used to view html text
          Scanner sc=new Scanner(url.openStream());
          
          while (sc.hasNextLine()){
              String line =sc.nextLine().replaceAll("<[^>]*>"," ").trim().replaceAll("\\s+"," ").trim(); // try to get rid of html garbage
              if ( line.contains("Trenton")  ){ //only get local results
                  System.out.println(line);
              }
            
              
          }
          
      }
      catch (Exception e){
          System.out.println("Error: "+e.getMessage());
      }
    
    }
}

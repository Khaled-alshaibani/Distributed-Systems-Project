package url;

import java.io.*;
import java.net.*;

public class url {
   public static void main(String[] args) {
      try {
         @SuppressWarnings("deprecation")
         URL url = new URL("https://www.freecodecamp.org");
         HttpURLConnection conn = (HttpURLConnection) url.openConnection();

         conn.setRequestMethod("GET");
         conn.setRequestProperty("User-Agent", "Mozilla/5.0");

         String contentType = conn.getHeaderField("Content-Type");
         long contentLength = conn.getContentLengthLong();

         InputStream inputStream = conn.getInputStream();
         BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
         
         String line;

         while ((line = reader.readLine()) != null) {
            System.out.println(line);
         }

      } catch (IOException e) {
         e.printStackTrace();
      }
   }
}

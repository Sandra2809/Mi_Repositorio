
package pe.com.misterpet.util;


public class StringManager {
    public static String convertUTF8(String str) throws Exception{
        return new String(str.getBytes("ISO-8859-1"),"UTF-8");
    }
}

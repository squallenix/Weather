/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package weather;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.swing.SwingUtilities;
import org.json.JSONObject;

/**
 *
 * @author Kuusen
 */
public class Weather {
public static String city;
public static String temp;
public static String condition;

public static void WeatherFetch(String city)
{
    
    String key="3a6572659ca142ac96a190822251407";
    String urlString="http://api.weatherapi.com/v1/current.json?key="+key+"&q="+Weather.city+"&aqi=no";
    try
    {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection)url.openConnection();
        conn.setRequestMethod("GET");
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while((line=reader.readLine())!= null)
        {
            response.append(line);
        }
        reader.close();
        JSONObject obj = new JSONObject(response.toString());
        double temperature = obj.getJSONObject("current").getDouble("temp_c");
        String condition = obj.getJSONObject("current").getJSONObject("condition").getString("text");
        Weather.temp=String.valueOf(temperature);
        Weather.condition=condition;
    }
    catch(Exception e)
    {
        
    }
        
}
    


    public static void main(String[] args) {
        // TODO code application logic here
        SwingUtilities.invokeLater(()->{
            mainFrame m = new mainFrame();
        }
        );
    }
    
}

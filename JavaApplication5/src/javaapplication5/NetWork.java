package javaapplication5;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.charset.Charset;
public class NetWork
{
    public String enter(String hostname)
    {
        try
        {
            Socket socket = new Socket(hostname,80);
            String request = "GET /index.html HTTP/1.1\r\nHost: " + hostname + "\r\n\r\n";
            byte[] brequest = request.getBytes(Charset.forName("UTF-8"));
            OutputStream out = socket.getOutputStream();
            out.write(brequest);
            
            InputStream input = socket.getInputStream();
            DataInputStream datainput = new DataInputStream(input);
            String responsebuffer = "";
            String line;
            while(true)
            { 
                line = datainput.readLine();
                responsebuffer = responsebuffer.concat(line);
                if(line.contains("</HTML>"))
                {
                    return responsebuffer.substring(responsebuffer.indexOf("<HTML"));
                }
                    else if(line.contains("</html>"))
                {
                    return responsebuffer.substring(responsebuffer.indexOf("<html"));
                }
            }
        }
        catch(UnknownHostException e)
        {
            return "<html>Server Not Found</html>";
        }
        catch(IOException e)
        {
            return "<html>Unable to Connect to Server:Connection Timed Out</html>";
        }
        
    }
}

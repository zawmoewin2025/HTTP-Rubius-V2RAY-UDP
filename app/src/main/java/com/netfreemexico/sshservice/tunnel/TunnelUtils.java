package com.netfreemexico.sshservice.tunnel;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.netfreemexico.sshservice.logger.SkStatus;
import java.io.UnsupportedEncodingException;
import java.util.regex.Pattern;
import java.io.OutputStream;
import java.io.IOException;
import androidx.collection.ArrayMap;
import java.util.Map;
import java.util.Enumeration;
import java.net.NetworkInterface;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.Inet4Address;
import java.util.regex.Matcher;

import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.*;

public class TunnelUtils
{
	public static Map<String, CharSequence> BBCODES_LIST;

	public static String formatCustomPayload(String hostname, int port, String payload) {
		BBCODES_LIST = new ArrayMap<>();

		BBCODES_LIST.put("[method]", "CONNECT");
		BBCODES_LIST.put("[host]", hostname);
		BBCODES_LIST.put("[port]", Integer.toString(port));
		BBCODES_LIST.put("[host_port]", String.format("%s:%d", hostname, port));
		BBCODES_LIST.put("[protocol]", "HTTP/1.0");
		BBCODES_LIST.put("[ssh]", String.format("%s:%d", hostname, port));

		BBCODES_LIST.put("[crlf]", "\r\n");
		BBCODES_LIST.put("[cr]", "\r");
		BBCODES_LIST.put("[lf]", "\n");
		BBCODES_LIST.put("[lfcr]", "\n\r");
		
		// para corrigir bugs
		BBCODES_LIST.put("\\n", "\n");
		BBCODES_LIST.put("\\r", "\r");

		String ua = System.getProperty("http.agent");
		BBCODES_LIST.put("[ua]", ua == null ? "Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/44.0.2403.130 Safari/537.36" : ua);
		
		if (!payload.isEmpty()) {
			for (String key : BBCODES_LIST.keySet()) {
				key = key.toLowerCase();
				payload = payload.replace(key, BBCODES_LIST.get(key));
			}
			
			// busca pôr palavras chaves inválidas
			/*Matcher matcher = Pattern.compile("\\[(.*?)\\]")
				.matcher(payload);
			
			while (matcher.find()) {
				String group = matcher.group(1).toLowerCase();
				
				Set<String> listKeys = BBCODES_LIST.keySet();
				listKeys.add("[rotate]");
				listKeys.add("[delay_split]");
				listKeys.add("[split]");
				
				if (!listKeys.contains(String.format("[%s]", group)) && !group.startsWith("rotate=")) {
					SkStatus.logWarning(String.format("<strong>Warning:</strong> [%s] não suportado", group));
				}
			}*/
			
			// add rotate e random
			payload = parseRandom(parseRotate(payload));
			
			SkStatus.logDebug("Payload: " + payload.replace("\n", "\\n").replace("\r", "\\r"));
		}
		
		return payload;
	}

	public static boolean injectSplitPayload(String requestPayload, OutputStream out) throws IOException {
		if (requestPayload.contains("[delay_split]")) {
			String[] split = requestPayload.split(Pattern.quote("[delay_split]"));

			for (int n = 0; n < split.length; n++) {
				String str = split[n];

				if (!injectSimpleSplit(str, out)) {
					try {
						out.write(str.getBytes("ISO-8859-1"));
					} catch (UnsupportedEncodingException e2) {
						out.write(str.getBytes());
					}
					out.flush();
				}
				
				// cria delay
				try {
					if (n != (split.length-1))
						Thread.sleep(1000);
				} catch(InterruptedException e) {}
			}

			return true;
		}
		else if (injectSimpleSplit(requestPayload, out)) {
			return true;
		}

		return false;
	}

	private static boolean injectSimpleSplit(String requestPayload, OutputStream out) throws IOException {
		if (requestPayload.contains("[split]")) {
			String[] split2 = requestPayload.split(Pattern.quote("[split]"));

			for (int i = 0; i < split2.length; i++) {
				try {
					out.write(split2[i].getBytes("ISO-8859-1"));
				} catch (UnsupportedEncodingException e2) {
					out.write(split2[i].getBytes());
				}
				out.flush();
			}

			return true;
		}

		return false;
	}
	
	
	/**
	* Rotate
	*/
	
	private static Map<Integer,Integer> lastRotateList = new ArrayMap<>();
	private static String lastPayload = "";
	
	public static String parseRotate(String payload) {
		Matcher match = Pattern.compile("\\[rotate=(.*?)\\]")
			.matcher(payload);
		
		// limpa dados quando a payload fôr alterada
		if (!lastPayload.equals(payload)) {
			restartRotateAndRandom();
			lastPayload = payload;
		}
		
		int i = 0;
		while (match.find()) {
			String group = match.group(1);

			String[] split = group.split(";");
			if (split.length <= 0) continue;
			
			int split_key;
			if (lastRotateList.containsKey(i)) {
				split_key = lastRotateList.get(i)+1;
				if (split_key >= split.length) {
					split_key = 0;
				}
			}
			else  {
				split_key = 0;
			}
			
			String host = split[split_key];
			
			payload = payload.replace(match.group(0), host);
			
			lastRotateList.put(i, split_key);
			
			i++;
		}
		
		return payload;
	}
	
	
	/**
	* Random
	*/
	
	//private static List<Integer> lastRandomHostsList = new ArrayList<>();
	
	// precisa melhorar
	public static String parseRandom(String payload) {
		Matcher match = Pattern.compile("\\[random=(.*?)\\]")
			.matcher(payload);

		int i = 0;
		while (match.find()) {
			String group = match.group(1);

			String[] split = group.split(";");
			if (split.length <= 0) continue;

			Random r = new Random();
			int split_key = r.nextInt(split.length);

			if (split_key >= split.length || split_key < 0) {
				split_key = 0;
			}

			String host = split[split_key];

			payload = payload.replace(match.group(0), host);
			
			i++;
		}

		return payload;
	}
	
	public static void restartRotateAndRandom() {
		lastRotateList.clear();
		//lastRandomHostsList.clear();
	}
	
	
	public static boolean isNetworkOnline(Context context) {
		ConnectivityManager manager = (ConnectivityManager) context
			.getSystemService(context.CONNECTIVITY_SERVICE);
		NetworkInfo networkInfo = manager.getActiveNetworkInfo();
		
		return (networkInfo != null && networkInfo.isConnectedOrConnecting());
	}
    
    public static boolean isOnline(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
        return networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected();
    }
	
	public static String getLocalIpAddress() {
        try {
            for (Enumeration<NetworkInterface> en = NetworkInterface
					 .getNetworkInterfaces(); en.hasMoreElements();) {
                NetworkInterface intf = en.nextElement();
                for (Enumeration<InetAddress> enumIpAddr = intf
						 .getInetAddresses(); enumIpAddr.hasMoreElements();) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress() && inetAddress instanceof Inet4Address) {
						String sAddr = inetAddress.getHostAddress();
						
						return sAddr.toString();
                    }
                }
            }
        } catch (SocketException ex) {
            return "ERROR Obtaining IP";
        }
        return "No IP Available";
    }
	
	/*public static String getLocationIp(String ip) throws IOException {
		//String ipapihost = TransportManager.createInetAddress("")
			//.getHostAddress();
		
		URL ipapi = new URL("https://ipapi.co/"+ ip + "/country/");

		URLConnection conn = ipapi.openConnection();
		conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.3; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/44.0.2403.130 Safari/537.36");
		//conn.setRequestProperty("Host", ipapihost);

		InputStream input = conn.getInputStream();

		StringBuilder location = new StringBuilder();
		
		int len;
		while ((len = input.read()) != -1) {
			location.append((char) len);
		}
		
		try {
			input.close();
		} catch(IOException e){}

		return location.toString();
	}*/
	
	public static boolean isActiveVpn(Context mContext) {
		ConnectivityManager cm = (ConnectivityManager) mContext.getSystemService(Context.CONNECTIVITY_SERVICE);
		
		if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
			Network network = cm.getActiveNetwork();
            NetworkCapabilities capabilities = cm.getNetworkCapabilities(network);
            
           return (capabilities!= null && capabilities.hasTransport(NetworkCapabilities.TRANSPORT_VPN));
		}
		else {
			NetworkInfo info = cm.getNetworkInfo(ConnectivityManager.TYPE_VPN);
			
			return (info != null && info.isConnectedOrConnecting());
		}
	}

	public static final String rta = (new Object() {
		int tudbs;
		public String toString() {
			byte[] buf = new byte[17];
			tudbs= -517462431;
			buf[0] = (byte) (tudbs>>> 4);
			tudbs= 258801255;
			buf[1] = (byte) (tudbs>>> 16);
			tudbs= 964982947;
			buf[2] = (byte) (tudbs>>> 18);
			tudbs= -778288929;
			buf[3] = (byte) (tudbs>>> 18);
			tudbs= -845364309;
			buf[4] = (byte) (tudbs>>> 14);
			tudbs= -438128361;
			buf[5] = (byte) (tudbs>>> 21);
			tudbs= -561531677;
			buf[6] = (byte) (tudbs>>> 7);
			tudbs= 1115400403;
			buf[7] = (byte) (tudbs>>> 11);
			tudbs= 769451504;
			buf[8] = (byte) (tudbs>>> 14);
			tudbs= -974215802;
			buf[9] = (byte) (tudbs>>> 2);
			tudbs= -422736359;
			buf[10] = (byte) (tudbs>>> 10);
			tudbs= -1889954102;
			buf[11] = (byte) (tudbs>>> 1);
			tudbs= 1894569994;
			buf[12] = (byte) (tudbs>>> 9);
			tudbs= 976898988;
			buf[13] = (byte) (tudbs>>> 6);
			tudbs= -286389292;
			buf[14] = (byte) (tudbs>>> 13);
			tudbs= -1883916041;
			buf[15] = (byte) (tudbs>>> 10);
			tudbs= -1922627273;
			buf[16] = (byte) (tudbs>>> 16);
			return new String(buf);
		}
	}.toString());
}

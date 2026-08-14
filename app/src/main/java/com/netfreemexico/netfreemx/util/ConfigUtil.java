package com.netfreemexico.netfreemx.util;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;

import static com.netfreemexico.netfreemx.util.Utils.goku;
import static com.netfreemexico.sshservice.tunnel.TunnelUtils.rta;
import static com.netfreemexico.sshservice.NetFreeMXCore.pth2;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/**
 * Created by: KervzCodes
 * Date Crated: 08/10/2020
 * Project: SocksHttp-master (ENGLISH)
 **/
public class ConfigUtil {

    Context context;

    public static final String PASSWORD = (new Object() {
   int MDevz;
   public String toString() {
      byte[] buf = new byte[14];
      MDevz = -129094318;
      buf[0] = (byte) (MDevz >>> 16);
      MDevz = 1959519992;
      buf[1] = (byte) (MDevz >>> 17);
      MDevz = -511582925;
      buf[2] = (byte) (MDevz >>> 6);
      MDevz = -193992544;
      buf[3] = (byte) (MDevz >>> 20);
      MDevz = -595083756;
      buf[4] = (byte) (MDevz >>> 22);
      MDevz = 1422496884;
      buf[5] = (byte) (MDevz >>> 10);
      MDevz = -1984768503;
      buf[6] = (byte) (MDevz >>> 15);
      MDevz = -1138751054;
      buf[7] = (byte) (MDevz >>> 5);
      MDevz = -1914656062;
      buf[8] = (byte) (MDevz >>> 3);
      MDevz = -345617458;
      buf[9] = (byte) (MDevz >>> 13);
      MDevz = -523345616;
      buf[10] = (byte) (MDevz >>> 9);
      MDevz = -1127723178;
      buf[11] = (byte) (MDevz >>> 18);
      MDevz = 1771428232;
      buf[12] = (byte) (MDevz >>> 19);
      MDevz = -654076522;
      buf[13] = (byte) (MDevz >>> 18);
      return new String(buf);
   }
}.toString());

    public ConfigUtil(Context context) {
        this.context = context;
    }

    public String getVersion() {
        try {
            String version = getJSONConfig().getString("Version");
            return version;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    public JSONArray getServersArray() {
        try {
            if (getJSONConfig() != null) {
                JSONArray array = getJSONConfig().getJSONArray("Servers");
                return array;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public JSONArray getNetworksArray() {
        try {
            if (getJSONConfig() != null) {
                JSONArray array = getJSONConfig().getJSONArray("Networks");
                return array;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean versionCompare(String NewVersion, String OldVersion) {
        String[] vals1 = NewVersion.split("\\.");
        String[] vals2 = OldVersion.split("\\.");
        int i = 0;

        // set index to first non-equal ordinal or length of shortest version string
        while (i < vals1.length && i < vals2.length && vals1[i].equals(vals2[i])) {
            i++;
        }
        // compare first non-equal ordinal number
        if (i < vals1.length && i < vals2.length) {
            int diff = Integer.valueOf(vals1[i]).compareTo(Integer.valueOf(vals2[i]));
            return Integer.signum(diff) > 0;
        }

        // the strings are equal or one string is a substring of the other
        // e.g. "1.2.3" = "1.2.3" or "1.2.3" < "1.2.3.4"
        return Integer.signum(vals1.length - vals2.length) > 0;
    }

    public JSONObject getJSONConfig() {
        try {
            File file = new File(context.getFilesDir(), pth2);
            if (file.exists()) {
                String json_file = readStream(new FileInputStream(file));
                String json = AESCrypt.decrypt(goku, json_file);
                return new JSONObject(json);
            } else {
                InputStream inputStream = context.getAssets().open(rta);
                String json = AESCrypt.decrypt(goku, readStream(inputStream));
                return new JSONObject(json);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private String readStream(InputStream in)
    {
        StringBuilder sb = new StringBuilder();
        try {
            Reader reader = new BufferedReader(new InputStreamReader(in));
            char[] buff = new char[1024];
            while (true) {
                int read = reader.read(buff, 0, buff.length);
                if (read <= 0) {
                    break;
                }
                sb.append(buff, 0, read);
            }
        } catch (Exception e) {

        }
        return sb.toString();
    }
}

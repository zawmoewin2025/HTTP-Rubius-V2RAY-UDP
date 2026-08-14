package com.netfreemexico.sshservice.util;

import android.content.Context;
import com.netfreemexico.sshservice.util.Cripto;
import com.netfreemexico.netfreemx.R;

/**
 * @author Skank3r
 */
public class SkProtect {

	private static final String TAG = SkProtect.class.getSimpleName();
	
	private static final String a = (new Object() {
		int MDevz;
		public String toString() {
			byte[] buf = new byte[27];
			MDevz = -1351198520;
			buf[0] = (byte) (MDevz >>> 6);
			MDevz = -1528142092;
			buf[1] = (byte) (MDevz >>> 4);
			MDevz = -1688344341;
			buf[2] = (byte) (MDevz >>> 22);
			MDevz = 1259823181;
			buf[3] = (byte) (MDevz >>> 15);
			MDevz = 66238184;
			buf[4] = (byte) (MDevz >>> 4);
			MDevz = 1972055477;
			buf[5] = (byte) (MDevz >>> 11);
			MDevz = -741628016;
			buf[6] = (byte) (MDevz >>> 11);
			MDevz = 142290115;
			buf[7] = (byte) (MDevz >>> 5);
			MDevz = 2114107758;
			buf[8] = (byte) (MDevz >>> 7);
			MDevz = -2016681270;
			buf[9] = (byte) (MDevz >>> 1);
			MDevz = -1111641408;
			buf[10] = (byte) (MDevz >>> 7);
			MDevz = -1459522123;
			buf[11] = (byte) (MDevz >>> 2);
			MDevz = 1889323896;
			buf[12] = (byte) (MDevz >>> 9);
			MDevz = 233028362;
			buf[13] = (byte) (MDevz >>> 18);
			MDevz = -694968221;
			buf[14] = (byte) (MDevz >>> 20);
			MDevz = -1650943784;
			buf[15] = (byte) (MDevz >>> 6);
			MDevz = -656459783;
			buf[16] = (byte) (MDevz >>> 17);
			MDevz = 744298005;
			buf[17] = (byte) (MDevz >>> 17);
			MDevz = 1802970359;
			buf[18] = (byte) (MDevz >>> 19);
			MDevz = 2102793931;
			buf[19] = (byte) (MDevz >>> 1);
			MDevz = 1210814091;
			buf[20] = (byte) (MDevz >>> 5);
			MDevz = 1811945872;
			buf[21] = (byte) (MDevz >>> 6);
			MDevz = 1147362198;
			buf[22] = (byte) (MDevz >>> 3);
			MDevz = -646802747;
			buf[23] = (byte) (MDevz >>> 22);
			MDevz = -1628936937;
			buf[24] = (byte) (MDevz >>> 8);
			MDevz = -1087524417;
			buf[25] = (byte) (MDevz >>> 13);
			MDevz = 58990093;
			buf[26] = (byte) (MDevz >>> 6);
			return new String(buf);
		}
	}.toString());
	
	private static final String b = (new Object() {
		int MDevz;
		public String toString() {
			byte[] buf = new byte[11];
			MDevz = -884570725;
			buf[0] = (byte) (MDevz >>> 19);
			MDevz = -586804666;
			buf[1] = (byte) (MDevz >>> 22);
			MDevz = 902954168;
			buf[2] = (byte) (MDevz >>> 18);
			MDevz = -1675811919;
			buf[3] = (byte) (MDevz >>> 22);
			MDevz = 782303474;
			buf[4] = (byte) (MDevz >>> 11);
			MDevz = -2110200336;
			buf[5] = (byte) (MDevz >>> 9);
			MDevz = -1162319437;
			buf[6] = (byte) (MDevz >>> 23);
			MDevz = 1238450569;
			buf[7] = (byte) (MDevz >>> 2);
			MDevz = 1767634566;
			buf[8] = (byte) (MDevz >>> 24);
			MDevz = 237295445;
			buf[9] = (byte) (MDevz >>> 4);
			MDevz = -1758254408;
			buf[10] = (byte) (MDevz >>> 20);
			return new String(buf);
		}
	}.toString());
	
	// Assinatura da Google Play
	//private static final String APP_SIGNATURE = "XbhYZ4Bz/9F4cWLIDMg0wl/+jl8=\n";

	private static SkProtect mInstance;

	private Context mContext;
	
	public static void init(Context context) {
		if (mInstance == null) {
			mInstance = new SkProtect(context);

			// This method will print your certificate signature to the logcat.
			//AndroidTamperingProtectionUtils.getCertificateSignature(context);
		}
	}

	private SkProtect(Context context) {
		mContext = context;
	}
	
	/*public void tamperProtect() {
		AndroidTamperingProtection androidTamperingProtection = new AndroidTamperingProtection.Builder(mContext, APP_SIGNATURE)
			.installOnlyFromPlayStore(false) // By default is set to false.
			.build();

		if (!androidTamperingProtection.validate()) {
			throw new RuntimeException();
		}
	}*/
	
	public void simpleProtect() {
		if (!a.equals(mContext.getPackageName().toLowerCase()) ||
				!mContext.getString(R.string.app_name).toLowerCase().equals(b)) {
			throw new RuntimeException();
		}
	}

	public static void CharlieProtect() {
		if (mInstance == null) return;
			
		mInstance.simpleProtect();
		
		// ative apenas ao enviar pra PlayStore
		//mInstance.tamperProtect();
	}
}

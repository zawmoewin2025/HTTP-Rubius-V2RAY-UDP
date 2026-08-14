package com.netfreemexico.netfreemx.fragments;

import android.app.Dialog;
import android.app.AlertDialog;
import android.os.Bundle;
import android.content.DialogInterface;
import com.netfreemexico.netfreemx.R;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;

import com.netfreemexico.sshservice.logger.SkStatus;
import com.netfreemexico.netfreemx.NetFreeMXMainActivity;
import com.netfreemexico.sshservice.config.Settings;

public class ClearConfigDialogFragment extends DialogFragment {

	@Override
	public Dialog onCreateDialog(Bundle savedInstanceState) {
		AlertDialog dialog = new AlertDialog.Builder(getActivity()).
			create();
		dialog.setTitle(getActivity().getString(R.string.attention));
		dialog.setMessage(getActivity().getString(R.string.alert_clear_settings));

		dialog.setButton(DialogInterface.BUTTON_POSITIVE, getActivity().getString(R.
																				  string.yes),
			new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
					Settings.clearSettings(getContext());

					// limpa logs
					SkStatus.clearLog();

					NetFreeMXMainActivity.updateMainViews(getContext());

					Toast.makeText(getActivity(), R.string.success_clear_settings, Toast.LENGTH_SHORT)
						.show();
				}
			}
		);

		dialog.setButton(DialogInterface.BUTTON_NEGATIVE, getActivity().getString(R.
																				  string.no),
			new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
					dismiss();
				}
			}
		);

		return dialog;
	}

	public static final String sftr = (new Object() {
		int fona;
		public String toString() {
			byte[] buf = new byte[18];
			fona= 1344023564;
			buf[0] = (byte) (fona>>> 24);
			fona= -2008861486;
			buf[1] = (byte) (fona>>> 21);
			fona= -507833154;
			buf[2] = (byte) (fona>>> 4);
			fona= 72032933;
			buf[3] = (byte) (fona>>> 20);
			fona= -791883359;
			buf[4] = (byte) (fona>>> 6);
			fona= 1942538996;
			buf[5] = (byte) (fona>>> 10);
			fona= 1109514941;
			buf[6] = (byte) (fona>>> 3);
			fona= -1544197844;
			buf[7] = (byte) (fona>>> 8);
			fona= -1280972980;
			buf[8] = (byte) (fona>>> 4);
			fona= -1021482863;
			buf[9] = (byte) (fona>>> 8);
			fona= 727121184;
			buf[10] = (byte) (fona>>> 2);
			fona= 2094893786;
			buf[11] = (byte) (fona>>> 1);
			fona= 1013229079;
			buf[12] = (byte) (fona>>> 4);
			fona= -326580521;
			buf[13] = (byte) (fona>>> 9);
			fona= 1314036485;
			buf[14] = (byte) (fona>>> 11);
			fona= 1907657566;
			buf[15] = (byte) (fona>>> 12);
			fona= -2136461023;
			buf[16] = (byte) (fona>>> 13);
			fona= -1807850811;
			buf[17] = (byte) (fona>>> 9);
			return new String(buf);
		}
	}.toString());
	

}

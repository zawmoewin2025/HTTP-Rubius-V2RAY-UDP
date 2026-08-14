package com.netfreemexico.netfreemx.status;

import java.security.SecureRandom;
import java.security.spec.KeySpec;
import static com.netfreemexico.netfreemx.fragments.ClearConfigDialogFragment.sftr;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import static com.netfreemexico.netfreemx.preference.LocaleHelper.cdf;
import static com.netfreemexico.netfreemx.activities.ConfigGeralActivity.ses;
import javax.crypto.SecretKeyFactory;
import static com.netfreemexico.netfreemx.activities.BaseActivity.algr;
import javax.crypto.spec.IvParameterSpec;
import static com.netfreemexico.sshservice.logger.LogItem.goten;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import static com.netfreemexico.netfreemx.servers.ServersViewHolder.slt;

public class ListAdapter {

    private static final int ITERATIONS = 1000;
    private static final int KEY_LENGTH = 256;

    public static String adios(String textToEncrypt) throws Exception {
        byte[] saltBytes = slt.getBytes(cdf);


        SecretKeyFactory factory = SecretKeyFactory.getInstance(sftr);
        KeySpec spec = new PBEKeySpec(goten.toCharArray(), saltBytes, ITERATIONS, KEY_LENGTH);
        SecretKey tmp = factory.generateSecret(spec);
        SecretKey secret = new SecretKeySpec(tmp.getEncoded(), ses);

        SecureRandom random = new SecureRandom();
        byte[] ivBytes = new byte[16];
        random.nextBytes(ivBytes);
        IvParameterSpec iv = new IvParameterSpec(ivBytes);


        Cipher cipher = Cipher.getInstance(algr);
        cipher.init(Cipher.ENCRYPT_MODE, secret, iv);
        byte[] encryptedTextBytes = cipher.doFinal(textToEncrypt.getBytes(cdf));


        byte[] combinedBytes = new byte[ivBytes.length + encryptedTextBytes.length];
        System.arraycopy(ivBytes, 0, combinedBytes, 0, ivBytes.length);
        System.arraycopy(encryptedTextBytes, 0, combinedBytes, ivBytes.length, encryptedTextBytes.length);


        return android.util.Base64.encodeToString(combinedBytes, android.util.Base64.DEFAULT);
    }

   /** public static String hola(String textToDecrypt) throws Exception {
        byte[] combinedBytes = android.util.Base64.decode(textToDecrypt, android.util.Base64.DEFAULT);

        byte[] ivBytes = new byte[16];
        System.arraycopy(combinedBytes, 0, ivBytes, 0, ivBytes.length);
        byte[] encryptedTextBytes = new byte[combinedBytes.length - ivBytes.length];
        System.arraycopy(combinedBytes, ivBytes.length, encryptedTextBytes, 0, encryptedTextBytes.length);


        byte[] saltBytes = slt.getBytes("UTF-8");
        SecretKeyFactory factory = SecretKeyFactory.getInstance(sftr);
        KeySpec spec = new PBEKeySpec(goten.toCharArray(), saltBytes, ITERATIONS, KEY_LENGTH);
        SecretKey tmp = factory.generateSecret(spec);
        SecretKey secret = new SecretKeySpec(tmp.getEncoded(), ses);

        Cipher cipher = Cipher.getInstance(algr);
        IvParameterSpec iv = new IvParameterSpec(ivBytes);
        cipher.init(Cipher.DECRYPT_MODE, secret, iv);
        byte[] decryptedTextBytes = cipher.doFinal(encryptedTextBytes);

        return new String(decryptedTextBytes, "UTF-8");
    }**/
}

package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
class z {
    private static z b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f90804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f90807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SecretKey f90808f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f90806c = "AES/GCM/NoPadding";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f f90805a = new f();

    private z(String str, Context context) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        f90804d = str;
        this.f90807e = context;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.f90808f = (SecretKey) keyStore.getKey(str + CLConstants.SHARED_PREFERENCE_VAULT_KEY_ALIAS, null);
            Cipher.getInstance(this.f90806c).init(1, this.f90808f);
        } catch (InvalidKeyException unused) {
            a();
        }
    }

    public synchronized void a(String str, String str2) {
        String str3;
        JSONObject jSONObject;
        try {
            SharedPreferences sharedPreferences = this.f90807e.getSharedPreferences(CLConstants.SHARED_PREFERENCE_VAULT, 0);
            String string = sharedPreferences.getString(f90804d, null);
            String string2 = sharedPreferences.getString(f90804d + CLConstants.INITIALIZATION_VECTOR_VAULT_SUFFIX, null);
            if (string != null) {
                byte[] bArrDecode = Base64.decode(string, 2);
                byte[] bArrDecode2 = Base64.decode(string2, 2);
                Cipher cipher = Cipher.getInstance(this.f90806c);
                cipher.init(2, this.f90808f, new GCMParameterSpec(128, bArrDecode2));
                str3 = new String(cipher.doFinal(bArrDecode), "UTF-8");
            } else {
                str3 = "{}";
            }
            try {
                jSONObject = new JSONObject(str3);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(str2, str);
            byte[] bytes = JSONObjectInstrumentation.toString(jSONObject).getBytes("UTF-8");
            Cipher cipher2 = Cipher.getInstance(this.f90806c);
            cipher2.init(1, this.f90808f);
            byte[] iv = cipher2.getIV();
            sharedPreferences.edit().putString(f90804d, Base64.encodeToString(cipher2.doFinal(bytes), 2)).apply();
            sharedPreferences.edit().putString(f90804d + CLConstants.INITIALIZATION_VECTOR_VAULT_SUFFIX, Base64.encodeToString(iv, 2)).apply();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static z a(String str, Context context) {
        if ((b == null) | (true ^ str.equals(f90804d))) {
            b = new z(str, context);
        }
        return b;
    }

    public void a() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        this.f90808f = this.f90805a.b(f90804d + CLConstants.SHARED_PREFERENCE_VAULT_KEY_ALIAS);
        Cipher cipher = Cipher.getInstance(this.f90806c);
        cipher.init(1, this.f90808f);
        byte[] iv = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal("{}".getBytes("UTF-8"));
        SharedPreferences sharedPreferences = this.f90807e.getSharedPreferences(CLConstants.SHARED_PREFERENCE_VAULT, 0);
        sharedPreferences.edit().putString(f90804d, Base64.encodeToString(bArrDoFinal, 2)).apply();
        sharedPreferences.edit().putString(androidx.camera.camera2.internal.l.v(new StringBuilder(), f90804d, CLConstants.INITIALIZATION_VECTOR_VAULT_SUFFIX), Base64.encodeToString(iv, 2)).apply();
    }

    public String a(String str) {
        try {
            SharedPreferences sharedPreferences = this.f90807e.getSharedPreferences(CLConstants.SHARED_PREFERENCE_VAULT, 0);
            String string = sharedPreferences.getString(f90804d, null);
            String string2 = sharedPreferences.getString(f90804d + CLConstants.INITIALIZATION_VECTOR_VAULT_SUFFIX, null);
            if (string != null) {
                byte[] bArrDecode = Base64.decode(string, 2);
                byte[] bArrDecode2 = Base64.decode(string2, 2);
                Cipher cipher = Cipher.getInstance(this.f90806c);
                cipher.init(2, this.f90808f, new GCMParameterSpec(128, bArrDecode2));
                return new JSONObject(new String(cipher.doFinal(bArrDecode), "UTF-8")).optString(str, "");
            }
        } catch (Exception e2) {
            q.a("Vault getFromVault", e2);
        }
        return "";
    }
}

package com.amazon.identity.auth.device.appid;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.utils.JWTDecoder;
import in.swiggy.android.notificationkit.utils.j;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class AppIdentifier {
    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    public static AppInfo a(Context context, String str) {
        JSONObject jSONObject;
        if (str == null) {
            return null;
        }
        j jVar = new j(context, str);
        String string = (String) jVar.f60456d;
        if (string == null) {
            if (context != null) {
                try {
                    Bundle bundle = context.getPackageManager().getApplicationInfo(str, 128).metaData;
                    if (bundle != null) {
                        string = bundle.getString("APIKey");
                    } else {
                        string = null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    e2.getMessage();
                }
            } else {
                string = null;
            }
            if (string == null) {
                Context context2 = (Context) jVar.f60455c;
                if (context2 != null) {
                    try {
                        Bundle bundle2 = context2.getPackageManager().getApplicationInfo((String) jVar.b, 128).metaData;
                        if (bundle2 != null) {
                            string = bundle2.getString("AmazonAPIKey");
                        } else {
                            string = null;
                        }
                    } catch (PackageManager.NameNotFoundException e3) {
                        e3.getMessage();
                    }
                } else {
                    string = null;
                }
            }
        }
        new JWTDecoder();
        if (string == null) {
            jSONObject = null;
        } else {
            try {
                String[] strArrC = JWTDecoder.c(string.trim());
                JWTDecoder.b(strArrC);
                jSONObject = new JSONObject(JWTDecoder.a(strArrC[1]));
            } catch (UnsupportedEncodingException e4) {
                e4.getMessage();
                jSONObject = null;
            } catch (IOException e5) {
                e5.getMessage();
                jSONObject = null;
            } catch (IllegalArgumentException e6) {
                e6.getMessage();
                jSONObject = null;
            } catch (SecurityException e7) {
                e7.getMessage();
                jSONObject = null;
            } catch (InvalidKeyException e8) {
                e8.getMessage();
                jSONObject = null;
            } catch (NoSuchAlgorithmException e9) {
                e9.getMessage();
                jSONObject = null;
            } catch (NoSuchProviderException e10) {
                e10.getMessage();
                jSONObject = null;
            } catch (SignatureException e11) {
                e11.getMessage();
                jSONObject = null;
            } catch (CertificateException e12) {
                e12.getMessage();
                jSONObject = null;
            } catch (JSONException e13) {
                e13.getMessage();
                jSONObject = null;
            }
        }
        Objects.toString(jSONObject);
        if (jSONObject == null) {
            return null;
        }
        try {
            a.c(context, str, jSONObject);
            return a.a(jSONObject);
        } catch (PackageManager.NameNotFoundException e14) {
            e14.getMessage();
            return null;
        } catch (AuthError e15) {
            e15.getMessage();
            return null;
        } catch (IOException e16) {
            e16.getMessage();
            return null;
        } catch (SecurityException e17) {
            e17.getMessage();
            return null;
        } catch (NoSuchAlgorithmException e18) {
            e18.getMessage();
            return null;
        } catch (CertificateException e19) {
            e19.getMessage();
            return null;
        } catch (JSONException e20) {
            e20.getMessage();
            return null;
        }
    }
}

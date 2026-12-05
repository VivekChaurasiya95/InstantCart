package com.amazon.identity.auth.device.appid;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.utils.PackageSignatureUtil;
import defpackage.w;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    public static AppInfo a(JSONObject jSONObject) throws JSONException, AuthError {
        String string;
        String string2;
        JSONObject jSONObject2;
        String str;
        String str2;
        ArrayList arrayList;
        String string3;
        ArrayList arrayList2;
        String string4 = jSONObject.getString("ver");
        if (string4.equals("1")) {
            string = jSONObject.getString("appId");
            string2 = string;
        } else {
            string = jSONObject.getString("appFamilyId");
            string2 = jSONObject.getString("appVariantId");
        }
        if (string4.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
            try {
                jSONObject2 = jSONObject.getJSONObject("endpoints");
            } catch (JSONException unused) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                String string5 = jSONObject2.getString("authz");
                String string6 = jSONObject2.getString("tokenExchange");
                if (string5 != null && !string5.startsWith("https")) {
                    throw new AuthError("Authorization Host in APIKey is invalid", AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
                }
                if (string6 != null && !string6.startsWith("https")) {
                    throw new AuthError("Exchange Host in APIKey is invalid", AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
                }
                str = string6;
                str2 = string5;
            } else {
                str2 = null;
                str = null;
            }
        } else {
            str2 = null;
            str = null;
        }
        String string7 = jSONObject.getString("pkg");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scopes");
        if (jSONArrayOptJSONArray == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                try {
                    arrayList.add(jSONArrayOptJSONArray.getString(i2));
                } catch (JSONException unused2) {
                }
            }
        }
        String[] strArr = arrayList == null ? null : (String[]) arrayList.toArray(new String[arrayList.size()]);
        try {
            string3 = jSONObject.getString("clientId");
        } catch (JSONException unused3) {
            string3 = null;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("perm");
        if (jSONArrayOptJSONArray2 == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList(jSONArrayOptJSONArray2.length());
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                try {
                    arrayList2.add(jSONArrayOptJSONArray2.getString(i3));
                } catch (JSONException unused4) {
                }
            }
        }
        return new AppInfo(string, string2, string7, strArr, arrayList2 != null ? (String[]) arrayList2.toArray(new String[arrayList2.size()]) : null, string3, str2, str, jSONObject);
    }

    public static void b(int i2, Context context, String str, String str2) {
        PackageInfo packageInfo;
        if (str == null) {
            throw new SecurityException(w.k("Decoding failed: certificate fingerprint can't be verified! pkg=", str2));
        }
        String strReplace = str.replace(":", "");
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        Signature[] signatureArr = null;
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo(str2, 64);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo != null) {
                signatureArr = packageInfo.signatures;
            }
        }
        if (signatureArr != null) {
            for (Signature signature : signatureArr) {
                try {
                    arrayList.add(PackageSignatureUtil.a(signature, i2).toLowerCase(Locale.US));
                } catch (Exception unused2) {
                }
            }
        }
        arrayList.size();
        arrayList.toString();
        if (!arrayList.contains(strReplace.toLowerCase(Locale.US))) {
            throw new SecurityException(w.k("Decoding failed: certificate fingerprint can't be verified! pkg=", str2));
        }
    }

    public static void c(Context context, String str, JSONObject jSONObject) throws JSONException {
        if (!jSONObject.getString("iss").equals("Amazon")) {
            throw new SecurityException("Decoding fails: issuer (" + jSONObject.getString("iss") + ") is not = Amazon pkg=" + str);
        }
        if (str != null && !str.equals(jSONObject.getString("pkg"))) {
            StringBuilder sbV = w.v("Decoding fails: package names don't match! - ", str, " != ");
            sbV.append(jSONObject.getString("pkg"));
            throw new SecurityException(sbV.toString());
        }
        if (jSONObject.has("appsig")) {
            b(1, context, jSONObject.getString("appsig"), str);
        }
        if (jSONObject.has("appsigSha256")) {
            b(2, context, jSONObject.getString("appsigSha256"), str);
        }
    }
}

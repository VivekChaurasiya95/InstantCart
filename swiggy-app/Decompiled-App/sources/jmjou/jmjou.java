package jmjou;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hyper.constants.LogCategory;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.UUID;
import krrvc.gcmjh;
import krrvc.oohtx;
import krrvc.rcibs;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rmqfk.qdqbc;

/* JADX INFO: loaded from: classes8.dex */
public final class jmjou implements Parcelable {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public static Context f87239irjuc;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public static final String f87238cqqlq = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public static final cqqlq f87237chmha = new cqqlq();
    public static final Parcelable.Creator<jmjou> CREATOR = new irjuc();

    public static class chmha extends HashMap<String, Object> implements rmqfk {
        @Override // jmjou.rmqfk
        public final void init(jmjou jmjouVar, chmha chmhaVar) {
        }

        public final Object irjuc(String str, Serializable serializable) {
            return containsKey(str) ? get(str) : serializable;
        }

        @Override // jmjou.rmqfk
        public final boolean isCachingAllowed() {
            return false;
        }
    }

    public static class cqqlq {

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public final HashMap f87240irjuc = new HashMap();
    }

    public class irjuc implements Parcelable.Creator<jmjou> {
        @Override // android.os.Parcelable.Creator
        public final jmjou createFromParcel(Parcel parcel) {
            return new jmjou();
        }

        @Override // android.os.Parcelable.Creator
        public final jmjou[] newArray(int i2) {
            return new jmjou[i2];
        }
    }

    public jmjou(Context context) {
        rcibs.jmjou("ObjectFactory", "validating context provided to sdk ...");
        if (oohtx.irjuc(context, "ObjectFactory", LogCategory.CONTEXT) || oohtx.irjuc(context.getApplicationContext(), "ObjectFactory", "appContext")) {
            c.t("Application context is required for initialization.");
            throw null;
        }
        rcibs.chmha("ObjectFactory", "context provided is valid");
        f87239irjuc = context.getApplicationContext();
    }

    public static JSONObject chmha(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e2) {
            rcibs.irjuc("ObjectFactory", l.q("JSONException with msg = {", e2.getMessage(), "} for the key {", str, "}"), e2);
            return null;
        }
    }

    public static JSONArray cqqlq(String str) {
        try {
            return new JSONArray(str);
        } catch (JSONException e2) {
            rcibs.irjuc("ObjectFactory", l.q("JSONException with msg = {", e2.getMessage(), "} for the key {", str, "}"), e2);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final <T extends rmqfk> T irjuc(Class<T> cls) {
        cqqlq cqqlqVar = f87237chmha;
        cqqlqVar.getClass();
        boolean zContainsKey = false;
        if (oohtx.irjuc(cls, "ObjectFactory", "tClass") ? false : cqqlqVar.f87240irjuc.containsKey(cls.getCanonicalName())) {
            return (T) cqqlqVar.f87240irjuc.get(cls.getCanonicalName());
        }
        T t = (T) irjuc(cls, (chmha) null);
        if (t == null || !t.isCachingAllowed()) {
            return t;
        }
        if (!(oohtx.irjuc(cls, "ObjectFactory", "tClass") ? false : cqqlqVar.f87240irjuc.containsKey(cls.getCanonicalName()))) {
            synchronized (cqqlq.class) {
                try {
                    if (!oohtx.irjuc(cls, "ObjectFactory", "tClass")) {
                        zContainsKey = cqqlqVar.f87240irjuc.containsKey(cls.getCanonicalName());
                    }
                    if (!zContainsKey) {
                        cqqlqVar.f87240irjuc.put(cls.getCanonicalName(), t);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (T) cqqlqVar.f87240irjuc.get(cls.getCanonicalName());
    }

    public final qdqbc jmjou(String str) {
        qdqbc qdqbcVar = (qdqbc) irjuc(qdqbc.class);
        str.getClass();
        switch (str) {
            case "SUCCESS":
                qdqbcVar.put("statusCode", "SUCCESS");
                break;
            case "NETWORK_ERROR":
                qdqbcVar.put("statusCode", "NETWORK_ERROR");
                break;
            case "EXPIRED":
                qdqbcVar.put("statusCode", "EXPIRED");
                break;
            case "USER_CANCEL":
                qdqbcVar.put("statusCode", "USER_CANCEL");
                break;
            case "TRX_FAILED_REPORTED_BY_UPI_APP":
                qdqbcVar.put("statusCode", "TRX_FAILED_REPORTED_BY_UPI_APP");
                break;
            case "RETRY_LIMIT_EXCEEDED":
                qdqbcVar.put("statusCode", "RETRY_LIMIT_EXCEEDED");
                break;
            case "FAILED":
                qdqbcVar.put("statusCode", "FAILED");
                break;
        }
        return qdqbcVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
    }

    public jmjou() {
    }

    public final gcmjh cqqlq() {
        return (gcmjh) irjuc(gcmjh.class);
    }

    public static void irjuc(String str, Object obj) {
        if (oohtx.irjuc(obj, "ObjectFactory", str)) {
            return;
        }
        f87237chmha.f87240irjuc.put(str, obj);
    }

    public static Object irjuc(String str) {
        cqqlq cqqlqVar = f87237chmha;
        cqqlqVar.getClass();
        if (oohtx.irjuc(str, "ObjectFactory", PayU3DS2Constants.KEY) ? false : cqqlqVar.f87240irjuc.containsKey(str)) {
            return cqqlqVar.f87240irjuc.get(str);
        }
        return null;
    }

    public final <T extends rmqfk> T irjuc(Class<T> cls, chmha chmhaVar) {
        String name;
        String message;
        String str;
        String str2;
        try {
            T tNewInstance = cls.newInstance();
            tNewInstance.init(this, chmhaVar);
            return tNewInstance;
        } catch (IllegalAccessException e2) {
            e = e2;
            name = cls.getName();
            message = e.getMessage();
            str = "IllegalAccessException for class = {";
            str2 = "}. Make sure class has public default constructor available.";
            rcibs.irjuc("ObjectFactory", l.q(str, name, "} caught,exception message = {", message, str2), e);
            cqqlq().irjuc("ObjectFactory", "This should not happen, there is something wrong with PhonePe SDK");
            return null;
        } catch (InstantiationException e3) {
            e = e3;
            name = cls.getName();
            message = e.getMessage();
            str = "InstantiationException for class = {";
            str2 = "}.";
            rcibs.irjuc("ObjectFactory", l.q(str, name, "} caught,exception message = {", message, str2), e);
            cqqlq().irjuc("ObjectFactory", "This should not happen, there is something wrong with PhonePe SDK");
            return null;
        }
    }

    public static String irjuc() {
        try {
            cqqlq cqqlqVar = f87237chmha;
            cqqlqVar.getClass();
            if (oohtx.irjuc("signature_digest", "ObjectFactory", PayU3DS2Constants.KEY) ? false : cqqlqVar.f87240irjuc.containsKey("signature_digest")) {
                return (String) cqqlqVar.f87240irjuc.get("signature_digest");
            }
            byte[] byteArray = f87239irjuc.getPackageManager().getPackageInfo(f87239irjuc.getPackageName(), 64).signatures[0].toByteArray();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(byteArray);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 2);
            cqqlqVar.f87240irjuc.put("signature_digest", strEncodeToString);
            return strEncodeToString;
        } catch (Exception unused) {
            return "";
        }
    }
}

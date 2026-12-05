package krrvc;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.http.HttpResponseCache;
import android.os.Build;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.newrelic.agent.android.util.Streams;
import com.phonepe.intent.sdk.api.PhonePe;
import com.phonepe.intent.sdk.api.PhonePeInitException;
import defpackage.w;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class oohtx {
    public static boolean chmha(jmjou.jmjou jmjouVar) {
        String canonicalName = HttpResponseCache.class.getCanonicalName();
        jmjouVar.getClass();
        if (jmjou.jmjou.irjuc(canonicalName) != null) {
            rcibs.chmha("Utils", "http response cache is already installed, returning...");
            return true;
        }
        try {
            rcibs.irjuc("Utils", "trying to setup http cache ...");
            HttpResponseCache installed = HttpResponseCache.getInstalled();
            if (installed == null) {
                Context context = jmjou.jmjou.f87239irjuc;
                ((jmbjl) jmjouVar.irjuc(jmbjl.class)).getClass();
                File file = new File(context.getCacheDir(), "phonepesdkcache");
                ((jmbjl) jmjouVar.irjuc(jmbjl.class)).getClass();
                rcibs.irjuc("Utils", String.format("trying to setup http cache in dir = {%s}.", file));
                HttpResponseCache.install(file, FileUtils.ONE_MB);
            }
            rcibs.irjuc("Utils", "http response cache is installed");
            jmjou.jmjou.irjuc(HttpResponseCache.class.getCanonicalName(), installed);
            return true;
        } catch (Exception e2) {
            String strD = w.D("IOException caught , http response cache installation failed. exception message = {", e2.getMessage(), "}");
            rcibs.cqqlq cqqlqVar = rcibs.f88747irjuc;
            if (cqqlqVar == null) {
                return false;
            }
            cqqlqVar.rmqfk("Utils", strD);
            return false;
        }
    }

    public static String cqqlq(jmjou.jmjou jmjouVar) {
        jmjouVar.getClass();
        Context context = jmjou.jmjou.f87239irjuc;
        if (!irjuc((Boolean) jmjou.jmjou.irjuc("com.phonepe.android.sdk.isUAT"))) {
            ((jmbjl) jmjouVar.irjuc(jmbjl.class)).getClass();
            return "com.phonepe.app";
        }
        ((jmbjl) jmjouVar.irjuc(jmbjl.class)).getClass();
        if (irjuc(context, "com.phonepe.app.preprod.internal")) {
            return "com.phonepe.app.preprod.internal";
        }
        ((jmbjl) jmjouVar.irjuc(jmbjl.class)).getClass();
        return "com.phonepe.app.preprod";
    }

    public static String irjuc(jmjou.jmjou jmjouVar, String str) {
        try {
            rcibs.irjuc("Utils", "trying to get application name for the package = {" + str + "}");
            jmjouVar.getClass();
            PackageManager packageManager = jmjou.jmjou.f87239irjuc.getPackageManager();
            String string = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 128)).toString();
            rcibs.irjuc("Utils", "application name for package name = {" + str + "} is {" + string + "}");
            return string;
        } catch (Exception e2) {
            rcibs.cqqlq("Utils", "Exception app name not found, exception message = {" + e2.getMessage() + "}");
            ((jmbjl) jmjouVar.irjuc(jmbjl.class)).getClass();
            return "application";
        }
    }

    public static String jmjou(String str) throws NoSuchAlgorithmException {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static void cqqlq(String str) {
        try {
            jmjou.jmjou objectFactory = PhonePe.getObjectFactory();
            Object obj = new JSONObject(new String(Base64.decode(str, 0))).get("transactionId");
            objectFactory.getClass();
            jmjou.jmjou.irjuc("transactionId", obj);
        } catch (PhonePeInitException | JSONException unused) {
            rcibs.cqqlq("Utils", "Error getting txnId from data");
        }
    }

    public static int cqqlq(@NonNull jmjou.jmjou jmjouVar, @NonNull String str) {
        jmjouVar.getClass();
        try {
            return jmjou.jmjou.f87239irjuc.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (Exception e2) {
            rcibs.cqqlq("Utils", "Exception app name not found, exception message = {" + e2.getMessage() + "}");
            return -1;
        }
    }

    public static void irjuc(String str) {
        try {
            jmjou.jmjou objectFactory = PhonePe.getObjectFactory();
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(str, 0)));
            Object obj = jSONObject.get("merchantTransactionId");
            objectFactory.getClass();
            jmjou.jmjou.irjuc("transactionId", obj);
            jmjou.jmjou.irjuc("merchantUserId", jSONObject.get("merchantUserId"));
        } catch (PhonePeInitException | JSONException unused) {
            rcibs.cqqlq("Utils", "Error getting merchant txnId from data");
        }
    }

    public static void irjuc(@NonNull jmjou.jmjou jmjouVar) {
        String canonicalName = HttpResponseCache.class.getCanonicalName();
        jmjouVar.getClass();
        HttpResponseCache httpResponseCache = (HttpResponseCache) jmjou.jmjou.irjuc(canonicalName);
        if (httpResponseCache == null) {
            rcibs.cqqlq("Utils", "http response cache is not installed, can not flush");
        } else {
            httpResponseCache.flush();
            rcibs.jmjou("Utils", "http response cache is flushed");
        }
    }

    public static boolean irjuc() {
        return Build.VERSION.SDK_INT <= 25;
    }

    public static boolean irjuc(Context context, String str) {
        PackageManager packageManager;
        Intent launchIntentForPackage;
        if (context == null || (launchIntentForPackage = (packageManager = context.getPackageManager()).getLaunchIntentForPackage(str)) == null) {
            return false;
        }
        return !packageManager.queryIntentActivities(launchIntentForPackage, Streams.DEFAULT_BUFFER_SIZE).isEmpty();
    }

    public static boolean irjuc(Boolean bool) {
        return bool != null && bool.booleanValue();
    }

    public static boolean irjuc(Object obj, String str, String str2) {
        if (obj != null) {
            return false;
        }
        rcibs.irjuc(str, "{" + str2 + "} is null or empty");
        return true;
    }

    public static String irjuc(jmjou.jmjou jmjouVar, String str, String str2) {
        StringBuilder sb;
        try {
            jmjouVar.getClass();
            String strIrjuc = jmjou.jmjou.irjuc();
            if (str2 != null) {
                sb = new StringBuilder();
                sb.append(str2);
            } else {
                sb = new StringBuilder();
            }
            sb.append(str);
            sb.append(strIrjuc);
            byte[] bArrIrjuc = wlgrx.irjuc(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            for (byte b : bArrIrjuc) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (Exception e2) {
            rcibs.irjuc("Utils", e2.getMessage(), e2);
            return null;
        }
    }

    public static List<ResolveInfo> irjuc(jmjou.jmjou jmjouVar, Intent intent) {
        try {
            if (irjuc(intent, "Utils", "implicitIntent")) {
                jmjouVar.cqqlq().irjuc("Utils", "implicitIntent is null");
                return new ArrayList();
            }
            jmjouVar.getClass();
            return jmjou.jmjou.f87239irjuc.getPackageManager().queryIntentActivities(intent, Streams.DEFAULT_BUFFER_SIZE);
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public static boolean chmha(String str) {
        return str == null || str.trim().isEmpty();
    }
}

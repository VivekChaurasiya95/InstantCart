package androidx.core.os;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final JSONArray a(JSONArray jSONArray) throws JSONException {
        jSONArray.getClass();
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!jSONArray.isNull(i2)) {
                Object obj = jSONArray.get(i2);
                if (obj instanceof JSONArray) {
                    Object obj2 = jSONArray.get(i2);
                    obj2.getClass();
                    JSONArray jSONArrayA = a((JSONArray) obj2);
                    if (jSONArrayA.length() > 0) {
                        jSONArray2.put(jSONArrayA);
                    }
                } else if (obj instanceof JSONObject) {
                    Object obj3 = jSONArray.get(i2);
                    obj3.getClass();
                    JSONObject jSONObjectB = b((JSONObject) obj3);
                    if (jSONObjectB.length() > 0) {
                        jSONArray2.put(jSONObjectB);
                    }
                } else {
                    jSONArray2.put(jSONArray.get(i2));
                }
            }
        }
        return jSONArray2;
    }

    public static final JSONObject b(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null && !objOpt.equals(JSONObject.NULL)) {
                if (objOpt instanceof JSONObject) {
                    JSONObject jSONObjectB = b((JSONObject) objOpt);
                    if (jSONObjectB != null && jSONObjectB.length() != 0) {
                        jSONObject2.put(next, jSONObjectB);
                    }
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArrayA = a((JSONArray) objOpt);
                    if (jSONArrayA.length() > 0) {
                        jSONObject2.put(next, jSONArrayA);
                    }
                } else {
                    jSONObject2.put(next, objOpt);
                }
            }
        }
        return jSONObject2;
    }

    public static final PackageInfo c(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        packageManager.getClass();
        str.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(1L));
            packageInfo.getClass();
            return packageInfo;
        }
        PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 1);
        packageInfo2.getClass();
        return packageInfo2;
    }

    public static Object d(Bundle bundle, String str, Class cls) {
        return bundle.getParcelable(str, cls);
    }

    public static Object[] e(Bundle bundle, String str, Class cls) {
        return bundle.getParcelableArray(str, cls);
    }

    public static ArrayList f(Bundle bundle, String str, Class cls) {
        return bundle.getParcelableArrayList(str, cls);
    }

    public static Serializable g(Bundle bundle, String str, Class cls) {
        return bundle.getSerializable(str, cls);
    }

    public static SparseArray h(Bundle bundle, String str, Class cls) {
        return bundle.getSparseParcelableArray(str, cls);
    }
}

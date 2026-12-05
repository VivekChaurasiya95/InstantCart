package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.lazy.layout.v0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import f.c;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class AppInfo extends AbstractDataObject {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f14794k = {"rowid", "AppFamilyId", "PackageName", "AllowedScopes", "GrantedPermissions", "ClientId", "AppVariantId", "AuthzHost", "ExchangeHost", "Payload"};
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f14798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f14800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String[] f14801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public JSONObject f14802j;

    public AppInfo(String str, String str2, String str3, String[] strArr, String[] strArr2, String str4, String str5, String str6, JSONObject jSONObject) {
        this.b = str;
        this.f14795c = str2;
        this.f14796d = str3;
        this.f14800h = strArr;
        this.f14801i = strArr2;
        this.f14797e = str4;
        this.f14802j = jSONObject;
        this.f14798f = str5;
        this.f14799g = str6;
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final v0 c(Context context) {
        return c.J(context);
    }

    public final Object clone() {
        long j2 = this.f14793a;
        AppInfo appInfo = new AppInfo(this.b, this.f14795c, this.f14796d, this.f14800h, this.f14801i, this.f14797e, this.f14798f, this.f14799g, this.f14802j);
        appInfo.f14793a = j2;
        return appInfo;
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final ContentValues e(Context context) {
        String string;
        String string2;
        ContentValues contentValues = new ContentValues();
        String[] strArr = f14794k;
        contentValues.put(strArr[1], this.b);
        contentValues.put(strArr[2], this.f14796d);
        String str = strArr[3];
        String[] strArr2 = this.f14800h;
        int i2 = 0;
        if (strArr2 == null || strArr2.length <= 0) {
            string = null;
        } else {
            int i3 = 0;
            string = "";
            while (i3 < strArr2.length) {
                StringBuilder sbY = l.y(string);
                sbY.append(strArr2[i3].trim());
                sbY.append(i3 == strArr2.length - 1 ? "" : ",");
                string = sbY.toString();
                i3++;
            }
        }
        contentValues.put(str, string);
        String str2 = strArr[4];
        String[] strArr3 = this.f14801i;
        if (strArr3 == null || strArr3.length <= 0) {
            string2 = null;
        } else {
            string2 = "";
            while (i2 < strArr3.length) {
                StringBuilder sbY2 = l.y(string2);
                sbY2.append(strArr3[i2].trim());
                sbY2.append(i2 == strArr3.length - 1 ? "" : ",");
                string2 = sbY2.toString();
                i2++;
            }
        }
        contentValues.put(str2, string2);
        contentValues.put(strArr[5], this.f14797e);
        contentValues.put(strArr[6], this.f14795c);
        contentValues.put(strArr[7], this.f14798f);
        contentValues.put(strArr[8], this.f14799g);
        String str3 = strArr[9];
        JSONObject jSONObject = this.f14802j;
        contentValues.put(str3, jSONObject != null ? JSONObjectInstrumentation.toString(jSONObject) : null);
        return contentValues;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) obj;
            if (TextUtils.equals(this.b, appInfo.b) && TextUtils.equals(this.f14795c, appInfo.f14795c) && TextUtils.equals(this.f14796d, appInfo.f14796d) && Arrays.equals(this.f14800h, appInfo.f14800h) && Arrays.equals(this.f14801i, appInfo.f14801i) && TextUtils.equals(this.f14797e, appInfo.f14797e) && TextUtils.equals(this.f14798f, appInfo.f14798f) && TextUtils.equals(this.f14799g, appInfo.f14799g)) {
                JSONObject jSONObject = appInfo.f14802j;
                JSONObject jSONObject2 = this.f14802j;
                if (jSONObject2 == null) {
                    if (jSONObject == null) {
                        return true;
                    }
                } else if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            if (!this.f14802j.getString(next).equals(jSONObject.getString(next))) {
                            }
                        } catch (ClassCastException | JSONException unused) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final String toString() {
        try {
            JSONObject jSONObject = this.f14802j;
            return jSONObject == null ? jSONObject.toString(4) : JSONObjectInstrumentation.toString(jSONObject, 4);
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder("{ rowid=");
            sb.append(this.f14793a);
            sb.append(", appFamilyId=");
            sb.append(this.b);
            sb.append(", appVariantId=");
            sb.append(this.f14795c);
            sb.append(", packageName=");
            sb.append(this.f14796d);
            sb.append(", allowedScopes=");
            sb.append(Arrays.toString(this.f14800h));
            sb.append(", grantedPermissions=");
            sb.append(Arrays.toString(this.f14801i));
            sb.append(", clientId=");
            sb.append(this.f14797e);
            sb.append(", AuthzHost=");
            sb.append(this.f14798f);
            sb.append(", ExchangeHost=");
            return l.v(sb, this.f14799g, " }");
        }
    }

    public AppInfo() {
    }
}

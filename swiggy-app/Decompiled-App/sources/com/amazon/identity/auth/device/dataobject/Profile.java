package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.foundation.lazy.layout.v0;
import com.amazon.identity.auth.device.AuthError;
import f.a;
import f.b;
import f.f;
import f.h;
import f.l;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Profile extends AbstractDataObject {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f14810e = {"Id", "ExpirationTime", "AppId", "Data"};
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Date f14812d;

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final v0 c(Context context) {
        return h.J(context);
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final ContentValues e(Context context) throws l {
        ContentValues contentValues = new ContentValues();
        String[] strArr = f14810e;
        contentValues.put(strArr[2], this.b);
        if (this.f14812d != null) {
            String str = strArr[1];
            int i2 = f.b;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss'Z'", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            contentValues.put(str, simpleDateFormat.format(this.f14812d));
        } else {
            contentValues.put(strArr[1], (String) null);
        }
        String str2 = strArr[3];
        String strQ = this.f14811c;
        int i3 = a.f27418d;
        if (context != null) {
            try {
                strQ = b.z(context).q(strQ);
            } catch (Exception e2) {
                throw new l(e2);
            }
        }
        contentValues.put(str2, strQ);
        return contentValues;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof Profile)) {
            try {
                Profile profile = (Profile) obj;
                if (TextUtils.equals(this.b, profile.b) && AbstractDataObject.b(this.f14812d, profile.f14812d) && h(profile)) {
                    return true;
                }
            } catch (NullPointerException e2) {
                e2.toString();
            }
        }
        return false;
    }

    public final Bundle g() throws AuthError {
        Bundle bundle = new Bundle();
        if (this.f14811c != null) {
            try {
                JSONObject jSONObject = new JSONObject(this.f14811c);
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        bundle.putString(next, jSONObject.getString(next));
                    }
                } catch (JSONException e2) {
                    e2.getMessage();
                    return bundle;
                }
            } catch (JSONException e3) {
                throw new AuthError("JSONException while parsing profile information in database", e3, AuthError.ERROR_TYPE.ERROR_JSON);
            }
        }
        return bundle;
    }

    public final boolean h(Profile profile) {
        try {
            JSONObject jSONObject = new JSONObject(this.f14811c);
            JSONObject jSONObject2 = new JSONObject(profile.f14811c);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.getString(next).equals(jSONObject2.getString(next))) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return TextUtils.equals(this.f14811c, profile.f14811c);
        }
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final String toString() {
        StringBuilder sb = new StringBuilder("{ rowid=");
        sb.append(this.f14793a);
        sb.append(", appId=");
        sb.append(this.b);
        sb.append(", expirationTime=");
        int i2 = f.b;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        sb.append(simpleDateFormat.format(this.f14812d));
        sb.append(", data=");
        return androidx.camera.camera2.internal.l.v(sb, this.f14811c, " }");
    }
}

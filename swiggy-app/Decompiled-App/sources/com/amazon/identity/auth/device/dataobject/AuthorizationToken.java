package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.lazy.layout.v0;
import f.a;
import f.b;
import f.d;
import f.f;
import f.l;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AuthorizationToken extends AbstractDataObject {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f14803i = {"Id", "AppId", "Token", "CreationTime", "ExpirationTime", "MiscData", "type", "directedId"};
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Date f14805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Date f14806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f14807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f14809h;

    public AuthorizationToken(String str, String str2, Date date, Date date2, int i2) {
        this.b = str;
        this.f14804c = str2;
        this.f14805d = f.d(date);
        this.f14806e = f.d(date2);
        this.f14807f = null;
        this.f14808g = i2;
        this.f14809h = null;
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final v0 c(Context context) {
        return d.J(context);
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final ContentValues e(Context context) throws l {
        ContentValues contentValues = new ContentValues();
        int i2 = f.b;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        String[] strArr = f14803i;
        contentValues.put(strArr[1], this.b);
        String str = strArr[2];
        String strQ = this.f14804c;
        int i3 = a.f27418d;
        if (context != null) {
            try {
                strQ = b.z(context).q(strQ);
            } catch (Exception e2) {
                throw new l(e2);
            }
        }
        contentValues.put(str, strQ);
        contentValues.put(strArr[3], simpleDateFormat.format(this.f14805d));
        contentValues.put(strArr[4], simpleDateFormat.format(this.f14806e));
        contentValues.put(strArr[5], this.f14807f);
        String str2 = strArr[6];
        int i4 = this.f14808g;
        if (i4 == 0) {
            throw null;
        }
        contentValues.put(str2, Integer.valueOf(i4 - 1));
        contentValues.put(strArr[7], this.f14809h);
        return contentValues;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof AuthorizationToken)) {
            try {
                AuthorizationToken authorizationToken = (AuthorizationToken) obj;
                if (TextUtils.equals(this.b, authorizationToken.b) && TextUtils.equals(this.f14804c, authorizationToken.f14804c) && AbstractDataObject.b(this.f14805d, authorizationToken.f14805d) && AbstractDataObject.b(this.f14806e, authorizationToken.f14806e) && TextUtils.equals(coil3.svg.internal.a.e(this.f14808g), coil3.svg.internal.a.e(authorizationToken.f14808g)) && TextUtils.equals(this.f14809h, authorizationToken.f14809h)) {
                    return true;
                }
            } catch (NullPointerException e2) {
                e2.toString();
            }
        }
        return false;
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final String toString() {
        return this.f14804c;
    }

    public AuthorizationToken() {
    }
}

package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.payu.threedsbase.constants.APIConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f19612a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f19614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f19615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f19617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19619i;

    static {
        com.google.android.exoplayer2.m0.a("goog.exo.datasource");
    }

    public m(Uri uri, long j2, int i2, byte[] bArr, Map map, long j3, long j4, String str, int i3) {
        com.google.android.exoplayer2.util.c.e(j2 + j3 >= 0);
        com.google.android.exoplayer2.util.c.e(j3 >= 0);
        com.google.android.exoplayer2.util.c.e(j4 > 0 || j4 == -1);
        this.f19612a = uri;
        this.b = j2;
        this.f19613c = i2;
        this.f19614d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f19615e = Collections.unmodifiableMap(new HashMap(map));
        this.f19616f = j3;
        this.f19617g = j4;
        this.f19618h = str;
        this.f19619i = i3;
    }

    public static String b(int i2) {
        if (i2 == 1) {
            return APIConstants.HTTP_REQUEST_TYPE_GET;
        }
        if (i2 == 2) {
            return APIConstants.HTTP_REQUEST_TYPE_POST;
        }
        if (i2 == 3) {
            return "HEAD";
        }
        kotlinx.io.a.z();
        return null;
    }

    public final l a() {
        l lVar = new l();
        lVar.f19597a = this.f19612a;
        lVar.b = this.b;
        lVar.f19598c = this.f19613c;
        lVar.f19599d = this.f19614d;
        lVar.f19600e = this.f19615e;
        lVar.f19601f = this.f19616f;
        lVar.f19602g = this.f19617g;
        lVar.f19603h = this.f19618h;
        lVar.f19604i = this.f19619i;
        return lVar;
    }

    public final m c(long j2) {
        long j3 = this.f19617g;
        return d(j2, j3 != -1 ? j3 - j2 : -1L);
    }

    public final m d(long j2, long j3) {
        if (j2 == 0 && this.f19617g == j3) {
            return this;
        }
        return new m(this.f19612a, this.b, this.f19613c, this.f19614d, this.f19615e, this.f19616f + j2, j3, this.f19618h, this.f19619i);
    }

    public final String toString() {
        String strB = b(this.f19613c);
        String strValueOf = String.valueOf(this.f19612a);
        int length = strValueOf.length() + strB.length() + 70;
        String str = this.f19618h;
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(length, str));
        sb.append("DataSpec[");
        sb.append(strB);
        sb.append(" ");
        sb.append(strValueOf);
        androidx.camera.camera2.internal.l.C(this.f19616f, ", ", ", ", sb);
        sb.append(this.f19617g);
        sb.append(", ");
        sb.append(str);
        sb.append(", ");
        sb.append(this.f19619i);
        sb.append("]");
        return sb.toString();
    }

    public m(Uri uri, long j2, long j3) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j2, j3, null, 0);
    }

    public m(Uri uri) {
        this(uri, 0L, -1L);
    }
}

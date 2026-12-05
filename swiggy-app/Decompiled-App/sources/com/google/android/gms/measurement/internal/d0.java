package com.google.android.gms.measurement.internal;

import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f21375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f21376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f21377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f21378j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f21379k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21380l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f21381m;
    public String n;
    public String o;
    public long p;
    public String q;

    @Override // com.google.android.gms.measurement.internal.y
    public final boolean B() {
        return true;
    }

    public final String C() {
        z();
        com.google.android.gms.common.internal.c0.i(this.f21372d);
        return this.f21372d;
    }

    public final String D() {
        v();
        z();
        com.google.android.gms.common.internal.c0.i(this.f21381m);
        return this.f21381m;
    }

    public final void E() {
        String str;
        v();
        if (t().G().i(zzjc$zza.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            u().K0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            zzj().n.b("Analytics Storage consent is not granted");
            str = null;
        }
        zzj().n.b("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.o = str;
        ((f1) this.b).n.getClass();
        this.p = System.currentTimeMillis();
    }
}

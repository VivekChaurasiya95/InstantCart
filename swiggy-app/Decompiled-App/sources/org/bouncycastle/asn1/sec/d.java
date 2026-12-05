package org.bouncycastle.asn1.sec;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.x9.l;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public interface d {
    public static final k A;
    public static final k B;
    public static final k C;
    public static final k D;
    public static final k E;
    public static final k F;
    public static final k G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f89399a;
    public static final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f89400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f89401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f89402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f89403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f89404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f89405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f89406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f89407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f89408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f89409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f89410m;
    public static final k n;
    public static final k o;
    public static final k p;
    public static final k q;
    public static final k r;
    public static final k s;
    public static final k t;
    public static final k u;
    public static final k v;
    public static final k w;
    public static final k x;
    public static final k y;
    public static final k z;

    static {
        k kVar = new k("1.3.132.0");
        f89399a = new k("1", kVar);
        b = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar);
        f89400c = new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar);
        f89401d = new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar);
        f89402e = new k("5", kVar);
        f89403f = new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar);
        f89404g = new k("7", kVar);
        f89405h = new k("8", kVar);
        f89406i = new k("9", kVar);
        f89407j = new k("10", kVar);
        f89408k = new k("15", kVar);
        f89409l = new k("16", kVar);
        f89410m = new k("17", kVar);
        n = new k("22", kVar);
        o = new k("23", kVar);
        p = new k("24", kVar);
        q = new k("25", kVar);
        r = new k("26", kVar);
        s = new k("27", kVar);
        t = new k("28", kVar);
        u = new k("29", kVar);
        v = new k("30", kVar);
        w = new k("31", kVar);
        x = new k("32", kVar);
        y = new k("33", kVar);
        z = new k("34", kVar);
        A = new k("35", kVar);
        B = new k("36", kVar);
        C = new k("37", kVar);
        D = new k("38", kVar);
        E = new k("39", kVar);
        F = l.K1;
        G = l.Q1;
        k kVar2 = new k("1.3.132.1");
        new k("11.0", kVar2);
        new k("11.1", kVar2);
        new k("11.2", kVar2);
        new k("11.3", kVar2);
        new k("14.0", kVar2);
        new k("14.1", kVar2);
        new k("14.2", kVar2);
        new k("14.3", kVar2);
        new k("15.0", kVar2);
        new k("15.1", kVar2);
        new k("15.2", kVar2);
        new k("15.3", kVar2);
        new k("16.0", kVar2);
        new k("16.1", kVar2);
        new k("16.2", kVar2);
        new k("16.3", kVar2);
    }
}

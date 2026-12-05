package org.bouncycastle.asn1.teletrust;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import org.bouncycastle.asn1.k;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f89418a;
    public static final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f89419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f89420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f89421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f89422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f89423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f89424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f89425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f89426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f89427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f89428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f89429m;
    public static final k n;
    public static final k o;
    public static final k p;
    public static final k q;

    static {
        k kVar = new k("1.3.36.3");
        f89418a = new k("2.1", kVar);
        b = new k("2.2", kVar);
        f89419c = new k("2.3", kVar);
        k kVar2 = new k("3.1", kVar);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar2);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar2);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar2);
        k kVar3 = new k("3.2", kVar);
        new k("1", kVar3);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar3);
        k kVar4 = new k("1", new k("1", new k("3.2.8", kVar)));
        f89420d = new k("1", kVar4);
        f89421e = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar4);
        f89422f = new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar4);
        f89423g = new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar4);
        f89424h = new k("5", kVar4);
        f89425i = new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar4);
        f89426j = new k("7", kVar4);
        f89427k = new k("8", kVar4);
        f89428l = new k("9", kVar4);
        f89429m = new k("10", kVar4);
        n = new k("11", kVar4);
        o = new k("12", kVar4);
        p = new k("13", kVar4);
        q = new k("14", kVar4);
    }
}

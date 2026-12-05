package org.bouncycastle.asn1.nist;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import org.bouncycastle.asn1.k;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f89331a;
    public static final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f89332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f89333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f89334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f89335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f89336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f89337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f89338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f89339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f89340k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f89341l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f89342m;
    public static final k n;
    public static final k o;
    public static final k p;
    public static final k q;
    public static final k r;
    public static final k s;
    public static final k t;
    public static final k u;
    public static final k v;

    static {
        k kVar = new k("2.16.840.1.101.3.4");
        k kVar2 = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar);
        f89331a = new k("1", kVar2);
        b = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar2);
        f89332c = new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar2);
        f89333d = new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar2);
        f89334e = new k("5", kVar2);
        f89335f = new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar2);
        f89336g = new k("7", kVar2);
        f89337h = new k("8", kVar2);
        f89338i = new k("9", kVar2);
        f89339j = new k("10", kVar2);
        f89340k = new k("11", kVar2);
        f89341l = new k("12", kVar2);
        f89342m = new k("13", kVar2);
        n = new k("14", kVar2);
        o = new k("15", kVar2);
        p = new k("16", kVar2);
        new k("17", kVar2);
        new k("18", kVar2);
        new k("19", kVar2);
        new k("20", kVar2);
        k kVar3 = new k("1", kVar);
        new k("1", kVar3);
        q = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar3);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar3);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar3);
        new k("5", kVar3);
        r = new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar3);
        new k("7", kVar3);
        new k("8", kVar3);
        new k("21", kVar3);
        s = new k("22", kVar3);
        new k("23", kVar3);
        new k("24", kVar3);
        new k("25", kVar3);
        t = new k("26", kVar3);
        new k("27", kVar3);
        new k("28", kVar3);
        new k("41", kVar3);
        u = new k("42", kVar3);
        new k("43", kVar3);
        new k("44", kVar3);
        new k("45", kVar3);
        v = new k("46", kVar3);
        new k("47", kVar3);
        new k("48", kVar3);
        k kVar4 = new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar);
        new k("1", kVar4);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar4);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar4);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar4);
        new k("5", kVar4);
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar4);
        new k("7", kVar4);
        new k("8", kVar4);
        new k("9", kVar4);
        new k("10", kVar4);
        new k("11", kVar4);
        new k("12", kVar4);
        new k("13", kVar4);
        new k("14", kVar4);
        new k("15", kVar4);
        new k("16", kVar4);
    }
}

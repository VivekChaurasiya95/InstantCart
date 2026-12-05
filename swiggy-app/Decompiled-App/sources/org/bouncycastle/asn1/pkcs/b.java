package org.bouncycastle.asn1.pkcs;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import org.bouncycastle.asn1.k;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f89355a;
    public static final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f89356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f89357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f89358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f89359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f89360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f89361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f89362i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f89363j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f89364k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f89365l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f89366m;
    public static final k n;
    public static final k o;
    public static final k p;

    static {
        k kVar = new k("1.2.840.113549.1.1");
        f89355a = new k("1", kVar);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar);
        new k("5", kVar);
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar);
        new k("7", kVar);
        new k("8", kVar);
        new k("9", kVar);
        b = new k("10", kVar);
        new k("11", kVar);
        new k("12", kVar);
        new k("13", kVar);
        new k("14", kVar);
        new k("15", kVar);
        new k("16", kVar);
        f89356c = new k("1", new k("1.2.840.113549.1.3"));
        k kVar2 = new k("1.2.840.113549.1.5");
        new k("1", kVar2);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar2);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar2);
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar2);
        new k("10", kVar2);
        new k("11", kVar2);
        new k("13", kVar2);
        f89357d = new k("12", kVar2);
        k kVar3 = new k("1.2.840.113549.3");
        f89358e = new k("7", kVar3);
        f89359f = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar3);
        f89360g = new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar3);
        k kVar4 = new k("1.2.840.113549.2");
        f89361h = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar4);
        f89362i = new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar4);
        f89363j = new k("5", kVar4);
        f89364k = new k("7", kVar4).s();
        f89365l = new k("8", kVar4).s();
        f89366m = new k("9", kVar4).s();
        n = new k("10", kVar4).s();
        o = new k("11", kVar4).s();
        new k("1.2.840.113549.1.7").s();
        new k("1.2.840.113549.1.7.1").s();
        new k("1.2.840.113549.1.7.2").s();
        new k("1.2.840.113549.1.7.3").s();
        new k("1.2.840.113549.1.7.4").s();
        new k("1.2.840.113549.1.7.5").s();
        new k("1.2.840.113549.1.7.6").s();
        k kVar5 = new k("1.2.840.113549.1.9");
        new k("1", kVar5).s();
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar5).s();
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar5).s();
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar5).s();
        new k("5", kVar5).s();
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar5).s();
        new k("7", kVar5).s();
        new k("8", kVar5).s();
        new k("9", kVar5).s();
        new k("13", kVar5).s();
        new k("14", kVar5).s();
        new k("15", kVar5).s();
        k kVarS = new k("16", kVar5).s();
        new k("20", kVar5).s();
        new k("21", kVar5).s();
        new k("22.1", kVar5);
        k kVar6 = new k("22", kVar5);
        new k("1", kVar6).s();
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar6).s();
        new k("1", new k("23", kVar5)).s();
        new k("52", kVar5).s();
        new k("15.1", kVar5);
        new k("15.2", kVar5);
        new k("15.3", kVar5);
        k kVar7 = new k("1.2.840.113549.1.9.16.1");
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar7);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar7);
        new k("9", kVar7);
        new k("23", kVar7);
        new k("31", kVar7);
        k kVar8 = new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVarS);
        new k("9", kVar8);
        new k("14", kVar8);
        p = new k("17", kVar8);
        new k("18", kVar8);
        new k("28", kVar8);
        new k("29", kVar8);
        new k("30", kVar8);
        k kVar9 = new k("1.2.840.113549.1.9.16.6");
        new k("1", kVar9);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar9);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar9);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar9);
        new k("5", kVar9);
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar9);
        k kVar10 = new k("1.2.840.113549.1.9.16.2");
        new k("1", kVar10);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar10);
        new k("5", kVar10);
        new k("10", kVar10);
        new k("11", kVar10);
        new k("12", kVar10);
        new k("47", kVar10);
        new k("7", kVar10);
        new k("14", kVar10);
        new k("15", kVar10);
        new k("16", kVar10);
        new k("17", kVar10);
        new k("18", kVar10);
        new k("19", kVar10);
        new k("20", kVar10);
        new k("21", kVar10);
        new k("22", kVar10);
        new k("23", kVar10);
        new k("24", kVar10);
        new k("25", kVar10);
        new k("26", kVar10);
        new k("27", kVar10);
        new k("37", kVar10);
        new k("38", kVar10);
        new k("54", kVar10);
        new k("43", kVar10);
        new k("40", kVar10);
        new k("1.2.840.113549.1.9.16.5.1");
        new k("1.2.840.113549.1.9.16.5.2");
        k kVar11 = new k("1.2.840.113549.1.12");
        k kVar12 = new k("10.1", kVar11);
        new k("1", kVar12);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar12);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar12);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar12);
        new k("5", kVar12);
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar12);
        k kVar13 = new k("1", kVar11);
        new k("1", kVar13);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar13);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar13);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar13);
        new k("5", kVar13);
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar13);
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar13);
        new k("1.2.840.113549.1.9.16.3.6");
        new k("1.2.840.113549.1.9.16.3.7");
        new k("1.2.840.113549.1.9.16.3.5");
        new k("1.2.840.113549.1.9.16.3.10");
    }
}

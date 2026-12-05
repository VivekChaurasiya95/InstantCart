package org.bouncycastle.asn1.bc;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import org.bouncycastle.asn1.k;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f89266a;
    public static final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f89267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f89268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f89269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f89270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f89271g;

    static {
        k kVar = new k("1.3.6.1.4.1.22554");
        k kVar2 = new k("1", kVar);
        k kVar3 = new k("1", kVar2);
        k kVar4 = new k("2.1", kVar2);
        new k("2.2", kVar2);
        new k("2.3", kVar2);
        new k("2.4", kVar2);
        new k("1", kVar3);
        k kVar5 = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar3);
        new k("1", kVar4);
        k kVar6 = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar4);
        new k("1.2", kVar5);
        new k("1.22", kVar5);
        new k("1.42", kVar5);
        new k("1.2", kVar6);
        new k("1.22", kVar6);
        new k("1.42", kVar6);
        k kVar7 = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar);
        k kVar8 = new k("1", kVar7);
        f89266a = kVar8;
        new k("1", kVar8);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar8);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar8);
        k kVar9 = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar7);
        b = kVar9;
        new k("1", kVar9);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar9);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar9);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar9);
        new k("5", kVar9);
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar9);
        new k("7", kVar9);
        new k("8", kVar9);
        k kVar10 = new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar7);
        f89267c = kVar10;
        new k("1", kVar10);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar10);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar10);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar10);
        new k("5", kVar10);
        new k(CLConstants.CREDTYPE_DEBIT_DLENGTH, kVar10);
        new k("7", kVar10);
        new k("8", kVar10);
        k kVar11 = new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar7);
        f89268d = kVar11;
        new k("1", kVar11);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar11);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar11);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar11);
        new k("5", kVar11);
        f89269e = new k("11", kVar11);
        f89270f = new k("12", kVar11);
        f89271g = new k("1", new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar));
        new k("1", new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar));
    }
}

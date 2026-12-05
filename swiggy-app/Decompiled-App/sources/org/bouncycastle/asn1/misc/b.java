package org.bouncycastle.asn1.misc;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import org.bouncycastle.asn1.k;

/* JADX INFO: loaded from: classes8.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f89328a;
    public static final k b;

    static {
        k kVar = new k("2.16.840.1.113730.1");
        new k("1", kVar);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar);
        new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar);
        new k(APIConstants.TXN_S2S_FLOW_VALUE, kVar);
        new k("7", kVar);
        new k("8", kVar);
        new k("12", kVar);
        new k("13", kVar);
        k kVar2 = new k("2.16.840.1.113733.1");
        new k("6.3", kVar2);
        new k("6.9", kVar2);
        new k("6.11", kVar2);
        new k("6.13", kVar2);
        new k("6.15", kVar2);
        new k("8.1", kVar2);
        new k("1.9.4.1", new k("2.16.840.1.113719"));
        k kVar3 = new k("1.2.840.113533.7");
        new k("65.0", kVar3);
        f89328a = new k("66.10", kVar3);
        new k("1.3.6.1.5.5.8.1.2");
        new k("1.3.6.1.4.1.188.7.1.1.2");
        k kVar4 = new k("1", new k("1.3.6.1.4.1.3029"));
        new k("1.1", kVar4);
        new k("1.2", kVar4);
        new k("1.3", kVar4);
        new k("1.4", kVar4);
        k kVar5 = new k("1.3.6.1.4.1.1722.12.2");
        new k("1.5", kVar5);
        new k("1.8", kVar5);
        new k("1.12", kVar5);
        new k("1.16", kVar5);
        new k("2.4", kVar5);
        new k("2.5", kVar5);
        new k("2.7", kVar5);
        new k("2.8", kVar5);
        b = new k("1.3.6.1.4.1.11591.4.11");
        new k("1.3.6.1.4.1.18227.2.1");
    }
}

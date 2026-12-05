package org.bouncycastle.asn1.rosstandart;

import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import org.bouncycastle.asn1.k;

/* JADX INFO: loaded from: classes8.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f89387a;
    public static final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f89388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f89389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f89390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f89391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f89392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f89393h;

    static {
        k kVar = new k("1", new k("1.2.643.7"));
        new k("1.2.2", kVar);
        new k("1.2.3", kVar);
        f89387a = new k("1.4.1", kVar);
        b = new k("1.4.2", kVar);
        f89388c = new k("1.1.1", kVar);
        f89389d = new k("1.1.2", kVar);
        new k("1.3.2", kVar);
        new k("1.3.3", kVar);
        k kVar2 = new k("1.6", kVar);
        new k("1", kVar2);
        new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar2);
        f89390e = new k("1", new k("2.1.1", kVar));
        k kVar3 = new k("2.1.2", kVar);
        f89391f = new k("1", kVar3);
        f89392g = new k(APIConstants.AUTH_OUTSIDE_PAYU, kVar3);
        f89393h = new k(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT, kVar3);
        new k("2.5.1.1", kVar);
    }
}

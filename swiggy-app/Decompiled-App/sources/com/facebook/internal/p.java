package com.facebook.internal;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16322a = 0;
    public final /* synthetic */ com.facebook.appevents.i b;

    public /* synthetic */ p(com.facebook.appevents.i iVar) {
        this.b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f16322a;
        com.facebook.appevents.i iVar = this.b;
        switch (i2) {
            case 0:
                iVar.getClass();
                break;
            default:
                iVar.getClass();
                l.a(new androidx.work.impl.model.p(19), FeatureManager$Feature.AAM);
                l.a(new com.facebook.appevents.h(2), FeatureManager$Feature.RestrictiveDataFiltering);
                l.a(new com.facebook.appevents.h(3), FeatureManager$Feature.PrivacyProtection);
                l.a(new com.facebook.appevents.h(4), FeatureManager$Feature.EventDeactivation);
                l.a(new androidx.work.impl.model.p(20), FeatureManager$Feature.BannedParamFiltering);
                l.a(new androidx.work.impl.model.p(21), FeatureManager$Feature.IapLogging);
                l.a(new androidx.work.impl.model.p(22), FeatureManager$Feature.StdParamEnforcement);
                l.a(new androidx.work.impl.model.p(23), FeatureManager$Feature.ProtectedMode);
                l.a(new androidx.work.impl.model.p(24), FeatureManager$Feature.MACARuleMatching);
                l.a(new androidx.work.impl.model.p(25), FeatureManager$Feature.BlocklistEvents);
                l.a(new androidx.work.impl.model.p(26), FeatureManager$Feature.FilterRedactedEvents);
                l.a(new androidx.work.impl.model.p(27), FeatureManager$Feature.FilterSensitiveParams);
                l.a(new androidx.work.impl.model.p(28), FeatureManager$Feature.CloudBridge);
                l.a(new androidx.work.impl.model.p(29), FeatureManager$Feature.GPSARATriggers);
                l.a(new com.facebook.appevents.h(0), FeatureManager$Feature.GPSPACAProcessing);
                l.a(new com.facebook.appevents.h(1), FeatureManager$Feature.GPSTopicsObservation);
                break;
        }
    }

    public /* synthetic */ p(com.facebook.appevents.i iVar, o oVar) {
        this.b = iVar;
    }
}

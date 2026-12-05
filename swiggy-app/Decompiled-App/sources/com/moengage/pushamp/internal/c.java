package com.moengage.pushamp.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24629a;
    public final /* synthetic */ androidx.work.impl.model.c b;

    public /* synthetic */ c(androidx.work.impl.model.c cVar, int i2) {
        this.f24629a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24629a;
        androidx.work.impl.model.c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.getClass();
                return "PushAmp_6.3.0_CampaignHandler fetchAndShowCampaignsIfRequired() ";
            case 1:
                cVar.getClass();
                return "PushAmp_6.3.0_CampaignHandler fetchAndShowMessages() : ";
            case 2:
                cVar.getClass();
                return "PushAmp_6.3.0_CampaignHandler fetchAndShowMessages() : cannot sync, minimum sync delay criteria not met.";
            case 3:
                cVar.getClass();
                return "PushAmp_6.3.0_CampaignHandler fetchAndShowCampaigns() : Account or SDK Disabled.";
            default:
                cVar.getClass();
                return "PushAmp_6.3.0_CampaignHandler fetchAndShowCampaigns() ";
        }
    }
}

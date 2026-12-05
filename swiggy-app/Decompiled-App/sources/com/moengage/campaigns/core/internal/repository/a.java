package com.moengage.campaigns.core.internal.repository;

import com.moengage.campaigns.core.internal.model.ulink.g;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23897a;
    public final /* synthetic */ g b;

    public /* synthetic */ a(Object obj, g gVar, int i2) {
        this.f23897a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23897a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                return "CAMPAIGNS_CORE_1.4.0_CampaignsCoreRepository addUniversalLinkClick(): " + gVar;
            case 1:
                return "CAMPAIGNS_CORE_1.4.0_CampaignsCoreRepository syncUniversalLinkClick(): " + gVar;
            case 2:
                return "CAMPAIGNS_CORE_1.4.0_CampaignsCoreRepository updateUniversalLinkClick(): " + gVar;
            default:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler onSyncFailure(): dropping " + gVar.b;
        }
    }
}

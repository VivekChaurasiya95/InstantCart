package com.moengage.core.internal.data.userattributes;

import java.util.Map;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24068a;
    public final /* synthetic */ Map b;

    public /* synthetic */ j(Object obj, Map map, int i2) {
        this.f24068a = i2;
        this.b = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24068a;
        Map map = this.b;
        switch (i2) {
            case 0:
                return "Core_UserIdentityHandler updateIdentifier() : stored identifiers:" + map;
            case 1:
                return "Core_UserIdentityHandler updateIdentifier() : incoming identifiers: " + map;
            case 2:
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                aVar.getClass();
                z1 z1Var = z1.f88597a;
                return z.c(new com.moengage.core.internal.model.logging.d("storedIdentifiers", aVar.d(com.facebook.appevents.j.x(new r0(z1Var, z1Var)), map)));
            case 3:
                return "PushAmp_6.3.0_CampaignHandler showCampaigns(): " + map;
            default:
                com.facebook.appevents.j.V(t.f87459a);
                z1 z1Var2 = z1.f88597a;
                return z.c(new com.moengage.core.internal.model.logging.d("PushPayload", com.moengage.core.internal.logger.e.b(com.facebook.appevents.j.d(z1Var2, z1Var2), map)));
        }
    }

    public /* synthetic */ j(Map map, int i2) {
        this.f24068a = i2;
        this.b = map;
    }
}

package com.moengage.core.internal.campaignscore;

import com.moengage.campaigns.core.internal.CampaignsCoreHandlerImpl;
import com.moengage.campaigns.core.internal.ulink.e;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.p;
import com.moengage.core.internal.storage.database.g;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f23999a = LazyKt.lazy(new e(29));

    public static void a(t tVar, g gVar, g gVar2) {
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new p(14), 7);
        CampaignsCoreHandlerImpl campaignsCoreHandlerImpl = (CampaignsCoreHandlerImpl) f23999a.getF87262a();
        if (campaignsCoreHandlerImpl != null) {
            campaignsCoreHandlerImpl.migrateDatabase(tVar, gVar, gVar2);
        }
    }
}

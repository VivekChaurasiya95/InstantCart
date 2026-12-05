package com.moengage.campaigns.core.internal;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import com.google.android.play.core.integrity.d;
import com.moengage.campaigns.core.internal.ulink.g;
import com.moengage.core.internal.executor.e;
import com.moengage.core.internal.model.j;
import com.moengage.core.internal.model.p;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.c;
import in.juspay.hyper.constants.LogCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/moengage/campaigns/core/internal/CampaignsCoreHandlerImpl;", "<init>", "()V", "", "Lcom/moengage/core/internal/model/p;", "getModuleInfo", "()Ljava/util/List;", "Lcom/moengage/core/internal/model/t;", "sdkInstance", "Lcom/moengage/core/internal/storage/database/g;", "previousDbAdapter", "currentDbAdapter", "", "migrateDatabase", "(Lcom/moengage/core/internal/model/t;Lcom/moengage/core/internal/storage/database/g;Lcom/moengage/core/internal/storage/database/g;)V", "Landroid/content/Context;", LogCategory.CONTEXT, "setup", "(Landroid/content/Context;Lcom/moengage/core/internal/model/t;)V", "Lcom/moengage/core/internal/model/meta/a;", "intentMetaData", "handleIntent", "(Landroid/content/Context;Lcom/moengage/core/internal/model/t;Lcom/moengage/core/internal/model/meta/a;)V", "", "tag", "Ljava/lang/String;", "campaigns-core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CampaignsCoreHandlerImpl implements com.moengage.core.internal.a {

    @NotNull
    private final String tag = "CAMPAIGNS_CORE_1.4.0_CampaignsCoreHandlerImpl";

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setup$lambda$0(CampaignsCoreHandlerImpl campaignsCoreHandlerImpl) {
        return l.v(new StringBuilder(), campaignsCoreHandlerImpl.tag, " setup(): ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setup$lambda$2(CampaignsCoreHandlerImpl campaignsCoreHandlerImpl) {
        return l.v(new StringBuilder(), campaignsCoreHandlerImpl.tag, " setup(): ");
    }

    @Override // com.moengage.core.internal.a
    @NotNull
    public List<p> getModuleInfo() {
        return z.c(new p("campaigns-core", "1.4.0", true));
    }

    public void handleIntent(@NotNull Context context, @NotNull t sdkInstance, @NotNull com.moengage.core.internal.model.meta.a intentMetaData) {
        context.getClass();
        sdkInstance.getClass();
        intentMetaData.getClass();
        d dVar = g.f23915c;
        g gVarY = com.moengage.pushbase.a.y(sdkInstance);
        t tVar = gVarY.f23916a;
        try {
            j jVar = tVar.f24462a;
            tVar.c().e(new e("TAG_CAMPAIGNS_CORE_CLICK_TRACK_PROCESS_JOB_ID", false, new androidx.work.impl.d(6, gVarY, context, intentMetaData)));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.analytics.internal.d(gVarY, 25), 4);
        }
    }

    public void migrateDatabase(@NotNull t sdkInstance, @NotNull com.moengage.core.internal.storage.database.g previousDbAdapter, @NotNull com.moengage.core.internal.storage.database.g currentDbAdapter) {
        sdkInstance.getClass();
        previousDbAdapter.getClass();
        currentDbAdapter.getClass();
        new org.jose4j.jwa.e(sdkInstance, previousDbAdapter, currentDbAdapter).A();
    }

    public void setup(@NotNull Context context, @NotNull t sdkInstance) {
        context.getClass();
        sdkInstance.getClass();
        try {
            final int i2 = 0;
            com.moengage.core.internal.logger.g.a(sdkInstance.a(), 0, null, null, new Function0(this) { // from class: com.moengage.campaigns.core.internal.a
                public final /* synthetic */ CampaignsCoreHandlerImpl b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    CampaignsCoreHandlerImpl campaignsCoreHandlerImpl = this.b;
                    switch (i3) {
                        case 0:
                            return CampaignsCoreHandlerImpl.setup$lambda$0(campaignsCoreHandlerImpl);
                        default:
                            return CampaignsCoreHandlerImpl.setup$lambda$2(campaignsCoreHandlerImpl);
                    }
                }
            }, 7);
            com.moengage.campaigns.core.internal.observers.j jVar = new com.moengage.campaigns.core.internal.observers.j(context, sdkInstance, 0);
            c.c(sdkInstance, jVar);
            c.a(sdkInstance, jVar);
            c.b(sdkInstance, jVar);
        } catch (Throwable th) {
            final int i3 = 1;
            com.moengage.core.internal.logger.g.a(sdkInstance.a(), 1, th, null, new Function0(this) { // from class: com.moengage.campaigns.core.internal.a
                public final /* synthetic */ CampaignsCoreHandlerImpl b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    CampaignsCoreHandlerImpl campaignsCoreHandlerImpl = this.b;
                    switch (i4) {
                        case 0:
                            return CampaignsCoreHandlerImpl.setup$lambda$0(campaignsCoreHandlerImpl);
                        default:
                            return CampaignsCoreHandlerImpl.setup$lambda$2(campaignsCoreHandlerImpl);
                    }
                }
            }, 4);
        }
    }
}

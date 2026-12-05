package com.moengage.core.internal;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24126a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24127c;

    public /* synthetic */ i(int i2, Object obj, String str, String str2) {
        this.f24126a = i2;
        this.b = str;
        this.f24127c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24126a;
        String str = this.b;
        String str2 = this.f24127c;
        switch (i2) {
            case 0:
                return w.n("Core_CoreInternalHelper initialiseSDKIfNotInitialised(): Workspace id mismatch, configured: ", str, ", provided: ", str2);
            case 1:
                return "Core_UserAttributeHandler processUserUniqueId(): Existing Id: " + str + ", New Id: " + str2 + SafeJsonPrimitive.NULL_CHAR;
            case 2:
                return w.n("PushBase_9.5.0_Utils getNotificationTagFromCampaignId() : Campaign Id: ", str, ", Notification Tag : ", str2);
            case 3:
                return w.n("RichPush_6.4.1_IntentActionHandler dismissNotification() : notificationTag: ", str, ", templateName: ", str2);
            case 4:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                ((in.swiggy.klytics.transformer.c) gVar.b).getClass();
                String strY = androidx.transition.h.y(p0.g(new Pair(EntityTileTextContainer.TITLE, str), new Pair("subtitle", str2)));
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar2 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar2 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar = (in.swiggy.klytics.transformer.c) gVar2.b;
                cVar.getClass();
                return cVar.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-dynamic-row-section", "-", 9999L, strY, new in.swiggy.klytics.model.input.e()));
            case 5:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar3 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar3 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar2 = (in.swiggy.klytics.transformer.c) gVar3.b;
                cVar2.getClass();
                String str3 = str2 == null ? "" : str2;
                String str4 = this.b;
                str4.getClass();
                return cVar2.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-reorder", str4, 9999L, str3, new in.swiggy.klytics.model.input.e()));
            case 6:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar4 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar4 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar3 = (in.swiggy.klytics.transformer.c) gVar4.b;
                cVar3.getClass();
                String str5 = str2 == null ? "" : str2;
                String str6 = this.b;
                str6.getClass();
                return cVar3.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-track", str6, 9999L, str5, new in.swiggy.klytics.model.input.e()));
            case 7:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar5 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar5 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar4 = (in.swiggy.klytics.transformer.c) gVar5.b;
                cVar4.getClass();
                if (str == null) {
                    str = "-";
                }
                return cVar4.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-rate-order", str, 9999L, this.f24127c, new in.swiggy.klytics.model.input.e()));
            default:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar6 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar6 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                ((in.swiggy.klytics.transformer.c) gVar6.b).getClass();
                String strY2 = androidx.transition.h.y(p0.g(new Pair(EntityTileTextContainer.TITLE, str), new Pair("subtitle", str2)));
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar7 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar7 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar5 = (in.swiggy.klytics.transformer.c) gVar7.b;
                cVar5.getClass();
                return cVar5.e(new in.swiggy.klytics.model.common.f("impression", CLConstants.LABEL_ACCOUNT, "impression-dynamic-row-section", "-", 9999L, strY2, new in.swiggy.klytics.model.input.e()));
        }
    }

    public /* synthetic */ i(String str, String str2, int i2) {
        this.f24126a = i2;
        this.b = str;
        this.f24127c = str2;
    }
}

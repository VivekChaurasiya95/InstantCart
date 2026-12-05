package com.moengage.richnotification.internal.builder;

import androidx.transition.o;
import defpackage.w;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24778a;
    public final /* synthetic */ String b;

    public /* synthetic */ a(String str, int i2) {
        this.f24778a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24778a;
        String str = this.b;
        switch (i2) {
            case 0:
                return w.k("RichPush_6.4.1_CarouselBuilder run() : Will try to download image: ", str);
            case 1:
                return w.k("RichPush_6.4.1_CarouselBuilder run() : Successfully downloaded image:", str);
            case 2:
                return "RichPush_6.4.1_TimerTemplateBuilder checkAndAddChronometer(): format: ".concat(str);
            case 3:
                return new LynxData(this.b, true, 1123, null, null, null, false, null, 248, null);
            case 4:
                return new LynxData(this.b, true, 9, null, null, null, false, null, 248, null);
            case 5:
                return new LynxData(this.b, false, 0, null, null, null, false, null, 254, null);
            case 6:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar = (in.swiggy.klytics.transformer.c) gVar.b;
                cVar.getClass();
                return cVar.e(new in.swiggy.klytics.model.common.f("impression", "impression-apply-third-party-coupon", str == null ? "" : str, null, new in.swiggy.klytics.model.input.e(), 32));
            case 7:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar2 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar2 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar2 = (in.swiggy.klytics.transformer.c) gVar2.b;
                cVar2.getClass();
                return cVar2.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-in-app-update-cta", this.b, 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case 8:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar3 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar3 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar3 = (in.swiggy.klytics.transformer.c) gVar3.b;
                cVar3.getClass();
                return cVar3.e(new in.swiggy.klytics.model.common.f("impression", CLConstants.LABEL_ACCOUNT, "impression-in-app-restart-app", this.b, 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case 9:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar4 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar4 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar4 = (in.swiggy.klytics.transformer.c) gVar4.b;
                cVar4.getClass();
                return cVar4.e(new in.swiggy.klytics.model.common.f("impression", CLConstants.LABEL_ACCOUNT, "impression-in-app-update-available", this.b, 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case 10:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar5 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar5 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar5 = (in.swiggy.klytics.transformer.c) gVar5.b;
                cVar5.getClass();
                return cVar5.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-in-app-update-restart-app", this.b, 9999L, "-", new in.swiggy.klytics.model.input.e()));
            case 11:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar6 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar6 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar6 = (in.swiggy.klytics.transformer.c) gVar6.b;
                cVar6.getClass();
                return cVar6.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-transaction-and-refund", "-", 9999L, this.b, new in.swiggy.klytics.model.input.e()));
            case 12:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar7 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar7 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar7 = (in.swiggy.klytics.transformer.c) gVar7.b;
                cVar7.getClass();
                if (str == null) {
                    str = "-";
                }
                return cVar7.e(new in.swiggy.klytics.model.common.f("click", "click-general-help", "-", o.A(str) ? "open-threads" : "-", new in.swiggy.klytics.model.input.e(), 16));
            default:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar8 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar8 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar8 = (in.swiggy.klytics.transformer.c) gVar8.b;
                cVar8.getClass();
                return cVar8.e(new in.swiggy.klytics.model.common.f("click", "click-apply-third-party-coupon", str == null ? "" : str, null, new in.swiggy.klytics.model.input.e(), 32));
        }
    }

    public /* synthetic */ a(String str, int i2, Object obj) {
        this.f24778a = i2;
        this.b = str;
    }
}

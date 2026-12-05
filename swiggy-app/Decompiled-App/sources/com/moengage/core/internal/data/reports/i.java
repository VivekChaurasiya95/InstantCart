package com.moengage.core.internal.data.reports;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24033a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24034c;

    public /* synthetic */ i(m mVar, String str, int i2) {
        this.f24033a = 0;
        this.f24034c = str;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24033a;
        String str = this.f24034c;
        int i3 = this.b;
        switch (i2) {
            case 0:
                return "Core_ReportsHandler addRetryReason() : existing retryReasons: " + str + ", responseCode: " + i3;
            case 1:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar = (in.swiggy.klytics.transformer.c) gVar.b;
                cVar.getClass();
                String strValueOf = String.valueOf(i3);
                strValueOf.getClass();
                return cVar.e(new in.swiggy.klytics.model.common.f("click", CLConstants.LABEL_ACCOUNT, "click-view-more-orders", strValueOf, ((long) i3) + 1, "Category= ".concat(str), new in.swiggy.klytics.model.input.e()));
            default:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar2 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar2 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar2 = (in.swiggy.klytics.transformer.c) gVar2.b;
                cVar2.getClass();
                return cVar2.e(new in.swiggy.klytics.model.common.f("impression", CLConstants.LABEL_ACCOUNT, "impression-view-more-orders", "-", ((long) i3) + 1, "Category= ".concat(str), new in.swiggy.klytics.model.input.e()));
        }
    }

    public /* synthetic */ i(int i2, String str, int i3) {
        this.f24033a = i3;
        this.b = i2;
        this.f24034c = str;
    }
}

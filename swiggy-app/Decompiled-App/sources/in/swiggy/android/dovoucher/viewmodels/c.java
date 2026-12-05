package in.swiggy.android.dovoucher.viewmodels;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47522a;
    public final /* synthetic */ f b;

    public /* synthetic */ c(f fVar, int i2) {
        this.f47522a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String type;
        String screenName;
        String clickObjectName;
        String value;
        Integer position;
        String link;
        int i2 = this.f47522a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                SkuData skuData = fVar.f47511a;
                CTA primaryCta = skuData.getPrimaryCta();
                String string = (primaryCta == null || (link = primaryCta.getLink()) == null) ? null : StringsKt.u0(link).toString();
                if (string == null) {
                    string = "";
                }
                if (string.equalsIgnoreCase("swiggydiners://login")) {
                    in.swiggy.android.listingkit.interfaces.k kVar = fVar.r;
                    if (kVar == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    in.swiggy.android.listingkit.interfaces.k.v(kVar, "login", null, null, 6);
                } else {
                    CTA primaryCta2 = skuData.getPrimaryCta();
                    if (primaryCta2 == null || (type = primaryCta2.getType()) == null) {
                        type = "deeplink";
                    }
                    in.swiggy.android.listingkit.interfaces.k kVar2 = fVar.r;
                    if (kVar2 == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    in.swiggy.android.listingkit.interfaces.k.v(kVar2, type, string, null, 4);
                    AnalyticsData analyticsData = skuData.getAnalyticsData();
                    if (analyticsData == null) {
                        CTA primaryCta3 = skuData.getPrimaryCta();
                        analyticsData = primaryCta3 != null ? primaryCta3.getAnalytics() : null;
                    }
                    in.swiggy.android.analytics.interfaces.a aVar = fVar.f47526m;
                    if (aVar == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                        screenName = fVar.b;
                    }
                    if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                        clickObjectName = "voucher_card_object";
                    }
                    if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                        value = "voucher_card_value";
                    }
                    in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, clickObjectName, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null);
                    in.swiggy.android.analytics.interfaces.a aVar2 = fVar.f47526m;
                    if (aVar2 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    aVar2.d(cVarS);
                    in.swiggy.android.analytics.impl.a aVar3 = fVar.n;
                    if (aVar3 == null) {
                        Intrinsics.l("swiggyEventLogger");
                        throw null;
                    }
                    SkuInfoData info = skuData.getInfo();
                    String voucherId = info != null ? info.getVoucherId() : null;
                    aVar3.g(voucherId != null ? voucherId : "");
                }
                return Unit.f87273a;
            case 1:
                fVar.F0();
                return Unit.f87273a;
            case 2:
                return Integer.valueOf(fVar.I0().n(in.swiggy.android.commonsui.ui.g.dimen_160dp));
            default:
                return Integer.valueOf(fVar.I0().n(in.swiggy.android.commonsui.ui.g.dimen_240dp));
        }
    }
}

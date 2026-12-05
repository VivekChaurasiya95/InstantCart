package in.swiggy.android.dodineoutwidgets.viewmodels.offers.details;

import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46837a;
    public final /* synthetic */ DineoutOfferDetailsBottomSheetFragment b;

    public /* synthetic */ a(DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment, int i2) {
        this.f46837a = i2;
        this.b = dineoutOfferDetailsBottomSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f46837a;
        DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commonapp.navigator.a aVar = DineoutOfferDetailsBottomSheetFragment.f2;
                if (((Boolean) obj).booleanValue()) {
                    dineoutOfferDetailsBottomSheetFragment.dismissAllowingStateLoss();
                }
                return Unit.f87273a;
            default:
                u4 u4Var = (u4) obj;
                in.swiggy.android.commonapp.navigator.a aVar2 = DineoutOfferDetailsBottomSheetFragment.f2;
                u4Var.getClass();
                if (u4Var instanceof r0) {
                    in.swiggy.android.repositories.interfaces.a aVar3 = dineoutOfferDetailsBottomSheetFragment.c2;
                    if (aVar3 == null) {
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    }
                    boolean zT = ((f) aVar3).T();
                    in.swiggy.android.discovery.services.a aVar4 = dineoutOfferDetailsBottomSheetFragment.b2;
                    if (zT) {
                        if (aVar4 == null) {
                            Intrinsics.l("clickNavigatorService");
                            throw null;
                        }
                        r0 r0Var = (r0) u4Var;
                        aVar4.c(r0Var.f57366a, r0Var.f57367c, r0Var.b);
                    } else {
                        if (aVar4 == null) {
                            Intrinsics.l("clickNavigatorService");
                            throw null;
                        }
                        aVar4.e("", false);
                    }
                    AnalyticsData analyticsData = dineoutOfferDetailsBottomSheetFragment.L1().f46836j;
                    if (analyticsData != null) {
                        in.swiggy.android.dodineoutwidgets.viewmodels.offers.a aVar5 = dineoutOfferDetailsBottomSheetFragment.d2;
                        if (aVar5 == null) {
                            Intrinsics.l("analyticsHandler");
                            throw null;
                        }
                        in.swiggy.android.analytics.gtm.c cVarA = aVar5.b.a(AnalyticsData.copy$default(analyticsData, null, null, null, null, "offer_halfcard", null, null, null, 239, null));
                        if (cVarA != null) {
                            aVar5.f46813a.d(cVarA);
                        }
                    }
                }
                return Unit.f87273a;
        }
    }
}

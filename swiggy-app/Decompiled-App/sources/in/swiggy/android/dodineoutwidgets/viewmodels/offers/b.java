package in.swiggy.android.dodineoutwidgets.viewmodels.offers;

import android.content.SharedPreferences;
import android.view.View;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OffersInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46814a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f46814a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0;
        OffersInfo addOnOffer;
        int i2 = this.f46814a;
        int i3 = 1;
        d dVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = dVar.B;
                if (eVar == null || (function0 = eVar.f82981j) == null) {
                    return null;
                }
                return (View) function0.invoke();
            case 1:
                in.swiggy.android.discovery.services.d dVar2 = dVar.f46822h;
                if (dVar2 != null) {
                    return Boolean.valueOf(dVar2.f42389c || dVar.z);
                }
                Intrinsics.l("dineoutRestaurantDetailNavigatorService");
                throw null;
            case 2:
                SharedPreferences sharedPreferences = dVar.f46824j;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                int i4 = sharedPreferences.getInt("offers_tooltip_frequency", 0) + 1;
                SharedPreferences sharedPreferences2 = dVar.f46824j;
                if (sharedPreferences2 != null) {
                    com.facebook.appevents.internal.e.P(sharedPreferences2, "offers_tooltip_frequency", Integer.valueOf(i4));
                    return Unit.f87273a;
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            case 3:
                return j.a(dVar.e(), BusinessLine.Dineout, null, null, false, false, 1022);
            case 4:
                BusinessLine businessLine = dVar.f46817c;
                BusinessLine businessLine2 = BusinessLine.Dineout;
                boolean z = businessLine == businessLine2 && dVar.i().i();
                return j.a(dVar.e(), businessLine2, null, null, z, z && dVar.i().h(), 254);
            case 5:
                BusinessLine businessLine3 = dVar.f46817c;
                BusinessLine businessLine4 = BusinessLine.Dineout;
                boolean z2 = businessLine3 == businessLine4 && dVar.i().i();
                return j.a(dVar.e(), businessLine4, null, null, z2, z2 && dVar.i().h(), 254);
            case 6:
                BusinessLine businessLine5 = dVar.f46817c;
                BusinessLine businessLine6 = BusinessLine.Dineout;
                boolean z3 = businessLine5 == businessLine6 && dVar.i().i();
                return j.a(dVar.e(), businessLine6, null, null, z3, z3 && dVar.i().h(), 254);
            case 7:
                i iVar = dVar.f46820f;
                if (iVar != null) {
                    return i.c(iVar, 0, false, null, false, 30);
                }
                Intrinsics.l("dlsImageLoader");
                throw null;
            default:
                List<DayWiseOfferInfo> dayWiseOfferInfo = dVar.f46816a.getData().getDayWiseOfferInfo();
                DayWiseOfferInfo dayWiseOfferInfo2 = (DayWiseOfferInfo) CollectionsKt.firstOrNull(dayWiseOfferInfo);
                List<DineoutOffer> offers = (dayWiseOfferInfo2 == null || (addOnOffer = dayWiseOfferInfo2.getAddOnOffer()) == null) ? null : addOnOffer.getOffers();
                boolean z4 = offers == null || offers.isEmpty();
                int i5 = 4;
                androidx.compose.foundation.pager.b bVar = new androidx.compose.foundation.pager.b(dayWiseOfferInfo, i5);
                String str = dVar.b;
                float fS = dVar.g().s(g.dimen_260dp);
                float fS2 = dVar.g().s(g.dimen_110dp);
                SharedPreferences sharedPreferences3 = dVar.f46824j;
                if (sharedPreferences3 != null) {
                    return new in.swiggy.android.mndutils.tooltip.b(bVar, str, fS, fS2, sharedPreferences3, dVar.e(), dVar.f46817c, new in.swiggy.android.dodigitalmenu.navigator.b(dVar, i5), z4 ? dVar.g().s(g.dimen_20dp) : dVar.g().s(g.dimen_12dp), ToolTipType.DINECASH_RDP, new b(dVar, i3), false, 22528);
                }
                Intrinsics.l("sharedPreferences");
                throw null;
        }
    }
}

package in.swiggy.android.widget.rxcards.viewmodels.rig;

import android.os.Build;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends w implements in.swiggy.android.listingkit.interfaces.m {
    public final RIGEntity A1;
    public final AnalyticsData C1;
    public final in.swiggy.android.analytics.attribution.b T1;
    public final io.reactivex.internal.disposables.a U1;
    public Map V1;
    public final in.swiggy.android.mxn.feature.dynamicwidget.g W1;
    public final boolean X1;
    public final Lazy Y1;
    public final in.swiggy.android.dash.timeline.list.viewModel.l Z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(RIGEntity rIGEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2, boolean z, boolean z2, in.swiggy.android.mxn.feature.dynamicwidget.g gVar) {
        super(rIGEntity, analyticsData, bVar, aVar, aVar2, z, (DishGroupViewType) null, z2, 128);
        rIGEntity.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.A1 = rIGEntity;
        this.C1 = analyticsData;
        this.T1 = bVar;
        this.U1 = aVar;
        this.V1 = null;
        this.W1 = gVar;
        this.X1 = rIGEntity.getIsPartOfRdgCollection();
        this.Y1 = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 18));
        this.Z1 = new in.swiggy.android.dash.timeline.list.viewModel.l(this, 12);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w, in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.menucommons.intefaces.f
    public final void B3(Map map) {
        this.V1 = map;
    }

    @Override // in.swiggy.android.listingkit.interfaces.m
    public final void O2(Function1 function1) {
        for (in.swiggy.android.mvvm.base.a aVar : this.E) {
            in.swiggy.android.listingkit.interfaces.n nVar = aVar instanceof in.swiggy.android.listingkit.interfaces.n ? (in.swiggy.android.listingkit.interfaces.n) aVar : null;
            if (nVar != null) {
                function1.invoke(nVar);
            }
        }
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w, in.swiggy.android.widget.rxcards.viewmodels.rig.r
    public final in.swiggy.android.mvvm.base.a d(ListingMenuItem listingMenuItem, AnalyticsData analyticsData, int i2, HashMap map) throws JSONException {
        Map<String, String> extraData = analyticsData.getExtraData();
        LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
        in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, listingMenuItem.getMenuItem().priceComparisonComms);
        AnalyticsData analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, p0.o(linkedHashMap), 127, null);
        RIGEntity rIGEntity = this.A1;
        Restaurant restaurant = rIGEntity.getData().getRestaurant();
        in.swiggy.android.dishkit.interfaces.a aVar = this.A;
        int i3 = i2 + 1;
        RequestContextMetadata contextMetadata = rIGEntity.getContextMetadata();
        p pVar = new p(listingMenuItem, restaurant, analyticsDataCopy$default, this.U1, this.q, aVar, this.r, i3, this.y, this.T1, map, contextMetadata != null ? contextMetadata.getRequestId() : null, rIGEntity.getContextMetadata(), rIGEntity.getData().getDishGroupTitle(), this.p0, this.C1);
        pVar.init();
        return pVar;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r
    public final TextColor f() {
        return TextColor.TEXT_COLOR_LOW_EMPHASIS;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r
    public final TextStyleV2 g() {
        return TextStyleV2.CAPTION_NEUTRAL_BOLD;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r
    public final Map h(ListingMenuItem listingMenuItem) {
        listingMenuItem.getClass();
        MenuItemOfferCategory menuItemOfferCategory = listingMenuItem.getMenuItem().offerCategory;
        String lowerCase = null;
        String strName = menuItemOfferCategory != null ? menuItemOfferCategory.name() : null;
        if (strName == null || StringsKt.T(strName) || "INVALID".equalsIgnoreCase(strName)) {
            return null;
        }
        if (strName != null) {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        return androidx.compose.ui.unit.a.q(PaymentConstants.OFFER_APPLIED, lowerCase);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w, in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.J = new in.swiggy.android.widget.restaurant.commons.model.a(TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.commonsui.ui.g.dimen_1dp, Integer.valueOf(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp), Integer.valueOf(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_14dp));
        super.init();
        int i2 = in.swiggy.android.widget.rxcards.b.shadow_ambient_2;
        in.swiggy.android.mvvm.services.k kVar = this.f78111l;
        this.G = kVar.a(i2);
        this.H = kVar.a(in.swiggy.android.widget.rxcards.b.shadow_spot_2);
        m();
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r
    public final TextColor j() {
        return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w, in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.menucommons.intefaces.f
    public final Map j2() {
        return this.V1;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w, in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.C1;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r
    public final void m() {
        this.I.f(this.f78111l.s(Build.VERSION.SDK_INT < 28 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_8dp));
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r
    public final in.swiggy.dls.componentkit.slot.b o() {
        Restaurant restaurant = this.f78106g;
        if (!restaurant.enableWidgetBadges) {
            return null;
        }
        List list = restaurant.widgetBadges;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        return new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(list, this.W1);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.r, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        io.reactivex.internal.disposables.a aVar = this.U1;
        io.reactivex.disposables.a aVar2 = aVar instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) aVar : null;
        if (aVar2 != null) {
            aVar2.dispose();
        }
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.rig.w
    public final RIGEntity p() {
        return this.A1;
    }
}

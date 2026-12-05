package in.swiggy.android.widget.griddishfirst.items.factories;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.widgetitem.dishfirst.t;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.griddishfirst.items.b {
    @Override // in.swiggy.android.widget.griddishfirst.items.b
    public final in.swiggy.android.widget.commons.d a(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, int i2, in.swiggy.android.widget.griddishfirst.items.a aVar2) {
        HashMap map = new HashMap();
        in.swiggy.android.widget.griddishfirst.e eVar = aVar2.f73093l;
        in.swiggy.android.widgetitem.dishfirst.analytics.a aVar3 = eVar.f73068k;
        GridDishFirstSection gridDishFirstSection = aVar2.f73083a;
        AnalyticsData analyticsDataF = aVar3.f(aVar, i2, gridDishFirstSection.getWidgetType(), gridDishFirstSection.getMenuCategoryIdentifier(), map);
        if (analyticsDataF.getExtraData() == null) {
            analyticsDataF.setExtraData(new LinkedHashMap());
        }
        Map<String, String> extraData = analyticsDataF.getExtraData();
        if (!u.K(extraData)) {
            extraData = null;
        }
        if (extraData != null) {
            coil3.svg.internal.a.g(aVar.getMenuItem().getRestaurant(), extraData);
        }
        analyticsDataF.setAttributionContext("favorites_carousel");
        k kVarS = eVar.s();
        IFeatureFlags iFeatureFlagsN = eVar.n();
        i iVarK = eVar.k();
        j jVarL = eVar.l();
        in.swiggy.android.cartkit.interfaces.a aVar4 = eVar.t;
        in.swiggy.android.dishkit.interfaces.a aVar5 = eVar.u;
        in.swiggy.android.listingkit.interfaces.k kVarE = eVar.e();
        ICartServiceProvider iCartServiceProviderC = eVar.c();
        boolean showMetaInfo = gridDishFirstSection.getShowMetaInfo();
        io.reactivex.internal.disposables.a aVarU = eVar.u();
        in.swiggy.android.commons.utils.contextservice.c cVar = eVar.f73067j;
        SharedPreferences sharedPreferencesT = eVar.t();
        in.swiggy.android.repositories.interfaces.b bVarW = eVar.w();
        in.swiggy.android.listingkit.handlers.c cVar2 = eVar.C;
        in.swiggy.android.analytics.interfaces.a aVar6 = eVar.f73063f;
        String str = aVar2.f73087f;
        String strValueOf = String.valueOf(aVar2.f73086e);
        Integer position = analyticsDataF.getPosition();
        String strValueOf2 = String.valueOf(position != null ? position.intValue() : 9999);
        in.swiggy.android.widgetitem.dishfirst.analytics.a aVar7 = eVar.f73068k;
        int i3 = aVar2.f73088g;
        Integer numValueOf = i3 != 0 ? Integer.valueOf(i3) : null;
        int i4 = aVar2.f73089h;
        Integer numValueOf2 = i4 != 0 ? Integer.valueOf(i4) : null;
        in.swiggy.android.differentialapps.b bVarF = eVar.f();
        androidx.camera.view.c cVar3 = new androidx.camera.view.c(aVar.getMenuItem(), eVar.c(), eVar.C, gridDishFirstSection.getDishCollectionType());
        AppType appType = aVar2.f73090i;
        GridDishFirstSection.DishFirstMetaInfo dishFirstMetaInfo = gridDishFirstSection.getDishFirstMetaInfo();
        c0 c0VarV = eVar.v();
        in.swiggy.android.commons.utils.a aVarB = eVar.b();
        WidgetType widgetType = gridDishFirstSection.getWidgetType();
        WidgetTheme widgetTheme = eVar.f73066i.getWidgetTheme();
        return new t(aVar, kVarS, iFeatureFlagsN, iVarK, jVarL, aVar4, aVar5, kVarE, iCartServiceProviderC, sharedPreferencesT, bVarW, cVar, showMetaInfo, aVarU, cVar2, aVar6, str, strValueOf2, strValueOf, analyticsDataF, aVar7, numValueOf, numValueOf2, bVarF, aVarB, cVar3, widgetType, dishFirstMetaInfo, c0VarV, widgetTheme != null ? widgetTheme.getDefaultMode() : null, appType, eVar.r(), eVar.q(), aVar2.f73085d, aVar2.n, aVar2.f73094m, aVar2.o, aVar2.f73091j);
    }
}

package in.swiggy.android.widget.grid.rxcards.items.factories;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.widget.rxcards.viewmodels.item.e;
import in.swiggy.android.widget.rxcards.viewmodels.item.h;
import in.swiggy.android.widget.rxcards.viewmodels.item.s;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.grid.rxcards.items.favourite.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72996a;

    public /* synthetic */ d(int i2) {
        this.f72996a = i2;
    }

    @Override // in.swiggy.android.widget.grid.rxcards.items.favourite.b
    public final in.swiggy.android.widget.commons.d a(RestaurantEntity restaurantEntity, int i2, in.swiggy.android.widget.grid.rxcards.items.favourite.a aVar) {
        switch (this.f72996a) {
            case 0:
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar = aVar.f73004i;
                if (cVar == null) {
                    return new in.swiggy.android.widget.commons.d();
                }
                Integer num = aVar.f73001f;
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = aVar.f73002g;
                return new e(restaurantEntity, iIntValue, num2 != null ? num2.intValue() : 0, cVar.t, cVar.u, aVar.f73007l, i2, cVar.c(), cVar.l(), cVar.f(), aVar.f73000e, aVar.f72997a.b(), cVar.k(), cVar.f72964g);
            case 1:
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar2 = aVar.f73004i;
                if (cVar2 == null) {
                    return new in.swiggy.android.widget.commons.d();
                }
                Integer num3 = aVar.f73001f;
                Integer num4 = aVar.f73002g;
                LayoutAlignment layoutAlignment = cVar2.t;
                WidgetType widgetType = cVar2.u;
                String str = aVar.f73007l;
                in.swiggy.android.commons.utils.contextservice.c cVarC = cVar2.c();
                k kVarL = cVar2.l();
                in.swiggy.android.analytics.interfaces.a aVarF = cVar2.f();
                String str2 = aVar.f73000e;
                kotlin.jvm.functions.c cVar3 = cVar2.f72964g;
                aVar.f72997a.getClass();
                boolean zN = cVar2.n();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVarK = cVar2.k();
                i iVar = cVar2.C;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                j jVar = cVar2.B;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                String str3 = aVar.f73003h;
                String str4 = aVar.o;
                SharedPreferences sharedPreferences = cVar2.z;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                IFeatureFlags iFeatureFlags = cVar2.F;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                c0 c0Var = cVar2.H;
                if (c0Var != null) {
                    return new h(restaurantEntity, num3, num4, layoutAlignment, widgetType, str, i2, cVarC, kVarL, aVarF, str2, cVar3, zN, bVarK, iVar, jVar, str3, str4, sharedPreferences, iFeatureFlags, c0Var);
                }
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            default:
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar4 = aVar.f73004i;
                in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = aVar.f72997a;
                if (cVar4 == null) {
                    return new in.swiggy.android.widget.commons.d();
                }
                Integer num5 = aVar.f73001f;
                int iIntValue2 = num5 != null ? num5.intValue() : 0;
                Integer num6 = aVar.f73002g;
                int iIntValue3 = num6 != null ? num6.intValue() : 0;
                FavouriteItemStyle favouriteItemStyle = bVar.getFavouriteItemStyle();
                return new s(restaurantEntity, iIntValue2, iIntValue3, favouriteItemStyle != null ? favouriteItemStyle.getLayoutAlignment() : null, bVar.getWidgetType(), aVar.f73007l, i2, cVar4.c(), cVar4.l(), cVar4.f(), aVar.f73000e, bVar.b(), cVar4.k(), cVar4.f72964g);
        }
    }
}

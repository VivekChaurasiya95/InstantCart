package in.swiggy.android.widget.grid.rxcards.items.factories;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Iterator;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72994a;
    public in.swiggy.android.widget.grid.rxcards.dependencies.a b;

    public /* synthetic */ b(int i2) {
        this.f72994a = i2;
    }

    public final in.swiggy.android.widget.commons.d a(RestaurantEntity restaurantEntity, int i2, in.swiggy.android.widget.grid.rxcards.items.a aVar) {
        LayoutAlignment layoutAlignment;
        boolean z;
        SwiggyOneInfo swiggyOneInfo;
        SwiggyOneLogo logoCtx;
        int i3 = this.f72994a;
        restaurantEntity.getClass();
        switch (i3) {
            case 0:
                in.swiggy.android.widget.grid.rxcards.a aVar2 = aVar.f72987f;
                in.swiggy.android.tejas.feature.home.grid.model.restaurants.a aVar3 = aVar.f72983a;
                int i4 = aVar.f72984c;
                if (i4 <= 0) {
                    i4 = aVar2.f72923k;
                }
                int i5 = aVar.f72985d;
                if (i5 <= 0) {
                    i5 = aVar2.f72924l;
                }
                FavouriteItemStyle favouriteItemStyle = aVar3.getFavouriteItemStyle();
                if (favouriteItemStyle == null || (layoutAlignment = favouriteItemStyle.getLayoutAlignment()) == null) {
                    layoutAlignment = aVar2.n;
                }
                LayoutAlignment layoutAlignment2 = layoutAlignment;
                Iterator it = aVar2.f72914a.getInfo().iterator();
                int i6 = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            a0.p();
                            throw null;
                        }
                        Restaurant data = ((RestaurantEntity) next).getData();
                        String logo = (data == null || (swiggyOneInfo = data.swiggyOneInfo) == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null) ? null : logoCtx.getLogo();
                        if (logo == null || logo.length() == 0) {
                            i6 = i7;
                        } else {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                in.swiggy.android.commons.utils.contextservice.c cVar = aVar2.o;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                int iC = com.facebook.appevents.c.c(i4, cVar);
                in.swiggy.android.commons.utils.contextservice.c cVar2 = aVar2.o;
                if (cVar2 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                int iC2 = com.facebook.appevents.c.c(i5, cVar2);
                String str = aVar.f72988g;
                in.swiggy.android.commons.utils.contextservice.c cVar3 = aVar2.o;
                if (cVar3 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                k kVar = aVar2.p;
                if (kVar == null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.q;
                if (aVar4 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                SharedPreferences sharedPreferences = aVar2.s;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                in.swiggy.android.repositories.interfaces.b bVar = aVar2.r;
                if (bVar == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                String str2 = aVar.b;
                kotlin.jvm.functions.c cVar4 = aVar2.f72918f;
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = aVar2.t;
                if (bVar2 == null) {
                    Intrinsics.l("iPageSkeletonDataManager");
                    throw null;
                }
                i iVar = aVar2.v;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                j jVar = aVar2.u;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                String collectionId = aVar3.getCollectionId();
                FavouriteItemStyle favouriteItemStyle2 = aVar3.getFavouriteItemStyle();
                boolean adaptive = favouriteItemStyle2 != null ? favouriteItemStyle2.getAdaptive() : false;
                WidgetTheme widgetTheme = aVar2.f72915c.getWidgetTheme();
                IFeatureFlags iFeatureFlags = aVar2.w;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = this.b;
                if (aVar5 != null) {
                    return new in.swiggy.android.widget.rxcards.viewmodels.item.d(restaurantEntity, Integer.valueOf(iC), Integer.valueOf(iC2), layoutAlignment2, null, str, i2, cVar3, kVar, aVar4, sharedPreferences, bVar, iFeatureFlags, str2, z, bVar2, iVar, jVar, "", collectionId, adaptive, widgetTheme, cVar4, aVar5);
                }
                Intrinsics.l("dependencies");
                throw null;
            default:
                in.swiggy.android.widget.grid.rxcards.a aVar6 = aVar.f72987f;
                kotlin.jvm.functions.c cVar5 = aVar6.f72918f;
                String str3 = aVar.f72988g;
                int i8 = aVar.f72990i;
                int i9 = aVar.f72989h;
                AutoscrollConfig autoscrollConfig = aVar6.f72915c.getAutoscrollConfig();
                boolean zIsEnabled = autoscrollConfig != null ? autoscrollConfig.isEnabled() : false;
                String str4 = aVar.b;
                String str5 = aVar.f72992k;
                String str6 = aVar.f72986e;
                String str7 = aVar.f72991j;
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = this.b;
                if (aVar7 == null) {
                    Intrinsics.l("dependencies");
                    throw null;
                }
                in.swiggy.android.widget.rxcards.viewmodels.a aVar8 = new in.swiggy.android.widget.rxcards.viewmodels.a(restaurantEntity, cVar5, str3, i2, i8, i9, zIsEnabled, str4, str5, str6, str7, aVar7);
                aVar8.T0();
                return aVar8;
        }
    }
}

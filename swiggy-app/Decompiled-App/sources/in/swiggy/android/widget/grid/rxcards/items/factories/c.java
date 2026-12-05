package in.swiggy.android.widget.grid.rxcards.items.factories;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.rxcards.viewmodels.item.p;
import in.swiggy.android.widget.rxcards.viewmodels.item.r;
import in.swiggy.android.widget.rxcards.viewmodels.item.t;
import in.swiggy.android.widget.rxcards.viewmodels.item.u;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.widget.grid.rxcards.items.favourite.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72995a;
    public in.swiggy.android.widget.grid.rxcards.dependencies.a b;

    public /* synthetic */ c(int i2) {
        this.f72995a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:81:0x02c6  */
    @Override // in.swiggy.android.widget.grid.rxcards.items.favourite.b
    public final in.swiggy.android.widget.commons.d a(RestaurantEntity restaurantEntity, int i2, in.swiggy.android.widget.grid.rxcards.items.favourite.a aVar) {
        SwiggyOneLogo logoCtx;
        HashMap mapI;
        HashMap map;
        WidgetTheme widgetTheme;
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2;
        switch (this.f72995a) {
            case 0:
                boolean z = true;
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar = aVar.f73004i;
                Integer num = aVar.f73002g;
                Integer num2 = aVar.f73001f;
                in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = aVar.f72997a;
                if (cVar != null) {
                    int iC = com.facebook.appevents.c.c(num2 != null ? num2.intValue() : 0, cVar.c());
                    int iC2 = com.facebook.appevents.c.c(num != null ? num.intValue() : 0, cVar.c());
                    LayoutAlignment layoutAlignment = cVar.t;
                    WidgetType widgetType = cVar.u;
                    String str = aVar.f73007l;
                    in.swiggy.android.commons.utils.contextservice.c cVarC = cVar.c();
                    k kVarL = cVar.l();
                    in.swiggy.android.analytics.interfaces.a aVarF = cVar.f();
                    SharedPreferences sharedPreferences = cVar.z;
                    if (sharedPreferences == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    in.swiggy.android.repositories.interfaces.b bVar2 = cVar.y;
                    if (bVar2 == null) {
                        Intrinsics.l("xpExperimentContext");
                        throw null;
                    }
                    String str2 = aVar.f73000e;
                    kotlin.jvm.functions.c cVar2 = cVar.f72964g;
                    bVar.getClass();
                    boolean zN = cVar.n();
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVarK = cVar.k();
                    i iVar = cVar.C;
                    if (iVar == null) {
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    }
                    j jVar = cVar.B;
                    if (jVar == null) {
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    }
                    String str3 = aVar.q;
                    String collectionId = bVar.getCollectionId();
                    boolean z2 = aVar.f73006k;
                    WidgetTheme widgetTheme2 = cVar.b.getWidgetTheme();
                    IFeatureFlags iFeatureFlags = cVar.F;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = this.b;
                    if (aVar3 == null) {
                        Intrinsics.l("dependencies");
                        throw null;
                    }
                    in.swiggy.android.widget.rxcards.viewmodels.item.d dVar = new in.swiggy.android.widget.rxcards.viewmodels.item.d(restaurantEntity, Integer.valueOf(iC), Integer.valueOf(iC2), layoutAlignment, widgetType, str, i2, cVarC, kVarL, aVarF, sharedPreferences, bVar2, iFeatureFlags, str2, zN, bVarK, iVar, jVar, str3, collectionId, z2, widgetTheme2, cVar2, aVar3);
                    cVar.p = dVar.b();
                    return dVar;
                }
                in.swiggy.android.widget.grid.rxcards.favourite.d dVar2 = aVar.f73005j;
                if (dVar2 == null) {
                    return new in.swiggy.android.widget.commons.d();
                }
                in.swiggy.android.commons.utils.contextservice.c cVar3 = dVar2.f72976g;
                int iIntValue = num2 != null ? num2.intValue() : 0;
                cVar3.getClass();
                int iC3 = com.facebook.appevents.c.c(iIntValue, cVar3);
                int iIntValue2 = num != null ? num.intValue() : 0;
                cVar3.getClass();
                int iC4 = com.facebook.appevents.c.c(iIntValue2, cVar3);
                LayoutAlignment layoutAlignment2 = dVar2.C;
                WidgetType widgetType2 = dVar2.D;
                String str4 = aVar.f73007l;
                in.swiggy.android.commons.utils.contextservice.c cVar4 = dVar2.f72976g;
                k kVar = dVar2.f72977h;
                in.swiggy.android.analytics.interfaces.a aVar4 = dVar2.f72978i;
                SharedPreferences sharedPreferences2 = dVar2.f72979j;
                in.swiggy.android.repositories.interfaces.b bVar3 = dVar2.n;
                String str5 = aVar.f73000e;
                kotlin.jvm.functions.c cVar5 = dVar2.r;
                bVar.getClass();
                Iterator it = dVar2.f72971a.getInfo().iterator();
                int i3 = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            a0.p();
                            throw null;
                        }
                        Iterator it2 = it;
                        SwiggyOneInfo swiggyOneInfo = ((RestaurantEntity) next).getData().swiggyOneInfo;
                        String logo = (swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null) ? null : logoCtx.getLogo();
                        if (logo == null || logo.length() == 0) {
                            it = it2;
                            i3 = i4;
                        }
                    } else {
                        z = false;
                    }
                }
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar4 = dVar2.f72980k;
                i iVar2 = dVar2.f72982m;
                j jVar2 = dVar2.f72981l;
                String str6 = aVar.q;
                String collectionId2 = bVar.getCollectionId();
                boolean z3 = aVar.f73006k;
                WidgetTheme widgetTheme3 = dVar2.b.getWidgetTheme();
                IFeatureFlags iFeatureFlags2 = dVar2.x;
                if (iFeatureFlags2 == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = this.b;
                if (aVar5 == null) {
                    Intrinsics.l("dependencies");
                    throw null;
                }
                in.swiggy.android.widget.rxcards.viewmodels.item.d dVar3 = new in.swiggy.android.widget.rxcards.viewmodels.item.d(restaurantEntity, Integer.valueOf(iC3), Integer.valueOf(iC4), layoutAlignment2, widgetType2, str4, i2, cVar4, kVar, aVar4, sharedPreferences2, bVar3, iFeatureFlags2, str5, z, bVar4, iVar2, jVar2, str6, collectionId2, z3, widgetTheme3, cVar5, aVar5);
                dVar2.z = dVar3.b();
                return dVar3;
            case 1:
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar6 = aVar.f73004i;
                in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar5 = aVar.f72997a;
                if (cVar6 == null) {
                    return new in.swiggy.android.widget.commons.d();
                }
                IFeatureFlags iFeatureFlags3 = cVar6.F;
                if (iFeatureFlags3 == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                Pair pair = (com.facebook.appevents.j.S(com.facebook.appevents.j.S(-1, "0"), iFeatureFlags3.getValue("async_inflation_enabled")) & 1) == 1 ? new Pair(Integer.valueOf(cVar6.l().n(g.dimen_157dp)), Integer.valueOf(cVar6.l().n(g.dimen_238dp))) : null;
                Integer num3 = aVar.f73001f;
                Integer num4 = aVar.f73002g;
                Pair pair2 = pair;
                WidgetType widgetType3 = cVar6.u;
                String str7 = aVar.f73007l;
                in.swiggy.android.commons.utils.contextservice.c cVarC2 = cVar6.c();
                k kVarL2 = cVar6.l();
                in.swiggy.android.analytics.interfaces.a aVarF2 = cVar6.f();
                String str8 = aVar.f73000e;
                boolean z4 = true;
                kotlin.jvm.functions.c cVar7 = cVar6.f72964g;
                String strB = bVar5.b();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVarK2 = cVar6.k();
                in.swiggy.android.listingkit.interfaces.k kVarB = cVar6.b();
                io.reactivex.internal.disposables.a aVar6 = cVar6.E;
                if (aVar6 == null) {
                    Intrinsics.l("disposableContainer");
                    throw null;
                }
                if (cVar6.u == WidgetType.WIDGET_TYPE_NEW_RX_DISCOVERY) {
                    String strA = bVar5.a();
                    if (strA != null && !StringsKt.T(strA)) {
                        String strA2 = bVar5.a();
                        if (strA2 != null) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String str9 = cVar6.f72966i;
                            String str10 = cVar6.f72967j;
                            Restaurant data = ((RestaurantEntity) bVar5.getInfo().get(i2)).getData();
                            data.getClass();
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            if (!h0.T(data) && data.pocketHeroMenuPopup == null) {
                                z4 = false;
                            }
                            String strC = dVarA.c(o0.b(new Pair("PH", String.valueOf(z4))));
                            strC.getClass();
                            aVar7.getClass();
                            mapI = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.k(str9, str10, strA2, strC);
                            HashMap map2 = cVar6.f72968k;
                            if (map2 != null) {
                                mapI.putAll(map2);
                            }
                            in.swiggy.android.widget.grid.rxcards.b.a(mapI, cVar6.f72969l);
                        } else {
                            widgetType3 = widgetType3;
                            str7 = str7;
                            kVarL2 = kVarL2;
                            aVarF2 = aVarF2;
                            str8 = str8;
                            map = null;
                        }
                        widgetTheme = cVar6.b.getWidgetTheme();
                        aVar2 = this.b;
                        if (aVar2 != null) {
                            Intrinsics.l("dependencies");
                            throw null;
                        }
                        p pVar = new p(restaurantEntity, num3, num4, widgetType3, str7, i2, cVarC2, kVarL2, aVarF2, str8, cVar7, strB, bVarK2, kVarB, aVar6, map, pair2, widgetTheme, aVar2, aVar.r);
                        pVar.h1();
                        return pVar;
                    }
                    mapI = cVar6.i((RestaurantEntity) bVar5.getInfo().get(i2));
                } else {
                    mapI = cVar6.i((RestaurantEntity) bVar5.getInfo().get(i2));
                }
                map = mapI;
                widgetTheme = cVar6.b.getWidgetTheme();
                aVar2 = this.b;
                if (aVar2 != null) {
                    Intrinsics.l("dependencies");
                    throw null;
                }
                p pVar2 = new p(restaurantEntity, num3, num4, widgetType3, str7, i2, cVarC2, kVarL2, aVarF2, str8, cVar7, strB, bVarK2, kVarB, aVar6, map, pair2, widgetTheme, aVar2, aVar.r);
                pVar2.h1();
                return pVar2;
            case 2:
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar8 = aVar.f73004i;
                if (cVar8 == null) {
                    return new in.swiggy.android.widget.commons.d();
                }
                Integer num5 = aVar.f73001f;
                Integer num6 = aVar.f73002g;
                WidgetType widgetType4 = cVar8.u;
                String str11 = aVar.f73007l;
                in.swiggy.android.commons.utils.contextservice.c cVarC3 = cVar8.c();
                k kVarL3 = cVar8.l();
                in.swiggy.android.analytics.interfaces.a aVarF3 = cVar8.f();
                String str12 = aVar.f73000e;
                kotlin.jvm.functions.c cVar9 = cVar8.f72964g;
                String strB2 = aVar.f72997a.b();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVarK3 = cVar8.k();
                in.swiggy.android.listingkit.interfaces.k kVarB2 = cVar8.b();
                io.reactivex.internal.disposables.a aVar8 = cVar8.E;
                if (aVar8 == null) {
                    Intrinsics.l("disposableContainer");
                    throw null;
                }
                HashMap mapI2 = cVar8.i(restaurantEntity);
                WidgetTheme widgetTheme4 = cVar8.b.getWidgetTheme();
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = this.b;
                if (aVar9 != null) {
                    return new r(restaurantEntity, num5, num6, widgetType4, str11, i2, cVarC3, kVarL3, aVarF3, str12, cVar9, strB2, bVarK3, kVarB2, aVar8, mapI2, widgetTheme4, aVar9);
                }
                Intrinsics.l("dependencies");
                throw null;
            case 3:
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar10 = aVar.f73004i;
                if (cVar10 == null) {
                    return new in.swiggy.android.widget.commons.d();
                }
                Integer num7 = aVar.f73001f;
                Integer num8 = aVar.f73002g;
                WidgetType widgetType5 = cVar10.u;
                String str13 = aVar.f73007l;
                in.swiggy.android.commons.utils.contextservice.c cVarC4 = cVar10.c();
                k kVarL4 = cVar10.l();
                in.swiggy.android.analytics.interfaces.a aVarF4 = cVar10.f();
                String str14 = aVar.f73000e;
                kotlin.jvm.functions.c cVar11 = cVar10.f72964g;
                String strB3 = aVar.f72997a.b();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVarK4 = cVar10.k();
                in.swiggy.android.listingkit.interfaces.k kVarB3 = cVar10.b();
                io.reactivex.internal.disposables.a aVar10 = cVar10.E;
                if (aVar10 == null) {
                    Intrinsics.l("disposableContainer");
                    throw null;
                }
                HashMap mapI3 = cVar10.i(restaurantEntity);
                WidgetTheme widgetTheme5 = cVar10.b.getWidgetTheme();
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = this.b;
                if (aVar11 == null) {
                    Intrinsics.l("dependencies");
                    throw null;
                }
                u uVar = new u(restaurantEntity, num7, num8, widgetType5, str13, i2, cVarC4, kVarL4, aVarF4, str14, cVar11, strB3, bVarK4, kVarB3, aVar10, mapI3, widgetTheme5, aVar11);
                uVar.h1();
                return uVar;
            default:
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar12 = aVar.f73004i;
                if (cVar12 == null) {
                    return new in.swiggy.android.widget.commons.d();
                }
                Integer num9 = aVar.f73001f;
                Integer num10 = aVar.f73002g;
                WidgetType widgetType6 = cVar12.u;
                String str15 = aVar.f73007l;
                in.swiggy.android.commons.utils.contextservice.c cVarC5 = cVar12.c();
                k kVarL5 = cVar12.l();
                in.swiggy.android.analytics.interfaces.a aVarF5 = cVar12.f();
                String str16 = aVar.f73000e;
                kotlin.jvm.functions.c cVar13 = cVar12.f72964g;
                String strB4 = aVar.f72997a.b();
                in.swiggy.android.listingkit.interfaces.k kVarB4 = cVar12.b();
                io.reactivex.internal.disposables.a aVar12 = cVar12.E;
                if (aVar12 == null) {
                    Intrinsics.l("disposableContainer");
                    throw null;
                }
                HashMap mapI4 = cVar12.i(restaurantEntity);
                WidgetTheme widgetTheme6 = cVar12.b.getWidgetTheme();
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = this.b;
                if (aVar13 != null) {
                    return new t(restaurantEntity, num9, num10, widgetType6, str15, i2, cVarC5, kVarL5, aVarF5, str16, cVar13, strB4, kVarB4, aVar12, mapI4, widgetTheme6, aVar13);
                }
                Intrinsics.l("dependencies");
                throw null;
        }
    }
}

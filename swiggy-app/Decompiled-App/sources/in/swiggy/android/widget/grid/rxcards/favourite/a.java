package in.swiggy.android.widget.grid.rxcards.favourite;

import android.content.SharedPreferences;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.listingkit.interfaces.o;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.cart.crouton.compose.p;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantEntityExtraDetails;
import in.swiggy.swiggy.mxn_kit.common.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.f0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.gridsectionfactory.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dagger.b f72949a;
    public dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f72950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f72951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f72952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f72953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f72954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f72955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f72956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SharedPreferences f72957j;

    /* JADX WARN: Code duplicated, block: B:326:0x0797  */
    /* JADX WARN: Code duplicated, block: B:331:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:333:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:351:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:353:0x07fa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v118 */
    /* JADX WARN: Type inference failed for: r0v119 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v120 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v122 */
    /* JADX WARN: Type inference failed for: r0v123 */
    /* JADX WARN: Type inference failed for: r0v124 */
    /* JADX WARN: Type inference failed for: r0v125 */
    /* JADX WARN: Type inference failed for: r0v126 */
    /* JADX WARN: Type inference failed for: r0v127 */
    /* JADX WARN: Type inference failed for: r0v13, types: [in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r0v80, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r19v4, types: [java.lang.Throwable, java.util.Map, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v47, types: [in.swiggy.android.widget.commons.d[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v42 */
    @Override // in.swiggy.android.gridsectionfactory.interfaces.a
    public final in.swiggy.android.widget.commons.grid.a a(GridWidgetItem gridWidgetItem, in.swiggy.android.gridsectionfactory.models.a aVar, MapBuilder mapBuilder) throws Throwable {
        int iMax;
        FavouriteItemStyle favouriteItemStyle;
        String str;
        Object obj;
        ?? r3;
        Map<String, String> linkedHashMap;
        ?? highPriorityMetaData;
        in.swiggy.android.widget.grid.rxcards.factory.b bVar;
        LinkedHashMap linkedHashMap2;
        HighPriorityMetaData highPriorityMetaData2;
        boolean z;
        String requestId;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar2;
        Map map;
        ?? A;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar3;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar4;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar5;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar6;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar7;
        String requestId2;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar8;
        Map<String, String> extraData;
        ?? A2;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar9;
        Map<String, String> linkedHashMap3;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar10;
        Throwable th;
        Iterator it;
        String str2;
        Integer num;
        in.swiggy.android.commons.utils.contextservice.c cVar;
        String str3;
        in.swiggy.android.widget.grid.rxcards.items.favourite.b bVar11;
        String str4 = aVar.f51714g;
        kotlin.jvm.functions.c cVar2 = aVar.f51716i;
        gridWidgetItem.getClass();
        if (!(gridWidgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b)) {
            return null;
        }
        boolean zE = Intrinsics.e(mapBuilder.get("MXN_TYPE"), "STAGGERED_TYPE");
        GridLayout gridLayout = aVar.b;
        if (zE) {
            in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar12 = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem;
            String str5 = aVar.f51713f;
            String str6 = aVar.f51709a;
            String str7 = aVar.s;
            int i2 = aVar.f51710c;
            int i3 = aVar.f51711d;
            in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f72950c;
            if (cVar3 == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            k kVar = this.f72951d;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f72952e;
            if (aVar2 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            SharedPreferences sharedPreferences = this.f72957j;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar13 = this.f72953f;
            if (bVar13 == null) {
                Intrinsics.l("iPageSkeletonDataManager");
                throw null;
            }
            j jVar = this.f72954g;
            if (jVar == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            i iVar = this.f72955h;
            if (iVar == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            in.swiggy.android.repositories.interfaces.b bVar14 = this.f72956i;
            if (bVar14 == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            String str8 = "~";
            Object obj2 = "PH";
            Object obj3 = "category";
            in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar15 = bVar12;
            d dVar = new d(bVar15, gridLayout, str5, str6, str7, i2, i3, cVar3, kVar, aVar2, sharedPreferences, bVar13, jVar, iVar, bVar14, str4, aVar.t, aVar.u, cVar2);
            dagger.b bVar16 = this.b;
            if (bVar16 == null) {
                Intrinsics.l("gridStackedFavouriteSectionViewModelMembersInjector");
                throw null;
            }
            bVar16.injectMembers(dVar);
            FavouriteItemStyle favouriteItemStyle2 = bVar15.getFavouriteItemStyle();
            if (favouriteItemStyle2 != null) {
                dVar.F = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, favouriteItemStyle2.getWidth(), favouriteItemStyle2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                dagger.b bVar17 = dVar.u;
                if (bVar17 == null) {
                    Intrinsics.l("memberInjectorDimensionHelper");
                    throw null;
                }
                bVar17.injectMembers(dVar.a());
                dVar.A = Integer.valueOf(dVar.a().e());
                dVar.B = Integer.valueOf(dVar.a().d());
                dVar.C = favouriteItemStyle2.getLayoutAlignment();
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = bVar15.getInfo().iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                RestaurantEntity restaurantEntity = (RestaurantEntity) next;
                String str9 = restaurantEntity.getData().mId;
                Map mapG = p0.g(new Pair("property_type", w.m(str6, "-->", str7)), new Pair("collection_id", bVar15.getCollectionId()));
                kotlinx.serialization.json.a aVar3 = kotlinx.serialization.json.b.f88604d;
                aVar3.getClass();
                z1 z1Var = z1.f88597a;
                in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar18 = bVar15;
                String strD = aVar3.d(new r0(z1Var, com.facebook.appevents.j.x(z1Var)), mapG);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                String str10 = dVar.o;
                HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str10, str6);
                mapC.put("tabId", str7 == null ? "" : str7);
                mapC.put("collid", bVar18.getCollectionId());
                String str11 = dVar.p;
                if (str11 == null) {
                    str11 = "";
                }
                mapC.put("tabName", str11);
                Restaurant data = restaurantEntity.getData();
                data.getClass();
                Iterator it3 = it2;
                Object obj4 = obj2;
                String strC = in.swiggy.android.tejas.commons.utils.a.a().c(o0.b(new Pair(obj4, String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null))));
                strC.getClass();
                Object obj5 = obj3;
                mapC.put(obj5, strC);
                coil3.svg.internal.a.g(restaurantEntity.getData(), mapC);
                in.swiggy.android.widget.grid.rxcards.b.a(mapC, dVar.q);
                restaurantEntity.setAnalyticsData(new AnalyticsData(dVar.f72972c, str9, strD, "impression-stacked-widgets-item", "click-stacked-widgets-item", 0, null, mapC, 64, null));
                Map map2 = dVar.v;
                in.swiggy.android.widget.commons.d dVarA = (map2 == null || (bVar11 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map2.get(RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET)) == null) ? null : bVar11.a(restaurantEntity, i4, new in.swiggy.android.widget.grid.rxcards.items.favourite.a(dVar.f72971a, 0, dVar.f72972c, dVar.A, dVar.B, str10, null, dVar, true, dVar.f72973d, dVar.f72974e, dVar.f72975f, null, str7 == null ? "" : str7, new s(dVar, 18), 16640));
                if (dVarA != null) {
                    arrayList.add(dVarA);
                }
                bVar15 = bVar18;
                obj2 = obj4;
                i4 = i5;
                obj3 = obj5;
                it2 = it3;
            }
            in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar19 = bVar15;
            boolean z2 = dVar.G;
            ArrayList<in.swiggy.android.mvvm.base.a> arrayList2 = dVar.E;
            if (!z2 || ((i2 <= 1 && i3 <= 1) || dVar.A == null || (num = dVar.B) == null)) {
                arrayList2.addAll(arrayList);
            } else {
                int iIntValue = num.intValue();
                Integer num2 = dVar.A;
                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                int i6 = i2 * i3;
                ?? r5 = new in.swiggy.android.widget.commons.d[i6];
                int i7 = 0;
                while (true) {
                    cVar = dVar.f72976g;
                    if (i7 >= i6) {
                        break;
                    }
                    r5[i7] = new e(iIntValue2, iIntValue, cVar);
                    i7++;
                }
                int size = i6 - arrayList.size();
                if (size > 0) {
                    int i8 = 0;
                    while (i8 < size) {
                        if (i8 == 0) {
                            ExploreEntity exploreEntityC = bVar19.c();
                            if (exploreEntityC != null) {
                                p pVar = new p(16, exploreEntityC, dVar);
                                Integer numValueOf = Integer.valueOf(iIntValue2);
                                int i9 = dVar.z;
                                if (i9 <= 0) {
                                    i9 = iIntValue;
                                }
                                Integer numValueOf2 = Integer.valueOf(i9);
                                str3 = str8;
                                String strM = w.m(bVar19.getCollectionId(), str3, bVar19.getTheme());
                                String strM2 = w.m(bVar19.getCollectionId(), str3, bVar19.getTheme());
                                int size2 = bVar19.getInfo().size();
                                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = dVar.t;
                                if (aVar4 == null) {
                                    Intrinsics.l("dependencies");
                                    throw null;
                                }
                                arrayList.add(new in.swiggy.android.widget.rxcards.viewmodels.cta.b(exploreEntityC, pVar, numValueOf, numValueOf2, dVar.f72978i, "impression-stacked-widgets-item-see-all", strM, "see-all", "click-stacked-widgets-item-see-all", strM2, "see-all", size2, dVar.f72972c, aVar4));
                            } else {
                                str3 = str8;
                                arrayList.add(new e(iIntValue2, iIntValue, cVar));
                            }
                        } else {
                            str3 = str8;
                            arrayList.add(new e(iIntValue2, iIntValue, cVar));
                        }
                        i8++;
                        size = size;
                        str8 = str3;
                    }
                }
                int i10 = 0;
                for (int i11 = 0; i11 < i2; i11++) {
                    for (int i12 = 0; i12 < i3; i12++) {
                        r5[(i12 * i2) + i11] = arrayList.get(i10);
                        i10++;
                    }
                }
                f0.v(arrayList2, r5);
            }
            if (arrayList2.size() > 0) {
                int iMax2 = 0;
                for (in.swiggy.android.mvvm.base.a aVar5 : arrayList2) {
                    if (aVar5 instanceof o) {
                        iMax2 = Math.max(iMax2, ((o) aVar5).b());
                    }
                }
                dVar.y = iMax2 * i2;
            }
            return dVar;
        }
        boolean z3 = false;
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar20 = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem;
        String collectionId = bVar20.getCollectionId();
        WidgetType widgetType = bVar20.getWidgetType();
        WidgetType widgetType2 = WidgetType.WIDGET_TYPE_BIG_RX_CARD_GRID;
        int i13 = widgetType == widgetType2 ? aVar.f51712e : 0;
        int i14 = aVar.f51710c;
        int i15 = aVar.f51711d;
        String str12 = aVar.f51713f;
        int i16 = i13;
        String str13 = aVar.f51709a;
        HashMap map3 = aVar.f51720m;
        Map<? extends String, ? extends String> map4 = aVar.u;
        HighPriorityMetaData highPriorityMetaData3 = aVar.v;
        Function0 function0 = aVar.w;
        String str14 = "PH";
        Object obj6 = "category";
        c cVar4 = new c(bVar20, gridLayout, collectionId, i16, i14, i15, cVar2, str12, str4, str13, map3, map4, highPriorityMetaData3, function0);
        HighPriorityMetaData highPriorityMetaData4 = highPriorityMetaData3;
        dagger.b bVar21 = this.f72949a;
        if (bVar21 == null) {
            Intrinsics.l("gridFavouriteSectionViewModelV2MembersInjector");
            throw null;
        }
        bVar21.injectMembers(cVar4);
        FavouriteItemStyle favouriteItemStyle3 = bVar20.getFavouriteItemStyle();
        if (favouriteItemStyle3 != null) {
            cVar4.N = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, favouriteItemStyle3.getWidth(), favouriteItemStyle3.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
            dagger.b bVar22 = cVar4.G;
            if (bVar22 == null) {
                Intrinsics.l("memberInjectorDimensionHelper");
                throw null;
            }
            bVar22.injectMembers(cVar4.e());
            cVar4.r = Integer.valueOf(cVar4.e().e());
            cVar4.s = Integer.valueOf(cVar4.e().d());
            cVar4.t = favouriteItemStyle3.getLayoutAlignment();
        }
        Throwable th2 = null;
        WidgetType widgetType3 = cVar4.u;
        if (widgetType3 == widgetType2) {
            Integer num3 = cVar4.r;
            cVar4.n = num3 != null ? num3.intValue() : 0;
            Integer num4 = cVar4.s;
            cVar4.o = num4 != null ? num4.intValue() : 0;
        }
        Iterator it4 = bVar20.getInfo().iterator();
        int i17 = 0;
        while (true) {
            boolean zHasNext = it4.hasNext();
            ArrayList<in.swiggy.android.widget.commons.d> arrayList3 = cVar4.M;
            if (!zHasNext) {
                boolean z4 = z3;
                ExploreEntity exploreEntityC2 = bVar20.c();
                if (exploreEntityC2 != null && (favouriteItemStyle = bVar20.getFavouriteItemStyle()) != null && favouriteItemStyle.getAdaptive()) {
                    cVar4.N = new in.swiggy.swiggy.mxn_kit.common.d(cVar4.b, favouriteItemStyle.getWidth(), favouriteItemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                    dagger.b bVar23 = cVar4.G;
                    if (bVar23 == null) {
                        Intrinsics.l("memberInjectorDimensionHelper");
                        throw null;
                    }
                    bVar23.injectMembers(cVar4.e());
                    int iE = cVar4.e().e();
                    int iD = cVar4.e().d();
                    int i18 = cVar4.p;
                    if (i18 > 0) {
                        iD = i18;
                    }
                    in.swiggy.android.analytics.interfaces.a aVarF = cVar4.f();
                    String strM3 = w.m(bVar20.getCollectionId(), "~", bVar20.getTheme());
                    String strM4 = w.m(bVar20.getCollectionId(), "~", bVar20.getTheme());
                    int size3 = bVar20.getInfo().size();
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = cVar4.J;
                    if (aVar6 == null) {
                        Intrinsics.l("dependencies");
                        throw null;
                    }
                    arrayList3.add(new in.swiggy.android.widget.rxcards.viewmodels.cta.b(exploreEntityC2, new p(15, exploreEntityC2, cVar4), Integer.valueOf(iE), Integer.valueOf(iD), aVarF, "impression-favorite-restaurant-item-see-all", strM3, "see-all", "click-favorite-restaurant-item-see-all", strM4, "see-all", size3, cVar4.f72965h, aVar6));
                }
                if (arrayList3.size() > 0) {
                    ?? r11 = z4;
                    for (in.swiggy.android.widget.commons.d dVar2 : arrayList3) {
                        if (dVar2 instanceof in.swiggy.android.widget.rxcards.viewmodels.item.k) {
                            iMax = Math.max(r11 == true ? 1 : 0, ((in.swiggy.android.widget.rxcards.viewmodels.item.k) dVar2).Y0());
                        } else if (dVar2 instanceof in.swiggy.android.widget.rxcards.viewmodels.item.p) {
                            iMax = Math.max(r11 == true ? 1 : 0, ((in.swiggy.android.widget.rxcards.viewmodels.item.p) dVar2).A1);
                        }
                        r11 = iMax;
                    }
                    cVar4.q = (r11 == true ? 1 : 0) * cVar4.f72962e;
                }
                return cVar4;
            }
            Object next2 = it4.next();
            int i19 = i17 + 1;
            if (i17 < 0) {
                Throwable th3 = th2;
                a0.p();
                throw th3;
            }
            RestaurantEntity restaurantEntity2 = (RestaurantEntity) next2;
            AnalyticsData analyticsData = restaurantEntity2.getAnalyticsData();
            if (analyticsData != null) {
                Restaurant data2 = restaurantEntity2.getData();
                data2.getClass();
                str = str14;
                obj = obj6;
                analyticsData.addExtraParam(new Pair(obj, x0.l(str, String.valueOf((h0.T(data2) || data2.pocketHeroMenuPopup != null) ? true : z3), in.swiggy.android.tejas.commons.utils.a.a())));
            } else {
                str = str14;
                obj = obj6;
            }
            for (String str15 : in.swiggy.android.widget.grid.rxcards.b.f72926a) {
                if (map4 == null || (str2 = map4.get(str15)) == null) {
                    th = th2;
                    it = it4;
                } else {
                    th = th2;
                    AnalyticsData analyticsData2 = restaurantEntity2.getAnalyticsData();
                    it = it4;
                    if (analyticsData2 != null) {
                        analyticsData2.addExtraParam(new Pair(str15, str2));
                    }
                }
                it4 = it;
                th2 = th;
            }
            ?? r19 = th2;
            Iterator it5 = it4;
            switch (b.f72958a[widgetType3.ordinal()]) {
                case 1:
                    widgetType3 = widgetType3;
                    RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                    if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                        r3 = str4;
                    } else {
                        if (StringsKt.T(requestId)) {
                            r3 = r19;
                        } else {
                            boolean zEquals = requestId.equals("null");
                            r3 = requestId;
                            if (zEquals) {
                                r3 = r19;
                            }
                        }
                        if (r3 == 0) {
                            r3 = str4;
                        }
                    }
                    ?? requestSource = contextMetadata != null ? contextMetadata.getRequestSource() : r19;
                    if (contextMetadata == null || (linkedHashMap = contextMetadata.getMetaData()) == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    if (highPriorityMetaData4 == null) {
                        highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : r19;
                        if (highPriorityMetaData == 0) {
                            highPriorityMetaData = new HighPriorityMetaData(r19, r19, 3, r19);
                        }
                    } else {
                        highPriorityMetaData = highPriorityMetaData4;
                    }
                    restaurantEntity2.setContextMetadata(new RequestContextMetadata(r3, requestSource, linkedHashMap, highPriorityMetaData));
                    restaurantEntity2.setWidgetTheme(cVar4.b.getWidgetTheme());
                    Optional optional = cVar4.K;
                    if (optional == null) {
                        Intrinsics.l("restaurantViewModelFactory");
                        throw null;
                    }
                    dagger.a aVar7 = (dagger.a) in.swiggy.android.instamart_widgets.di.b.R(optional);
                    if (aVar7 == null || (bVar = (in.swiggy.android.widget.grid.rxcards.factory.b) aVar7.get()) == null) {
                        highPriorityMetaData2 = highPriorityMetaData4;
                        z = false;
                    } else {
                        in.swiggy.android.tejas.feature.home.grid.model.favourite.a aVarD = bVar20.d();
                        if (aVarD == null) {
                            int i20 = cVar4.f72961d;
                            aVarD = new in.swiggy.android.tejas.feature.home.grid.model.favourite.a(i20, i20 + 1);
                        }
                        in.swiggy.android.tejas.feature.home.grid.model.favourite.a aVarC = aVarD.c(i17);
                        Integer num5 = cVar4.r;
                        int iIntValue3 = num5 != null ? num5.intValue() : -1;
                        Integer num6 = cVar4.s;
                        in.swiggy.android.widget.grid.rxcards.factory.a aVar8 = new in.swiggy.android.widget.grid.rxcards.factory.a(iIntValue3, num6 != null ? num6.intValue() : -2);
                        if (map4 != null) {
                            linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry<? extends String, ? extends String> entry : map4.entrySet()) {
                                HighPriorityMetaData highPriorityMetaData5 = highPriorityMetaData4;
                                if (in.swiggy.android.widget.grid.rxcards.b.f72926a.contains(entry.getKey())) {
                                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                                }
                                highPriorityMetaData4 = highPriorityMetaData5;
                            }
                        } else {
                            linkedHashMap2 = null;
                        }
                        highPriorityMetaData2 = highPriorityMetaData4;
                        AnalyticsData analyticsData3 = (AnalyticsData) bVar.f72940a.a(aVarC.a(), restaurantEntity2);
                        if (analyticsData3 != null) {
                            Integer position = analyticsData3.getPosition();
                            if (position == null) {
                                position = Integer.valueOf(aVarC.b());
                            }
                            analyticsData3.setPosition(position);
                        }
                        if (linkedHashMap2 != null) {
                            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                String str16 = (String) entry2.getKey();
                                String str17 = (String) entry2.getValue();
                                if (analyticsData3 != null) {
                                    analyticsData3.addExtraParam(new Pair(str16, str17));
                                }
                            }
                        }
                        restaurantEntity2.setAnalyticsData(analyticsData3);
                        boolean z5 = restaurantEntity2.getData() != null && restaurantEntity2.getData().t();
                        in.swiggy.android.widget.rxcards.viewmodels.p pVarG = bVar.g(restaurantEntity2, analyticsData3, (in.swiggy.android.analytics.attribution.b) bVar.b.a(aVarC.a(), restaurantEntity2), WidgetVariant.DEFAULT, new RestaurantEntityExtraDetails(bVar.f72947i && z5), aVar8);
                        pVarG.T0();
                        if (z5) {
                            z = false;
                            bVar.f72947i = false;
                        } else {
                            z = false;
                        }
                        pVarG.k2 = ((Boolean) function0.invoke()).booleanValue();
                        arrayList3.add(pVarG);
                    }
                    it4 = it5;
                    highPriorityMetaData4 = highPriorityMetaData2;
                    i17 = i19;
                    z3 = z;
                    obj6 = obj;
                    str14 = str;
                    widgetType3 = widgetType3;
                    th2 = null;
                    break;
                    break;
                case 2:
                    widgetType3 = widgetType3;
                    Map map5 = cVar4.L;
                    ?? A3 = (map5 == null || (bVar2 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map5.get(RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS)) == null) ? r19 : bVar2.a(restaurantEntity2, i17, cVar4.a());
                    if (A3 != 0) {
                        arrayList3.add(A3);
                    }
                    highPriorityMetaData2 = highPriorityMetaData4;
                    z = false;
                    it4 = it5;
                    highPriorityMetaData4 = highPriorityMetaData2;
                    i17 = i19;
                    z3 = z;
                    obj6 = obj;
                    str14 = str;
                    widgetType3 = widgetType3;
                    th2 = null;
                    break;
                case 3:
                    widgetType3 = widgetType3;
                    FavouriteItemStyle favouriteItemStyle4 = bVar20.getFavouriteItemStyle();
                    if (Intrinsics.e(favouriteItemStyle4 != null ? Boolean.valueOf(favouriteItemStyle4.getAdaptive()) : r19, Boolean.TRUE)) {
                        IFeatureFlags iFeatureFlags = cVar4.F;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw r19;
                        }
                        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("show_adaptive_tile"), false)) {
                            Map map6 = cVar4.L;
                            ?? A4 = (map6 == null || (bVar4 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map6.get(RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET)) == null) ? r19 : bVar4.a(restaurantEntity2, i17, cVar4.a());
                            if (A4 != 0) {
                                arrayList3.add(A4);
                            }
                        } else {
                            map = cVar4.L;
                            if (map != null) {
                                A = r19;
                            } else {
                                A = r19;
                            }
                            if (A != 0) {
                                arrayList3.add(A);
                            }
                        }
                    } else {
                        map = cVar4.L;
                        if (map != null || (bVar3 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map.get(RxWidgetType.FAVOURITE_DLS_CHICLET)) == null) {
                            A = r19;
                        } else {
                            A = bVar3.a(restaurantEntity2, i17, cVar4.a());
                        }
                        if (A != 0) {
                            arrayList3.add(A);
                        }
                    }
                    highPriorityMetaData2 = highPriorityMetaData4;
                    z = false;
                    it4 = it5;
                    highPriorityMetaData4 = highPriorityMetaData2;
                    i17 = i19;
                    z3 = z;
                    obj6 = obj;
                    str14 = str;
                    widgetType3 = widgetType3;
                    th2 = null;
                    break;
                case 4:
                    widgetType3 = widgetType3;
                    Map map7 = cVar4.L;
                    ?? A5 = (map7 == null || (bVar5 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map7.get(RxWidgetType.FAVOURITE_TYPE_TRENDING)) == null) ? r19 : bVar5.a(restaurantEntity2, i17, cVar4.a());
                    if (A5 != 0) {
                        arrayList3.add(A5);
                    }
                    highPriorityMetaData2 = highPriorityMetaData4;
                    z = false;
                    it4 = it5;
                    highPriorityMetaData4 = highPriorityMetaData2;
                    i17 = i19;
                    z3 = z;
                    obj6 = obj;
                    str14 = str;
                    widgetType3 = widgetType3;
                    th2 = null;
                    break;
                case 5:
                    widgetType3 = widgetType3;
                    Map map8 = cVar4.L;
                    ?? A6 = (map8 == null || (bVar6 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map8.get(RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS)) == null) ? r19 : bVar6.a(restaurantEntity2, i17, cVar4.a());
                    if (A6 != 0) {
                        arrayList3.add(A6);
                    }
                    highPriorityMetaData2 = highPriorityMetaData4;
                    z = false;
                    it4 = it5;
                    highPriorityMetaData4 = highPriorityMetaData2;
                    i17 = i19;
                    z3 = z;
                    obj6 = obj;
                    str14 = str;
                    widgetType3 = widgetType3;
                    th2 = null;
                    break;
                case 6:
                    widgetType3 = widgetType3;
                    Map map9 = cVar4.L;
                    ?? A7 = (map9 == null || (bVar7 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map9.get(RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER)) == null) ? r19 : bVar7.a(restaurantEntity2, i17, cVar4.a());
                    if (A7 != 0) {
                        arrayList3.add(A7);
                    }
                    highPriorityMetaData2 = highPriorityMetaData4;
                    z = false;
                    it4 = it5;
                    highPriorityMetaData4 = highPriorityMetaData2;
                    i17 = i19;
                    z3 = z;
                    obj6 = obj;
                    str14 = str;
                    widgetType3 = widgetType3;
                    th2 = null;
                    break;
                case 7:
                    widgetType3 = widgetType3;
                    AnalyticsData analyticsData4 = restaurantEntity2.getAnalyticsData();
                    LinkedHashMap linkedHashMap4 = (analyticsData4 == null || (extraData = analyticsData4.getExtraData()) == null) ? new LinkedHashMap() : new LinkedHashMap(extraData);
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar9 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    RequestContextMetadata contextMetadata2 = restaurantEntity2.getContextMetadata();
                    if (contextMetadata2 == null || (requestId2 = contextMetadata2.getRequestId()) == null) {
                        requestId2 = str4;
                    }
                    Restaurant data3 = restaurantEntity2.getData();
                    data3.getClass();
                    String strL = x0.l(str, String.valueOf(h0.T(data3) || data3.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a());
                    Restaurant data4 = restaurantEntity2.getData();
                    aVar9.getClass();
                    HashMap mapJ = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId2, cVar4.f72967j, strL, data4);
                    if (map4 != null) {
                        linkedHashMap4.putAll(map4);
                    }
                    linkedHashMap4.putAll(mapJ);
                    AnalyticsData analyticsData5 = restaurantEntity2.getAnalyticsData();
                    if (analyticsData5 == null) {
                        analyticsData5 = new AnalyticsData(cVar4.f72965h, null, null, null, null, null, null, null, 254, null);
                    }
                    analyticsData5.setExtraData(linkedHashMap4);
                    restaurantEntity2.setAnalyticsData(analyticsData5);
                    Map map10 = cVar4.L;
                    ?? A8 = (map10 == null || (bVar8 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map10.get(RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING)) == null) ? r19 : bVar8.a(restaurantEntity2, i17, cVar4.a());
                    if (A8 != 0) {
                        arrayList3.add(A8);
                    }
                    highPriorityMetaData2 = highPriorityMetaData4;
                    z = false;
                    it4 = it5;
                    highPriorityMetaData4 = highPriorityMetaData2;
                    i17 = i19;
                    z3 = z;
                    obj6 = obj;
                    str14 = str;
                    widgetType3 = widgetType3;
                    th2 = null;
                    break;
                default:
                    if (widgetType3 == WidgetType.WIDGET_TYPE_ALL_GOURMET) {
                        HashMap map11 = new HashMap();
                        map11.put("widgetId", cVar4.f72960c);
                        map11.put("widgetType", widgetType3.name());
                        in.swiggy.android.analytics.newrelic.b bVar24 = cVar4.I;
                        if (bVar24 == null) {
                            Intrinsics.l("newRelicPerformanceUtils");
                            throw r19;
                        }
                        bVar24.a("deprecated_gourmet_widget_found", map11);
                    }
                    FavouriteItemStyle favouriteItemStyle5 = bVar20.getFavouriteItemStyle();
                    if (favouriteItemStyle5 != null && favouriteItemStyle5.getAdaptive()) {
                        IFeatureFlags iFeatureFlags2 = cVar4.F;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlags");
                            throw r19;
                        }
                        z = z3;
                        if (com.facebook.appevents.j.O(iFeatureFlags2.getValue("show_adaptive_tile"), z)) {
                            Map map12 = cVar4.L;
                            ?? A9 = (map12 == null || (bVar10 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map12.get(RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET)) == null) ? r19 : bVar10.a(restaurantEntity2, i17, cVar4.a());
                            if (A9 != 0) {
                                arrayList3.add(A9);
                            }
                            widgetType3 = widgetType3;
                            highPriorityMetaData2 = highPriorityMetaData4;
                        }
                        it4 = it5;
                        highPriorityMetaData4 = highPriorityMetaData2;
                        i17 = i19;
                        z3 = z;
                        obj6 = obj;
                        str14 = str;
                        widgetType3 = widgetType3;
                        th2 = null;
                        break;
                    }
                    if (highPriorityMetaData4 != null) {
                        RequestContextMetadata contextMetadata3 = restaurantEntity2.getContextMetadata();
                        ?? requestId3 = contextMetadata3 != null ? contextMetadata3.getRequestId() : r19;
                        if (requestId3 == 0) {
                            requestId3 = "";
                        }
                        RequestContextMetadata contextMetadata4 = restaurantEntity2.getContextMetadata();
                        ?? requestSource2 = contextMetadata4 != null ? contextMetadata4.getRequestSource() : r19;
                        RequestContextMetadata contextMetadata5 = restaurantEntity2.getContextMetadata();
                        if (contextMetadata5 == null || (linkedHashMap3 = contextMetadata5.getMetaData()) == null) {
                            linkedHashMap3 = new LinkedHashMap<>();
                        }
                        restaurantEntity2.setContextMetadata(new RequestContextMetadata(requestId3, requestSource2, linkedHashMap3, highPriorityMetaData4));
                    }
                    Map map13 = cVar4.L;
                    if (map13 == null || (bVar9 = (in.swiggy.android.widget.grid.rxcards.items.favourite.b) map13.get(RxWidgetType.FAVOURITE_ITEM)) == null) {
                        A2 = r19;
                    } else {
                        in.swiggy.android.widget.grid.rxcards.items.favourite.a aVarA = cVar4.a();
                        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar25 = aVarA.f72997a;
                        int i21 = aVarA.f72999d;
                        String str18 = aVarA.f73000e;
                        Integer num7 = aVarA.f73001f;
                        Integer num8 = aVarA.f73002g;
                        String str19 = aVarA.f73003h;
                        c cVar5 = aVarA.f73004i;
                        d dVar3 = aVarA.f73005j;
                        boolean z6 = aVarA.f73006k;
                        String str20 = aVarA.f73007l;
                        int i22 = aVarA.f73008m;
                        int i23 = aVarA.n;
                        String str21 = aVarA.o;
                        bVar25.getClass();
                        str18.getClass();
                        str20.getClass();
                        str21.getClass();
                        A2 = bVar9.a(restaurantEntity2, i17, new in.swiggy.android.widget.grid.rxcards.items.favourite.a(bVar25, true, false, i21, str18, num7, num8, str19, cVar5, dVar3, z6, str20, i22, i23, str21, null, "", function0));
                    }
                    if (A2 != 0) {
                        arrayList3.add(A2);
                    }
                    highPriorityMetaData2 = highPriorityMetaData4;
                    z = false;
                    it4 = it5;
                    highPriorityMetaData4 = highPriorityMetaData2;
                    i17 = i19;
                    z3 = z;
                    obj6 = obj;
                    str14 = str;
                    widgetType3 = widgetType3;
                    th2 = null;
                    break;
            }
        }
    }
}

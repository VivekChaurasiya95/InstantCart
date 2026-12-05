package in.swiggy.android.widget.item.meals;

import android.content.SharedPreferences;
import android.graphics.RectF;
import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.instamart_tooltip_kit.FinalPriceTooltipConfig;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74518a;
    public final dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f74519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.dishkit.interfaces.a f74520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.dynamicwidget.common.theme.d f74521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.dish.impl.a f74522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f74523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f74524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IFeatureFlags f74525i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SharedPreferences f74526j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c0 f74527k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.c f74528l;

    public d(in.swiggy.android.analytics.interfaces.a aVar, dagger.b bVar, io.reactivex.internal.disposables.a aVar2) {
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        this.f74518a = aVar;
        this.b = bVar;
        this.f74519c = aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:31:0x0100  */
    /* JADX WARN: Code duplicated, block: B:33:0x011e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0125  */
    /* JADX WARN: Code duplicated, block: B:38:0x015a  */
    /* JADX WARN: Code duplicated, block: B:41:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:43:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:45:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:47:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x020d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0269  */
    /* JADX WARN: Code duplicated, block: B:62:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x027b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0263 A[SYNTHETIC] */
    public final c a(MealEntity mealEntity, f fVar) {
        String strC;
        String str;
        MapBuilder mapBuilder;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        in.swiggy.android.widget.dish.compose.factory.j jVar;
        in.swiggy.android.cartkit.interfaces.a aVar;
        IFeatureFlags iFeatureFlags;
        boolean zS;
        List listJ;
        List list;
        in.swiggy.android.dynamicwidget.common.theme.d dVar;
        String context;
        in.swiggy.android.mxn.feature.dynamicwidget.e eVar;
        Ref$ObjectRef ref$ObjectRef;
        String screenName;
        IFeatureFlags iFeatureFlags2;
        SharedPreferences sharedPreferences;
        c0 c0Var;
        boolean zG;
        IFeatureFlags iFeatureFlags3;
        k kVar;
        j jVar2;
        String value;
        ArrayList arrayList;
        Iterator<T> it;
        String str2;
        Map<String, String> extraData;
        mealEntity.getClass();
        DynamicWidgetConfig dynamicWidgetConfig = mealEntity.getDynamicWidgetConfig();
        if (dynamicWidgetConfig == null) {
            return null;
        }
        String str3 = fVar.f74533e;
        String strA = in.swiggy.android.widget.instamart.item.kit.marker.c.A(mealEntity.getRestaurant().getData().mId, mealEntity.getId());
        String str4 = fVar.u;
        if (StringsKt.T(str4)) {
            AnalyticsData analyticsData3 = mealEntity.getAnalyticsData();
            if (analyticsData3 != null) {
                strC = analyticsData3.getContext();
            } else {
                str = null;
            }
            mapBuilder = new MapBuilder();
            analyticsData = mealEntity.getAnalyticsData();
            if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                mapBuilder.putAll(extraData);
            }
            mapBuilder.putAll(fVar.w);
            analyticsData2 = new AnalyticsData(str3, strA, str, "impression-meal-item", "click-meal-item", null, null, mapBuilder.b(), 96, null);
            jVar = new in.swiggy.android.widget.dish.compose.factory.j(8, this, analyticsData2, fVar);
            aVar = fVar.t;
            iFeatureFlags = this.f74525i;
            if (iFeatureFlags != null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            zS = in.swiggy.android.widget.instamart.item.kit.marker.c.s(iFeatureFlags);
            if (aVar != null) {
                listJ = a0.j(new b(mealEntity, aVar, this.f74519c, true, jVar, zS), new b(mealEntity, aVar, this.f74519c, false, jVar, zS));
            } else {
                listJ = EmptyList.f87280a;
            }
            list = listJ;
            dVar = this.f74521e;
            if (dVar != null) {
                Intrinsics.l("dynamicWidgetThemeResolver");
                throw null;
            }
            in.swiggy.android.dynamicwidget.common.theme.b bVarB = dVar.b(fVar.f74530a);
            r rVar = bVarB.f47581a;
            SystemTheme systemTheme = bVarB.b;
            DynamicCreativeConfig dynamicCreativeConfig = new DynamicCreativeConfig(dynamicWidgetConfig, fVar.s, analyticsData2, false, null, false, null, null, 248, null);
            int i2 = fVar.b;
            int i3 = fVar.f74531c;
            String str5 = fVar.f74532d;
            String str6 = fVar.f74533e;
            kotlin.jvm.functions.d dVar2 = fVar.f74534f;
            context = analyticsData2.getContext();
            if (context == null) {
                context = fVar.f74535g;
            }
            eVar = new in.swiggy.android.mxn.feature.dynamicwidget.e(dynamicCreativeConfig, i2, i3, str5, str6, this.f74518a, dVar2, context, fVar.f74536h, fVar.f74537i, fVar.f74538j, fVar.f74539k, fVar.f74540l, fVar.f74541m, fVar.n, fVar.o, fVar.p, fVar.q, fVar.r, list, z.c(new g(mealEntity, new in.swiggy.android.widget.entity.masthead.compose.i(3, this, analyticsData2), new in.swiggy.android.widget.animated.carousel.compose.factory.a(12, analyticsData2, this), new in.swiggy.android.widget.instamart.item.component.reels.b(jVar, 1))), null, null, rVar, systemTheme, 53478400);
            this.b.injectMembers(eVar);
            eVar.init();
            ref$ObjectRef = new Ref$ObjectRef();
            screenName = analyticsData2.getScreenName();
            iFeatureFlags2 = this.f74525i;
            if (iFeatureFlags2 != null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            sharedPreferences = this.f74526j;
            if (sharedPreferences != null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            c0Var = this.f74527k;
            if (c0Var != null) {
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            }
            zG = c0Var.g();
            iFeatureFlags3 = this.f74525i;
            if (iFeatureFlags3 != null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            kVar = this.f74523g;
            if (kVar != null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            jVar2 = this.f74524h;
            if (jVar2 != null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            float fS = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_254dp);
            float fS2 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_110dp);
            value = iFeatureFlags3.getValue("android_final_price_asset_url");
            if (value == null) {
                value = "/AIP/Tooltip_AIP2.png";
            }
            int i4 = (int) fS;
            int i5 = (int) fS2;
            in.swiggy.android.instamart_tooltip_kit.k kVar2 = new in.swiggy.android.instamart_tooltip_kit.k(screenName, iFeatureFlags2, sharedPreferences, new FinalPriceTooltipConfig(fS, fS2, j.b(jVar2, false, Integer.valueOf(i4), Integer.valueOf(i5), false, false, 505).b(i5, i4, value), true, new RectF(), null, null, null, null, null, null), new in.swiggy.android.widget.animated.carousel.compose.factory.a(13, this, ref$ObjectRef), zG);
            ref$ObjectRef.f87429a = kVar2;
            List<MenuItemV2Entity> dishes = mealEntity.getDishes();
            arrayList = new ArrayList();
            it = dishes.iterator();
            while (it.hasNext()) {
                str2 = ((MenuItemV2Entity) it.next()).getData().getMenuItem().mId;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            return new c(eVar, arrayList, list, new MealItemViewModelFactory$create$2(1, kVar2, in.swiggy.android.instamart_tooltip_kit.k.class, "onDynamicWidgetEvent", "onDynamicWidgetEvent(Lcom/swiggy/android/dw/renderer/view/utils/analytics/DynamicWidgetEvent;)V", 0), kVar2);
        }
        in.swiggy.android.commons.utils.gson.c cVarC = in.swiggy.android.tejas.commons.utils.a.c();
        Pair pair = new Pair("collection_id", str4);
        Pair pair2 = new Pair("category_name", fVar.v);
        List<MenuItemV2Entity> dishes2 = mealEntity.getDishes();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = dishes2.iterator();
        while (it2.hasNext()) {
            String str7 = ((MenuItemV2Entity) it2.next()).getData().getMenuItem().mId;
            Long lS0 = str7 != null ? StringsKt.s0(10, str7) : null;
            if (lS0 != null) {
                arrayList2.add(lS0);
            }
        }
        strC = cVarC.c(p0.g(pair, pair2, new Pair("constituent_items", arrayList2), new Pair("base_price", Float.valueOf(mealEntity.getPrice() / 100.0f)), new Pair("final_price", Float.valueOf(mealEntity.getFinalPrice() / 100.0f))));
        str = strC;
        mapBuilder = new MapBuilder();
        analyticsData = mealEntity.getAnalyticsData();
        if (analyticsData != null) {
            mapBuilder.putAll(extraData);
        }
        mapBuilder.putAll(fVar.w);
        analyticsData2 = new AnalyticsData(str3, strA, str, "impression-meal-item", "click-meal-item", null, null, mapBuilder.b(), 96, null);
        jVar = new in.swiggy.android.widget.dish.compose.factory.j(8, this, analyticsData2, fVar);
        aVar = fVar.t;
        iFeatureFlags = this.f74525i;
        if (iFeatureFlags != null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        zS = in.swiggy.android.widget.instamart.item.kit.marker.c.s(iFeatureFlags);
        if (aVar != null) {
            listJ = a0.j(new b(mealEntity, aVar, this.f74519c, true, jVar, zS), new b(mealEntity, aVar, this.f74519c, false, jVar, zS));
        } else {
            listJ = EmptyList.f87280a;
        }
        list = listJ;
        dVar = this.f74521e;
        if (dVar != null) {
            Intrinsics.l("dynamicWidgetThemeResolver");
            throw null;
        }
        in.swiggy.android.dynamicwidget.common.theme.b bVarB2 = dVar.b(fVar.f74530a);
        r rVar2 = bVarB2.f47581a;
        SystemTheme systemTheme2 = bVarB2.b;
        DynamicCreativeConfig dynamicCreativeConfig2 = new DynamicCreativeConfig(dynamicWidgetConfig, fVar.s, analyticsData2, false, null, false, null, null, 248, null);
        int i6 = fVar.b;
        int i7 = fVar.f74531c;
        String str8 = fVar.f74532d;
        String str9 = fVar.f74533e;
        kotlin.jvm.functions.d dVar3 = fVar.f74534f;
        context = analyticsData2.getContext();
        if (context == null) {
            context = fVar.f74535g;
        }
        eVar = new in.swiggy.android.mxn.feature.dynamicwidget.e(dynamicCreativeConfig2, i6, i7, str8, str9, this.f74518a, dVar3, context, fVar.f74536h, fVar.f74537i, fVar.f74538j, fVar.f74539k, fVar.f74540l, fVar.f74541m, fVar.n, fVar.o, fVar.p, fVar.q, fVar.r, list, z.c(new g(mealEntity, new in.swiggy.android.widget.entity.masthead.compose.i(3, this, analyticsData2), new in.swiggy.android.widget.animated.carousel.compose.factory.a(12, analyticsData2, this), new in.swiggy.android.widget.instamart.item.component.reels.b(jVar, 1))), null, null, rVar2, systemTheme2, 53478400);
        this.b.injectMembers(eVar);
        eVar.init();
        ref$ObjectRef = new Ref$ObjectRef();
        screenName = analyticsData2.getScreenName();
        iFeatureFlags2 = this.f74525i;
        if (iFeatureFlags2 != null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        sharedPreferences = this.f74526j;
        if (sharedPreferences != null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        c0Var = this.f74527k;
        if (c0Var != null) {
            Intrinsics.l("swiggyDataSourceHandler");
            throw null;
        }
        zG = c0Var.g();
        iFeatureFlags3 = this.f74525i;
        if (iFeatureFlags3 != null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        kVar = this.f74523g;
        if (kVar != null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        jVar2 = this.f74524h;
        if (jVar2 != null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        float fS3 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_254dp);
        float fS4 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_110dp);
        value = iFeatureFlags3.getValue("android_final_price_asset_url");
        if (value == null) {
            value = "/AIP/Tooltip_AIP2.png";
        }
        int i8 = (int) fS3;
        int i9 = (int) fS4;
        in.swiggy.android.instamart_tooltip_kit.k kVar3 = new in.swiggy.android.instamart_tooltip_kit.k(screenName, iFeatureFlags2, sharedPreferences, new FinalPriceTooltipConfig(fS3, fS4, j.b(jVar2, false, Integer.valueOf(i8), Integer.valueOf(i9), false, false, 505).b(i9, i8, value), true, new RectF(), null, null, null, null, null, null), new in.swiggy.android.widget.animated.carousel.compose.factory.a(13, this, ref$ObjectRef), zG);
        ref$ObjectRef.f87429a = kVar3;
        List<MenuItemV2Entity> dishes3 = mealEntity.getDishes();
        arrayList = new ArrayList();
        it = dishes3.iterator();
        while (it.hasNext()) {
            str2 = ((MenuItemV2Entity) it.next()).getData().getMenuItem().mId;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        return new c(eVar, arrayList, list, new MealItemViewModelFactory$create$2(1, kVar3, in.swiggy.android.instamart_tooltip_kit.k.class, "onDynamicWidgetEvent", "onDynamicWidgetEvent(Lcom/swiggy/android/dw/renderer/view/utils/analytics/DynamicWidgetEvent;)V", 0), kVar3);
    }
}

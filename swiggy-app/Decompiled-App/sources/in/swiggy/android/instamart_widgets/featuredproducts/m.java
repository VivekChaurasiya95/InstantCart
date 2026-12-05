package in.swiggy.android.instamart_widgets.featuredproducts;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.im.featuredproducts.data.FeaturedProductsEntity;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.theme.d f54570a;
    public final dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a f54571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f54572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.gridsectionfactory.view.a f54573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f54574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f54575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f54576h;

    public m(in.swiggy.android.dynamicwidget.common.theme.d dVar, dagger.b bVar, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.gridsectionfactory.view.a aVar2, dagger.a aVar3, dagger.a aVar4, SharedPreferences sharedPreferences) {
        bVar.getClass();
        aVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        sharedPreferences.getClass();
        this.f54570a = dVar;
        this.b = bVar;
        this.f54571c = aVar;
        this.f54572d = kVar;
        this.f54573e = aVar2;
        this.f54574f = aVar3;
        this.f54575g = aVar4;
        this.f54576h = sharedPreferences;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x014a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0280  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b0  */
    public final l a(FeaturedProductsEntity featuredProductsEntity, BusinessLine businessLine, String str, in.swiggy.android.mvvm.services.k kVar, AnalyticsData analyticsData, Function0 function0, HashMap map, HashMap map2, IFeatureFlags iFeatureFlags, int i2, ThemeType themeType) {
        LinkedHashMap linkedHashMap;
        l lVar;
        Object failure;
        ItemWidgetType itemWidgetType;
        int iIntValue;
        Integer numValueOf;
        int iIntValue2;
        featuredProductsEntity.getClass();
        businessLine.getClass();
        str.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        themeType.getClass();
        Object obj = this.f54574f.get();
        obj.getClass();
        SharedPreferences sharedPreferences = this.f54576h;
        sharedPreferences.getClass();
        in.swiggy.android.imCart.listeners.j jVar = new in.swiggy.android.imCart.listeners.j((y) obj, this.f54572d, sharedPreferences);
        List items = featuredProductsEntity.getData().getItems();
        if (items == null) {
            items = EmptyList.f87280a;
        }
        in.swiggy.android.tejas.im.featuredproducts.d dVar = new in.swiggy.android.tejas.im.featuredproducts.d(items, featuredProductsEntity.getData().getHeader(), featuredProductsEntity.getData().getText(), featuredProductsEntity.getData().getSubText(), featuredProductsEntity.getData().getStyling(), featuredProductsEntity.getData().getHighlights(), featuredProductsEntity.getData().getCta(), featuredProductsEntity.getData().getLoaderText());
        in.swiggy.address.v5.ui.common.b bVar = new in.swiggy.address.v5.ui.common.b(7, function0, this, map);
        if (analyticsData != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData != null) {
                linkedHashMap2.putAll(extraData);
            }
            linkedHashMap = linkedHashMap2;
        } else {
            linkedHashMap = null;
        }
        if (featuredProductsEntity.getDwLeftConfig() != null) {
            in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.f54571c.b;
            lVar = new h(this.f54570a.b(themeType), dVar, jVar, bVar, linkedHashMap, analyticsData, map, str, i2, featuredProductsEntity.getWidgetId(), this.f54571c, function0, GridItemOrdering.COLUMN_WISE, map2, this.f54575g, this.f54573e, iFeatureFlags, featuredProductsEntity.getDwLeftConfig());
        } else {
            lVar = new l(dVar, jVar, bVar, linkedHashMap, analyticsData, map, str, i2, featuredProductsEntity.getWidgetId(), this.f54571c, function0, GridItemOrdering.COLUMN_WISE, map2, this.f54575g, this.f54573e, iFeatureFlags);
        }
        this.b.injectMembers(lVar);
        Integer num = lVar.y;
        if (num != null && num.intValue() == 0) {
            lVar.y = Integer.valueOf(lVar.f54564h);
        }
        lVar.z.f(0);
        lVar.M = false;
        lVar.P = 0;
        lVar.F = false;
        ArrayList arrayList = lVar.J;
        arrayList.clear();
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar2 = lVar.f54566j;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = aVar2.b;
        in.swiggy.android.mvvm.services.k kVar2 = aVar3.f74130h;
        in.swiggy.android.tejas.im.featuredproducts.d dVar2 = lVar.f54558a;
        String strB = dVar2.c().b();
        if (strB != null) {
            try {
                kotlin.k kVar3 = Result.b;
                failure = ItemWidgetType.valueOf(strB);
            } catch (Throwable th) {
                kotlin.k kVar4 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            itemWidgetType = (ItemWidgetType) failure;
            if (itemWidgetType == null) {
                itemWidgetType = ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3;
            }
        } else {
            itemWidgetType = ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3;
        }
        lVar.R = itemWidgetType;
        lVar.T = new in.swiggy.android.commonsui.rv.d(16.0f, 16.0f, lVar.n() ? 8.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iQ = kVar2.q();
        int iN = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        int iN2 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_24dp);
        int i3 = iN * 3;
        if (lVar.n()) {
            i3 += iN2;
        }
        int i4 = (iQ - i3) / 3;
        if (i4 < 0) {
            i4 = 0;
        }
        Integer numValueOf2 = Integer.valueOf(i4);
        if (i4 <= 0) {
            numValueOf2 = null;
        }
        int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_94dp);
        in.swiggy.android.composer.feature.calendar.a aVar4 = new in.swiggy.android.composer.feature.calendar.a(lVar, lVar.f54559c, com.google.android.play.core.appupdate.b.Q(180.0f, ((in.swiggy.android.commons.utils.contextservice.b) aVar3.b).f31949a));
        ItemWidgetType itemWidgetType2 = lVar.R;
        dVar2.getItems().size();
        lVar.I = new f0(lVar.f54560d, itemWidgetType2, iIntValue3, 0, lVar.f54564h, lVar.f54563g, lVar.f54565i, aVar4, null, lVar.b, 1, 20, lVar.f54568l, lVar.f54567k, lVar.f54569m, aVar3, iIntValue3 > 0);
        int i5 = 0;
        for (Object obj2 : dVar2.getItems()) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                a0.p();
                throw null;
            }
            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj2;
            f0 f0Var = lVar.I;
            if (f0Var == null) {
                Intrinsics.l("genericInstamartItemViewModelFactory");
                throw null;
            }
            arrayList.add(f0Var.j(i5, lVar.Q, BusinessLine.Instamart, iMProductWithAnalytics, null));
            i5 = i6;
        }
        in.swiggy.android.commons.utils.contextservice.c cVar = aVar2.b.b;
        int iQ2 = com.google.android.play.core.appupdate.b.Q(15.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        int iQ3 = com.google.android.play.core.appupdate.b.Q(250.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.widget.commons.d) it.next();
            in.swiggy.android.widget.instamart.item.kit.c cVar2 = aVar5 instanceof in.swiggy.android.widget.instamart.item.kit.c ? (in.swiggy.android.widget.instamart.item.kit.c) aVar5 : null;
            if (cVar2 != null) {
                int iB = cVar2.b();
                Integer numValueOf3 = Integer.valueOf(iB);
                if (iB <= 0) {
                    numValueOf3 = null;
                }
                if (numValueOf3 != null) {
                    iIntValue = numValueOf3.intValue();
                } else {
                    iIntValue = 0;
                }
            } else {
                iIntValue = 0;
            }
            numValueOf = Integer.valueOf(iIntValue);
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar6 = (in.swiggy.android.widget.commons.d) it.next();
                in.swiggy.android.widget.instamart.item.kit.c cVar3 = aVar6 instanceof in.swiggy.android.widget.instamart.item.kit.c ? (in.swiggy.android.widget.instamart.item.kit.c) aVar6 : null;
                if (cVar3 != null) {
                    int iB2 = cVar3.b();
                    Integer numValueOf4 = Integer.valueOf(iB2);
                    if (iB2 <= 0) {
                        numValueOf4 = null;
                    }
                    if (numValueOf4 != null) {
                        iIntValue2 = numValueOf4.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                } else {
                    iIntValue2 = 0;
                }
                Integer numValueOf5 = Integer.valueOf(iIntValue2);
                if (numValueOf.compareTo(numValueOf5) < 0) {
                    numValueOf = numValueOf5;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue4 = numValueOf != null ? numValueOf.intValue() : 0;
        lVar.H.f(iIntValue4);
        lVar.G.f(Math.max(iQ3, (iQ2 * 2) + iIntValue4));
        lVar.q();
        lVar.K = new in.swiggy.android.listingkit.rv.b(arrayList);
        lVar.L.f(true);
        if (!(lVar instanceof h)) {
            Iterator it2 = lVar.b().iterator();
            while (it2.hasNext()) {
                ((i) it2.next()).init();
            }
        }
        lVar.r();
        lVar.y(lVar.P);
        return lVar;
    }
}

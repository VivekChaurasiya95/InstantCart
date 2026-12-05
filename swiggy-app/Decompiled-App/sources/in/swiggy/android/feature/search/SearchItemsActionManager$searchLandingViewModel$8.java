package in.swiggy.android.feature.search;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchLandingViewModel$8 extends FunctionReferenceImpl implements Function1<List<? extends in.swiggy.android.searchlandingkit.model.a>, in.swiggy.android.mvvm.base.a> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        in.swiggy.android.feature.search.presearchquery.d dVar;
        List list = (List) obj;
        list.getClass();
        e0 e0Var = (e0) this.receiver;
        boolean z = e0Var.f50242j;
        int i2 = in.swiggy.android.searchutils.b.b[e0Var.f50236d.ordinal()];
        if (i2 == 1) {
            str = "DO-presearch";
        } else if (i2 == 2) {
            str = "DO-Event-presearch";
        } else if (i2 == 3) {
            str = "store-menu-pre-search-instamart";
        } else if (i2 != 4) {
            str = i2 != 5 ? "presearch" : "presearch-gifting";
        } else {
            str = "irctc_food_screen";
        }
        String str2 = str;
        if (e0Var.i2) {
            String value = ((IFeatureFlags) e0Var.m().get()).getValue("im_recent_searches_title");
            if (value == null) {
                value = "YOUR PAST SEARCHES";
            }
            in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = new in.swiggy.android.tejas.feature.listing.presearchquery.model.b(new in.swiggy.android.tejas.feature.listing.presearchquery.model.a("search_recent", value, PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES, 10, 3, EmptyList.f87280a, null, null, false, null, null, null, 0, 8128), "null");
            in.swiggy.android.listingkit.interfaces.k kVar = e0Var.p;
            Object obj2 = e0Var.h().get();
            obj2.getClass();
            in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj2;
            in.swiggy.android.mvvm.services.k kVarH = e0Var.H();
            Object obj3 = e0Var.t().get();
            obj3.getClass();
            in.swiggy.android.mvvm.e eVar = (in.swiggy.android.mvvm.e) obj3;
            dagger.a aVar = e0Var.c0;
            if (aVar == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            Object obj4 = aVar.get();
            obj4.getClass();
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj4;
            BusinessLine businessLine = BusinessLine.Food;
            ThemeType themeType = e0Var.t;
            Object obj5 = e0Var.m().get();
            obj5.getClass();
            IFeatureFlags iFeatureFlags = (IFeatureFlags) obj5;
            Object obj6 = e0Var.j().get();
            obj6.getClass();
            in.swiggy.android.feature.search.presearchquery.a aVar2 = new in.swiggy.android.feature.search.presearchquery.a((in.swiggy.android.analytics.interfaces.a) obj6, iFeatureFlags, cVar, businessLine, bVar2, themeType, kVar, eVar, kVarH, null, bVar, str2, new y(e0Var, 23));
            aVar2.a4(list, e0Var.y1, !z, e0Var.L().L, null);
            aVar2.w.f(false);
            ((in.swiggy.android.mvvm.e) e0Var.t().get()).f57536a.getClass();
            return aVar2;
        }
        Object obj7 = e0Var.m().get();
        obj7.getClass();
        in.swiggy.android.searchlandingkit.model.d dVarH = com.google.android.gms.ads.y.H((IFeatureFlags) obj7);
        String value2 = ((IFeatureFlags) e0Var.m().get()).getValue("recent_searches_title");
        if (value2 == null) {
            value2 = "RECENTLY SEARCHED RESTAURANTS";
        }
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar3 = new in.swiggy.android.tejas.feature.listing.presearchquery.model.b(new in.swiggy.android.tejas.feature.listing.presearchquery.model.a("search_recent", value2, PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES, dVarH.b, 3, EmptyList.f87280a, null, null, false, null, null, null, 0, 8128), "null");
        if (e0Var.s == BusinessLine.Food && com.facebook.appevents.j.O(((IFeatureFlags) e0Var.m().get()).getValue("xp_food_ai_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            in.swiggy.android.listingkit.interfaces.k kVar2 = e0Var.p;
            Object obj8 = e0Var.h().get();
            obj8.getClass();
            in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) obj8;
            Object obj9 = e0Var.t().get();
            obj9.getClass();
            in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) obj9;
            dagger.a aVar3 = e0Var.c0;
            if (aVar3 == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            Object obj10 = aVar3.get();
            obj10.getClass();
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar4 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj10;
            BusinessLine businessLine2 = e0Var.s;
            in.swiggy.android.mvvm.services.k kVarH2 = e0Var.H();
            ThemeType themeType2 = e0Var.t;
            Object obj11 = e0Var.m().get();
            obj11.getClass();
            IFeatureFlags iFeatureFlags2 = (IFeatureFlags) obj11;
            Object obj12 = e0Var.j().get();
            obj12.getClass();
            dVar = new in.swiggy.android.feature.search.presearchquery.j(bVar3, kVar2, true, cVar2, eVar2, bVar4, str2, businessLine2, kVarH2, null, themeType2, iFeatureFlags2, (in.swiggy.android.analytics.interfaces.a) obj12);
        } else {
            in.swiggy.android.listingkit.interfaces.k kVar3 = e0Var.p;
            Object obj13 = e0Var.h().get();
            obj13.getClass();
            in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) obj13;
            in.swiggy.android.mvvm.services.k kVarH3 = e0Var.H();
            Object obj14 = e0Var.t().get();
            obj14.getClass();
            in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) obj14;
            dagger.a aVar4 = e0Var.c0;
            if (aVar4 == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            Object obj15 = aVar4.get();
            obj15.getClass();
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar5 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj15;
            BusinessLine businessLine3 = e0Var.s;
            ThemeType themeType3 = e0Var.t;
            Object obj16 = e0Var.m().get();
            obj16.getClass();
            IFeatureFlags iFeatureFlags3 = (IFeatureFlags) obj16;
            Object obj17 = e0Var.j().get();
            obj17.getClass();
            dVar = new in.swiggy.android.feature.search.presearchquery.d(bVar3, kVar3, cVar3, kVarH3, eVar3, bVar5, str2, businessLine3, null, themeType3, iFeatureFlags3, (in.swiggy.android.analytics.interfaces.a) obj17, new y(e0Var, 24), 256);
        }
        String str3 = z ? e0Var.L().L : null;
        boolean z2 = !z;
        in.swiggy.android.feature.search.presearchquery.d dVar2 = dVar;
        dVar2.a4(list, e0Var.y1, z2, str3, null);
        dVar2.w.f(false);
        ((in.swiggy.android.mvvm.e) e0Var.t().get()).f57536a.getClass();
        return dVar2;
    }
}

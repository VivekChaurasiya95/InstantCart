package in.swiggy.android.feature.search;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$onNavigationCategoryClick$1 extends FunctionReferenceImpl implements Function2<in.swiggy.android.tejas.feature.listing.navigation.model.a, in.swiggy.android.tejas.feature.listing.navigation.model.a, Unit> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2, types: [in.swiggy.android.tejas.feature.listing.navigation.model.d] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ?? r33;
        ArrayList arrayList;
        ?? next;
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVarA;
        String requestId;
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj;
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar2 = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj2;
        aVar.getClass();
        aVar2.getClass();
        e0 e0Var = (e0) this.receiver;
        in.swiggy.android.searchresults.flashanimation.b bVar = e0Var.T2;
        in.swiggy.android.searchresults.categories.b bVar2 = e0Var.t2;
        ((in.swiggy.android.smart_filters.j) e0Var.X().get()).i();
        AnalyticsData analyticsDataCopyWithExtraParams = null;
        if (Intrinsics.e(aVar2.d(), MarketPlaces.INSTAMART.getMarketplace()) && com.facebook.appevents.j.O(((IFeatureFlags) e0Var.m().get()).getValue("navigate_to_im_srp_from_gs"), true)) {
            in.swiggy.android.listingkit.interfaces.k kVar = e0Var.p;
            String strL = e0Var.L().l();
            in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", "swiggy://stores/instamart/search?query=".concat(strL != null ? strL : ""), null, 4);
        } else {
            List list = bVar2.n;
            if (list != null) {
                List<in.swiggy.android.tejas.feature.listing.navigation.model.b> list2 = list;
                arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                for (in.swiggy.android.tejas.feature.listing.navigation.model.b bVar3 : list2) {
                    in.swiggy.android.tejas.feature.listing.navigation.model.a aVarA2 = in.swiggy.android.tejas.feature.listing.navigation.model.a.a(bVar3.a());
                    AnalyticsData analyticsData = bVar3.getAnalyticsData();
                    if (analyticsData != null) {
                        RequestContextMetadata contextMetadata = bVar3.getContextMetadata();
                        analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams((contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) ? "null" : requestId, bVar3.getWidgetId());
                    } else {
                        analyticsDataCopyWithExtraParams = analyticsDataCopyWithExtraParams;
                    }
                    arrayList.add(new in.swiggy.android.tejas.feature.listing.navigation.model.b(aVarA2, analyticsDataCopyWithExtraParams, "null"));
                    analyticsDataCopyWithExtraParams = analyticsDataCopyWithExtraParams;
                }
                r33 = analyticsDataCopyWithExtraParams;
            } else {
                r33 = 0;
                arrayList = null;
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((in.swiggy.android.tejas.feature.listing.navigation.model.b) it.next()).a().h(false);
                }
            }
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = r33;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.listing.navigation.model.b) next).a().g(), aVar2.g()));
                in.swiggy.android.tejas.feature.listing.navigation.model.b bVar4 = (in.swiggy.android.tejas.feature.listing.navigation.model.b) next;
                if (bVar4 != null && (aVarA = bVar4.a()) != null) {
                    aVarA.h(true);
                }
            }
            in.swiggy.android.searchresults.categories.b.i(bVar2, arrayList, false, 4);
            e0Var.A.d();
            o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(e0Var.q2);
            if (o0VarY != null) {
                String strG = aVar.g();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String upperCase = strG.toUpperCase(locale);
                upperCase.getClass();
                String strT4 = o0VarY.T4(upperCase);
                String strG2 = aVar2.g();
                Locale locale2 = Locale.getDefault();
                locale2.getClass();
                String upperCase2 = strG2.toUpperCase(locale2);
                upperCase2.getClass();
                String strT5 = o0VarY.T4(upperCase2);
                dagger.a aVar3 = e0Var.V1;
                if (aVar3 == null) {
                    Intrinsics.l("flashAnimationManager");
                    throw r33;
                }
                if (((in.swiggy.android.searchresults.flashanimation.a) aVar3.get()).a(strT4, strT5)) {
                    com.bumptech.glide.manager.a aVar4 = e0Var.X2;
                    aVar4.b = true;
                    ((SearchItemsActionManager$cartAnimationManager$1) ((Function2) aVar4.f15497c)).invoke(Boolean.FALSE, Boolean.TRUE);
                    bVar.c(strT5);
                } else {
                    bVar.b.f("");
                    bVar.b(false);
                }
                MarketPlace marketPlaceD = aVar2.d();
                if (marketPlaceD == null) {
                    marketPlaceD = MarketPlaces.FOOD.getMarketplace();
                }
                e0Var.v().b();
                if (Intrinsics.e(marketPlaceD, MarketPlaces.FOOD.getMarketplace())) {
                    e0Var.a0().e();
                } else {
                    e0Var.a0().o.f(false);
                }
                in.swiggy.android.searchcommons.tabs.n nVar = o0VarY.f64090l;
                marketPlaceD.getClass();
                o0VarY.R3();
                in.swiggy.android.searchpagecommons.o oVar = o0VarY.q;
                String str = o0VarY.F2;
                oVar.s = true;
                oVar.V.f(str);
                o0VarY.s4(strT4);
                o0VarY.N3 = strT4;
                in.swiggy.android.searchcommons.r rVarY4 = o0VarY.Y4(strT5);
                String strM4 = o0VarY.M4();
                if (rVarY4 != null) {
                    o0VarY.s3 = strT5;
                    nVar.a();
                    in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = rVarY4.f63520k;
                    o0VarY.P3 = dVar != null ? dVar.a() : r33;
                    o0VarY.r5(rVarY4, strT5, false);
                } else {
                    o0VarY.n.K0();
                    o0VarY.o.K0();
                    nVar.a();
                    o0VarY.r.f15496a = false;
                    o0.j5(o0VarY, o0VarY.F2, null, kotlin.collections.z.c(marketPlaceD), strM4, null, null, false, null, null, null, null, false, null, null, false, null, null, null, null, false, null, 67108842);
                }
            }
        }
        return Unit.f87273a;
    }
}

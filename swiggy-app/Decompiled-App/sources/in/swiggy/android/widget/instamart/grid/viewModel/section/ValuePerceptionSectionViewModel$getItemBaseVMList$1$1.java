package in.swiggy.android.widget.instamart.grid.viewModel.section;

import androidx.appcompat.widget.a1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ValuePerceptionSectionViewModel$getItemBaseVMList$1$1 extends FunctionReferenceImpl implements Function1<IMProductWithAnalytics, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayListX;
        PrebookInfo prebookInfo;
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
        iMProductWithAnalytics.getClass();
        o oVar = (o) this.receiver;
        oVar.getClass();
        Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
        boolean z = false;
        boolean showHalfCard = (variation == null || (prebookInfo = variation.getPrebookInfo()) == null) ? false : prebookInfo.getShowHalfCard();
        Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
        if (((Boolean) oVar.w.getF87262a()).booleanValue() && !showHalfCard) {
            z = true;
        }
        HashMap mapE = p0.e(pair, new Pair("INSTAMART_SHOW_MULTI_VARIANT_HC", Boolean.valueOf(z)));
        BusinessLine businessLine = BusinessLine.Instamart;
        AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        AnalyticsData analyticsData2 = iMProductWithAnalytics.getAnalyticsData();
        String screenName = analyticsData2 != null ? analyticsData2.getScreenName() : null;
        businessLine.getClass();
        if (extraData != null) {
            HashMap mapR = a1.r(extraData);
            if (screenName != null) {
                mapR.put("screenName", screenName);
            }
            arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayListX.add(mapR);
        } else {
            arrayListX = null;
        }
        Map map = oVar.f73731g;
        if (map != null) {
            mapE.putAll(map);
        }
        oVar.f73727c.invoke("OPEN_VARIANT_SELECTION", null, mapE, arrayListX);
        return Unit.f87273a;
    }
}

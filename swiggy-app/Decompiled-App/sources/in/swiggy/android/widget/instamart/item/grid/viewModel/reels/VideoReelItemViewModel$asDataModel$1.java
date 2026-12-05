package in.swiggy.android.widget.instamart.item.grid.viewModel.reels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class VideoReelItemViewModel$asDataModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList;
        d dVar = (d) this.receiver;
        dVar.f74308l.invoke();
        in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics.b bVar = (in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics.b) dVar.P.getF87262a();
        bVar.getClass();
        LinkedHashMap linkedHashMapB = bVar.b(EventType.CLICK);
        BusinessLine businessLine = BusinessLine.Instamart;
        Function0 function0 = dVar.r;
        ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
        AnalyticsData analyticsDataB = dVar.f74298a.b();
        String screenName = analyticsDataB != null ? analyticsDataB.getScreenName() : null;
        businessLine.getClass();
        if (linkedHashMapB != null) {
            HashMap map = new HashMap();
            map.putAll(linkedHashMapB);
            if (screenName != null) {
                map.put("screenName", screenName);
            }
            arrayList = new ArrayList();
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
            map.remove("storeId");
            arrayList.add(map);
        } else {
            arrayList = null;
        }
        CTA ctaC = dVar.f74298a.c();
        if (ctaC != null) {
            dVar.f74303g.invoke(ctaC.getType(), ctaC.getLink(), null, arrayList);
        }
        return Unit.f87273a;
    }
}

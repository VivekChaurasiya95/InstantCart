package in.swiggy.android.instamart_widgets.userpasswidget;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class UserPassWidgetViewModel$buildAddButtonDataModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InstamartProduct instamartProduct;
        String screenName;
        f fVar = (f) this.receiver;
        in.swiggy.android.tejas.im.userpass.a aVar = fVar.f54936d;
        Variation variation = fVar.u;
        if (variation != null && (instamartProduct = fVar.t) != null) {
            LinkedHashMap linkedHashMapV3 = (variation != null ? ((k) fVar.s.getF87262a()).W1(variation.getItemId(), variation.getSpinId(), ItemType.SPIN_COLLECTION_ITEM) : 0) == 0 ? fVar.V3(EventType.CLICK_ADD, variation.getStoreId()) : fVar.V3(EventType.CLICK_INCR, variation.getStoreId());
            if (variation.getPrice().getSalePrice() == null && fVar.S3().b == 0 && !aVar.o()) {
                BusinessLine businessLine = BusinessLine.Instamart;
                Function0 function0 = fVar.f54941i;
                ArrayList arrayList = null;
                ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
                AnalyticsData analyticsDataA = aVar.a();
                String screenName2 = analyticsDataA != null ? analyticsDataA.getScreenName() : null;
                businessLine.getClass();
                if (linkedHashMapV3 != null) {
                    HashMap map = new HashMap();
                    map.putAll(linkedHashMapV3);
                    if (screenName2 != null) {
                        map.put("screenName", screenName2);
                    }
                    arrayList = new ArrayList();
                    if (arrayList2 != null) {
                        arrayList.addAll(arrayList2);
                    }
                    n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
                    map.remove("storeId");
                    arrayList.add(map);
                }
                in.swiggy.android.listingkit.handlers.c cVar = fVar.q;
                if (cVar != null) {
                    AnalyticsData analyticsDataA2 = aVar.a();
                    if (analyticsDataA2 == null || (screenName = analyticsDataA2.getScreenName()) == null) {
                        screenName = "store-menu-subscription-order-instamart";
                    }
                    cVar.h2(screenName, arrayList, variation.getItemId(), new in.swiggy.android.feature.collection.compose.b(20, fVar, variation, instamartProduct));
                }
            } else {
                fVar.R3(variation, instamartProduct);
            }
        }
        return Unit.f87273a;
    }
}

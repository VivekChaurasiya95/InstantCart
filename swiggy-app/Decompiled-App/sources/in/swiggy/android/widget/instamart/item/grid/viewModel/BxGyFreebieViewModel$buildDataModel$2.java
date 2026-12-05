package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.listingkit.model.im.EventType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BxGyFreebieViewModel$buildDataModel$2 extends FunctionReferenceImpl implements Function1<View, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.dls.componentkit.tabs.b bVar;
        h hVar = (h) this.receiver;
        InstamartProduct instamartProduct = hVar.j2;
        in.swiggy.android.instamart.utils.e eVar = (in.swiggy.android.instamart.utils.e) hVar.y2.getF87262a();
        if (eVar == null || (bVar = (in.swiggy.dls.componentkit.tabs.b) eVar.f54190c.getF87262a()) == null || !bVar.a()) {
            String productId = instamartProduct.getProductId();
            ArrayList arrayListX = null;
            if (StringsKt.T(productId)) {
                productId = null;
            }
            if (productId != null) {
                HashMap mapE = kotlin.collections.p0.e(new Pair("INSTAMART_PRODUCT_ID", productId));
                String frontSpinId = hVar.x2.getFrontSpinId();
                if (frontSpinId != null) {
                    if (StringsKt.T(frontSpinId)) {
                        frontSpinId = null;
                    }
                    if (frontSpinId != null) {
                        mapE.put("INSTAMART_SPIN_ID", frontSpinId);
                    }
                }
                String parentProductId = instamartProduct.getParentProductId();
                if (parentProductId != null) {
                    if (StringsKt.T(parentProductId)) {
                        parentProductId = null;
                    }
                    if (parentProductId != null) {
                        mapE.put("INSTAMART_PARENT_PRODUCT_ID", parentProductId);
                    }
                }
                Map mapZ1 = hVar.z1(EventType.CLICK, null);
                BusinessLine businessLine = BusinessLine.Instamart;
                String str = hVar.w2;
                businessLine.getClass();
                if (mapZ1 != null) {
                    HashMap mapR = androidx.appcompat.widget.a1.r(mapZ1);
                    if (str != null) {
                        mapR.put("screenName", str);
                    }
                    arrayListX = in.swiggy.android.dagger.n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
                    mapR.remove("storeId");
                    arrayListX.add(mapR);
                }
                in.swiggy.android.listingkit.interfaces.k.q(hVar.f74185k, "OPEN_MINI_PDP", null, mapE, arrayListX, 2);
            }
        }
        return Unit.f87273a;
    }
}

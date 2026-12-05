package in.swiggy.android.imPdp.viewmodels;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class IMPdpItemViewModel$imToolBarViewModel$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String itemId;
        String strC;
        u uVar = (u) this.receiver;
        Variation variationP4 = uVar.p4();
        if (variationP4 == null || (itemId = variationP4.getItemId()) == null) {
            itemId = "";
        }
        try {
            Pair pair = new Pair("itemId", itemId);
            in.swiggy.android.instamart.repository.k kVarR4 = uVar.r4();
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVarR4.f(storeType);
            if (strF == null) {
                strF = uVar.q4(storeType);
            }
            Pair pair2 = new Pair("storeId", strF);
            in.swiggy.android.instamart.repository.k kVarR5 = uVar.r4();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVarR5.f(storeType2);
            if (strF2 == null) {
                strF2 = uVar.q4(storeType2);
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.getMessage());
            strC = null;
        }
        String str = strC;
        HashMap map = new HashMap();
        ArrayList arrayList = uVar.Y1;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        map.put("bl", "IM");
        in.swiggy.android.analytics.gtm.c cVarS = uVar.k().s("store-item-view-instamart", "click-go-back", "-", 9999, str, map);
        if (cVarS != null) {
            uVar.k().d(cVarS);
        }
        return Unit.f87273a;
    }
}

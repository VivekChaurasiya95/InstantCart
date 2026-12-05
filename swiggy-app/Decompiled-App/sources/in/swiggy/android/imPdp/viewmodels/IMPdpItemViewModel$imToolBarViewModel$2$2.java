package in.swiggy.android.imPdp.viewmodels;

import androidx.lifecycle.ViewModelKt;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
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
final /* synthetic */ class IMPdpItemViewModel$imToolBarViewModel$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m303invoke() {
        String displayName;
        String productId;
        String strC;
        String itemId;
        InstamartProduct item;
        InstamartProduct item2;
        u uVar = (u) this.receiver;
        in.swiggy.android.mvvm.services.k kVar = uVar.f52935d;
        if (uVar.m2) {
            return;
        }
        uVar.m2 = true;
        IMProductWithAnalytics iMProductWithAnalytics = uVar.Z1;
        String str = "";
        if (iMProductWithAnalytics == null || (item2 = iMProductWithAnalytics.getItem()) == null || (displayName = item2.getDisplayName()) == null) {
            displayName = "";
        }
        IMProductWithAnalytics iMProductWithAnalytics2 = uVar.Z1;
        if (iMProductWithAnalytics2 == null || (item = iMProductWithAnalytics2.getItem()) == null || (productId = item.getProductId()) == null) {
            productId = "";
        }
        String strD = kVar.d(com.facebook.appevents.j.O(uVar.e4().getValue("share_deeplink_domain_migration"), false) ? in.swiggy.android.imPdp.o.share_item_message_instamart_domain : in.swiggy.android.imPdp.o.share_item_message, displayName, productId);
        HashMap map = new HashMap();
        if (((Boolean) uVar.v3.getF87262a()).booleanValue()) {
            String str2 = uVar.S4;
            if (str2 == null) {
                str2 = "";
            }
            map.put("shareImageUrl", str2);
        }
        map.put("shareMessage", strD);
        map.put("shareTitle", kVar.d(in.swiggy.android.imPdp.o.share_item_title, displayName));
        String str3 = uVar.R4;
        if (str3 == null) {
            str3 = "";
        }
        map.put("shareCacheImagePath", str3);
        map.put("sharePageType", "");
        in.swiggy.android.listingkit.interfaces.k.v(uVar.I(), "share_cta", null, map, 2);
        Variation variationP4 = uVar.p4();
        if (variationP4 != null && (itemId = variationP4.getItemId()) != null) {
            str = itemId;
        }
        try {
            Pair pair = new Pair("itemId", str);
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
        HashMap map2 = new HashMap();
        ArrayList arrayList = uVar.Y1;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        map2.put("bl", "IM");
        in.swiggy.android.analytics.gtm.c cVarS = uVar.k().s("store-item-view-instamart", "click-share-button", "-", 9999, strC, map2);
        if (cVarS != null) {
            uVar.k().d(cVarS);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(uVar), null, null, new IMPdpItemViewModel$onShareButtonClicked$1(uVar, null), 3);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m303invoke();
        return Unit.f87273a;
    }
}

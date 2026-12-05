package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.operations.BulkAdditionType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ShoppingListV2FragmentViewModel$buttonDataModel$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BulkAdditionType bulkAdditionType;
        ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = (ShoppingListV2FragmentViewModel) this.receiver;
        shoppingListV2FragmentViewModel.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("bl", "IM");
        String str = shoppingListV2FragmentViewModel.C;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("listId", str);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        ArrayList arrayList = (ArrayList) shoppingListV2FragmentViewModel.S.getF87262a();
        aVar.getClass();
        String strN = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList);
        if (StringsKt.T(strN)) {
            strN = null;
        }
        if (strN != null) {
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strN);
        }
        ((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).d(((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).s(shoppingListV2FragmentViewModel.j(), "click-list-add", "-", 0, "-", linkedHashMap));
        e0 cart = ((y) shoppingListV2FragmentViewModel.R3().get()).getCart();
        if (cart instanceof c0) {
            List list = ((c0) cart).f52017a.b;
            List list2 = list;
            ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((l) it.next()).f52274c.getSpinId());
            }
            dagger.a aVar2 = shoppingListV2FragmentViewModel.f53098f;
            if (aVar2 == null) {
                Intrinsics.l("selectionState");
                throw null;
            }
            List<in.swiggy.android.mxn.instamart.model.b> listB = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar2.get()).b();
            ArrayList<l> arrayList3 = new ArrayList();
            int i2 = 0;
            for (in.swiggy.android.mxn.instamart.model.b bVar : listB) {
                IMProductWithAnalytics iMProductWithAnalytics = bVar.f59887a;
                Map map = bVar.b;
                InstamartProduct item = iMProductWithAnalytics.getItem();
                List<Variation> variations = item.getVariations();
                ArrayList<Variation> arrayList4 = new ArrayList();
                for (Object obj : variations) {
                    if (map.containsKey(((Variation) obj).getSpinId())) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList arrayList5 = new ArrayList(b0.q(arrayList4, 10));
                for (Variation variation : arrayList4) {
                    if (arrayList2.contains(variation.getSpinId())) {
                        i2++;
                    }
                    Variation variationCopy = variation.copy(((-9) & 1) != 0 ? variation.itemId : null, ((-9) & 2) != 0 ? variation.spinId : null, ((-9) & 4) != 0 ? variation.storeId : null, ((-9) & 8) != 0 ? variation.name : item.getDisplayName(), ((-9) & 16) != 0 ? variation.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation.subCategoryType : null, ((-9) & 128) != 0 ? variation.brandName : null, ((-9) & 256) != 0 ? variation.images : null, ((-9) & 512) != 0 ? variation.mediaItems : null, ((-9) & 1024) != 0 ? variation.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation.isSuperSaver : false, ((-9) & 4096) != 0 ? variation.price : null, ((-9) & 8192) != 0 ? variation.category : null, ((-9) & 16384) != 0 ? variation.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation.weightInfo : null, ((-9) & 262144) != 0 ? variation.inStock : false, ((-9) & 524288) != 0 ? variation.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation.isStockLimited : false, ((-9) & 2097152) != 0 ? variation.shipmentId : null, ((-9) & 4194304) != 0 ? variation.shortDescription : null, ((-9) & 8388608) != 0 ? variation.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation.isRxRequired : false, ((-9) & 67108864) != 0 ? variation.isKycRequired : false, ((-9) & 134217728) != 0 ? variation.rxTag : null, ((-9) & 268435456) != 0 ? variation.healthTag : null, ((-9) & 536870912) != 0 ? variation.defaultTag : null, ((-9) & 1073741824) != 0 ? variation.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation.attributeTags : null, (131071 & 1) != 0 ? variation.isPrintItem : false, (131071 & 2) != 0 ? variation.printAttributes : null, (131071 & 4) != 0 ? variation.sla : null, (131071 & 8) != 0 ? variation.instamartProductRating : null, (131071 & 16) != 0 ? variation.isWishListed : false, (131071 & 32) != 0 ? variation.aiAttributeTags : null, (131071 & 64) != 0 ? variation.emiInfo : null, (131071 & 128) != 0 ? variation.offerPanels : null, (131071 & 256) != 0 ? variation.offerCallout : null, (131071 & 512) != 0 ? variation.stealDealInfo : null, (131071 & 1024) != 0 ? variation.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation.obdCallOut : null, (131071 & 4096) != 0 ? variation.prebookInfo : null, (131071 & 8192) != 0 ? variation.quantityLeftText : null, (131071 & 16384) != 0 ? variation.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.styleAttributes : null);
                    String productId = item.getProductId();
                    String parentProductId = item.getParentProductId();
                    Integer num = (Integer) map.get(variation.getSpinId());
                    arrayList5.add(in.swiggy.android.imCart.utils.a.f(variationCopy, productId, false, num != null ? num.intValue() : 0, null, null, parentProductId, null, null, 218));
                }
                f0.u(arrayList5, arrayList3);
            }
            if (list.isEmpty()) {
                bulkAdditionType = BulkAdditionType.ADD;
            } else if (i2 == 0) {
                bulkAdditionType = BulkAdditionType.MERGE;
            } else {
                ((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).a(((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).s(shoppingListV2FragmentViewModel.j(), "impression-list-add-popup", "-", 9999, "-", com.airbnb.lottie.compose.a.t("bl", "IM")));
                shoppingListV2FragmentViewModel.V3(new in.swiggy.android.imshoppinglist.shoppingListV2.listing.d(i2));
            }
            for (l lVar : arrayList3) {
                String objName = EventType.CLICK_ADD.getObjName();
                LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
                linkedHashMapT.put("listId", String.valueOf(shoppingListV2FragmentViewModel.C));
                linkedHashMapT.put("itemId", lVar.f52274c.getItemId());
                ((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).d(((in.swiggy.android.analytics.interfaces.a) shoppingListV2FragmentViewModel.S3().get()).s(shoppingListV2FragmentViewModel.j(), objName, "-", 0, "-", linkedHashMapT));
            }
            ((y) shoppingListV2FragmentViewModel.R3().get()).o(new in.swiggy.android.imCart.operations.b(arrayList3, bulkAdditionType, shoppingListV2FragmentViewModel.j()));
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.imshoppinglist.shoppingListV2.listing;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.operations.BulkAdditionType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2ViewModel$addToCart$$inlined$ioScope$1", f = "ShoppingListV2ViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ShoppingListV2ViewModel$addToCart$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f53079a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BulkAdditionType f53080c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListV2ViewModel$addToCart$$inlined$ioScope$1(kotlin.coroutines.d dVar, j jVar, BulkAdditionType bulkAdditionType) {
        super(2, dVar);
        this.b = jVar;
        this.f53080c = bulkAdditionType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListV2ViewModel$addToCart$$inlined$ioScope$1 shoppingListV2ViewModel$addToCart$$inlined$ioScope$1 = new ShoppingListV2ViewModel$addToCart$$inlined$ioScope$1(dVar, this.b, this.f53080c);
        shoppingListV2ViewModel$addToCart$$inlined$ioScope$1.f53079a = obj;
        return shoppingListV2ViewModel$addToCart$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListV2ViewModel$addToCart$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        String str;
        String value;
        String strC;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        j jVar = this.b;
        jVar.Y3("add");
        jVar.X3(a.f53083a);
        dagger.a aVar = jVar.f53130e;
        String str2 = "cart";
        if (aVar == null) {
            Intrinsics.l("cart");
            throw null;
        }
        if (((y) aVar.get()).getCart() instanceof c0) {
            List listB = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) jVar.U3().get()).b();
            ArrayList arrayList = new ArrayList();
            Iterator it = listB.iterator();
            while (true) {
                i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                in.swiggy.android.mxn.instamart.model.b bVar = (in.swiggy.android.mxn.instamart.model.b) it.next();
                IMProductWithAnalytics iMProductWithAnalytics = bVar.f59887a;
                Map map = bVar.b;
                InstamartProduct item = iMProductWithAnalytics.getItem();
                List<Variation> variations = item.getVariations();
                ArrayList<Variation> arrayList2 = new ArrayList();
                for (Object obj2 : variations) {
                    if (map.containsKey(((Variation) obj2).getSpinId())) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                for (Variation variation : arrayList2) {
                    Variation variationCopy = variation.copy(((-9) & 1) != 0 ? variation.itemId : null, ((-9) & 2) != 0 ? variation.spinId : null, ((-9) & 4) != 0 ? variation.storeId : null, ((-9) & 8) != 0 ? variation.name : item.getDisplayName(), ((-9) & 16) != 0 ? variation.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation.subCategoryType : null, ((-9) & 128) != 0 ? variation.brandName : null, ((-9) & 256) != 0 ? variation.images : null, ((-9) & 512) != 0 ? variation.mediaItems : null, ((-9) & 1024) != 0 ? variation.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation.isSuperSaver : false, ((-9) & 4096) != 0 ? variation.price : null, ((-9) & 8192) != 0 ? variation.category : null, ((-9) & 16384) != 0 ? variation.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation.weightInfo : null, ((-9) & 262144) != 0 ? variation.inStock : false, ((-9) & 524288) != 0 ? variation.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation.isStockLimited : false, ((-9) & 2097152) != 0 ? variation.shipmentId : null, ((-9) & 4194304) != 0 ? variation.shortDescription : null, ((-9) & 8388608) != 0 ? variation.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation.isRxRequired : false, ((-9) & 67108864) != 0 ? variation.isKycRequired : false, ((-9) & 134217728) != 0 ? variation.rxTag : null, ((-9) & 268435456) != 0 ? variation.healthTag : null, ((-9) & 536870912) != 0 ? variation.defaultTag : null, ((-9) & 1073741824) != 0 ? variation.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation.attributeTags : null, (131071 & 1) != 0 ? variation.isPrintItem : false, (131071 & 2) != 0 ? variation.printAttributes : null, (131071 & 4) != 0 ? variation.sla : null, (131071 & 8) != 0 ? variation.instamartProductRating : null, (131071 & 16) != 0 ? variation.isWishListed : false, (131071 & 32) != 0 ? variation.aiAttributeTags : null, (131071 & 64) != 0 ? variation.emiInfo : null, (131071 & 128) != 0 ? variation.offerPanels : null, (131071 & 256) != 0 ? variation.offerCallout : null, (131071 & 512) != 0 ? variation.stealDealInfo : null, (131071 & 1024) != 0 ? variation.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation.obdCallOut : null, (131071 & 4096) != 0 ? variation.prebookInfo : null, (131071 & 8192) != 0 ? variation.quantityLeftText : null, (131071 & 16384) != 0 ? variation.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.styleAttributes : null);
                    String productId = item.getProductId();
                    String parentProductId = item.getParentProductId();
                    Integer num = (Integer) map.get(variation.getSpinId());
                    arrayList3.add(in.swiggy.android.imCart.utils.a.f(variationCopy, productId, false, num != null ? num.intValue() : 0, null, null, parentProductId, null, null, 218));
                }
                f0.u(arrayList3, arrayList);
            }
            String str3 = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) jVar.U3().get()).f59995e;
            String objName = EventType.CLICK_ADD.getObjName();
            for (Object obj3 : arrayList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) obj3;
                LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
                BusinessLine businessLine = BusinessLine.Instamart;
                ArrayList arrayList4 = (ArrayList) jVar.f53134i.getF87262a();
                String strJ = jVar.j();
                businessLine.getClass();
                HashMap map2 = new HashMap();
                map2.putAll(linkedHashMapT);
                map2.put("screenName", strJ);
                ArrayList arrayList5 = new ArrayList();
                if (arrayList4 != null) {
                    arrayList5.addAll(arrayList4);
                }
                n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map2);
                map2.remove("storeId");
                arrayList5.add(map2);
                Iterator it2 = arrayList5.iterator();
                while (true) {
                    str = str2;
                    if (!it2.hasNext()) {
                        break;
                    }
                    HashMap map3 = (HashMap) it2.next();
                    map3.remove("itemId");
                    map3.remove("listId");
                    map3.remove("listName");
                    str2 = str;
                }
                String str4 = lVar.f52276e;
                Variation variation2 = lVar.f52274c;
                linkedHashMapT.put("storeId", str4);
                VariantSla sla = variation2.getSla();
                if (sla == null || (value = sla.getValue()) == null) {
                    value = "";
                }
                linkedHashMapT.put("sla", value);
                linkedHashMapT.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i2));
                linkedHashMapT.put("listId", String.valueOf(jVar.f53131f));
                linkedHashMapT.put("itemId", variation2.getItemId());
                try {
                    String strC2 = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList5);
                    if (strC2 == null) {
                        strC2 = "-";
                    }
                    linkedHashMapT.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strC2);
                } catch (Exception unused) {
                }
                try {
                    strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(new Pair("listName", str3 == null ? "-" : str3)));
                } catch (Exception e2) {
                    w.g(e2.getMessage());
                    strC = null;
                }
                ((in.swiggy.android.analytics.interfaces.a) jVar.S3().get()).d(((in.swiggy.android.analytics.interfaces.a) jVar.S3().get()).s(jVar.j(), objName, "-", 9999, strC, linkedHashMapT));
                i2 = i3;
                str2 = str;
            }
            String str5 = str2;
            dagger.a aVar2 = jVar.f53130e;
            if (aVar2 == null) {
                Intrinsics.l(str5);
                throw null;
            }
            ((y) aVar2.get()).o(new in.swiggy.android.imCart.operations.b(arrayList, this.f53080c, jVar.j()));
        }
        return Unit.f87273a;
    }
}

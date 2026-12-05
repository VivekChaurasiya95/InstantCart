package in.swiggy.android.foodcart_kit.utils;

import android.content.SharedPreferences;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.giftingCart.e;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.imCart.data.GiftBagType;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.imCart.data.persistance.b;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.repositories.cart.impl.c;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartItem;
import in.swiggy.android.swiggylynx.plugin.gifting.CouponCode;
import in.swiggy.android.swiggylynx.plugin.gifting.UpdateGiftingCartItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItem;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMetadata;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemPrice;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation;
import in.swiggy.android.tejas.oldapi.models.cart.d1;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import in.swiggy.android.tejas.oldapi.network.responses.e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.l;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:194:0x04c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [in.swiggy.android.swiggylynx.plugin.gifting.CouponCode] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r4v14, types: [android.content.SharedPreferences$Editor] */
    /* JADX WARN: Type inference failed for: r4v15, types: [android.content.SharedPreferences$Editor] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [int] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    public static void a(ICartService iCartService, y yVar, UpdateGiftingCartItem updateGiftingCartItem, SharedPreferences sharedPreferences, b bVar, LifecycleCoroutineScope lifecycleCoroutineScope, in.swiggy.koordinates.compass.core.b bVar2, e eVar) {
        ArrayList arrayList;
        ?? r1;
        String code;
        String str;
        ?? arrayList2;
        Integer storeId;
        String productId;
        double dDoubleValue;
        List<InstamartItemVariation> variations;
        Object next;
        Boolean boolIsGiftBag;
        List<InstamartItemVariation> variations2;
        Object next2;
        InstamartItemPrice price;
        Double offerPrice;
        MenuItemInCart menuItemInCart;
        iCartService.getClass();
        yVar.getClass();
        updateGiftingCartItem.getClass();
        bVar.getClass();
        lifecycleCoroutineScope.getClass();
        eVar.getClass();
        String strC = eVar.c();
        eVar.f();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        cart.getClass();
        c cVar = (c) cart;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap2 = cVar.f62754a.f62738a;
        linkedHashMap2.getClass();
        Iterator<Map.Entry<String, LinkedHashMap<String, MenuItemInCart>>> it = linkedHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            LinkedHashMap<String, MenuItemInCart> value = it.next().getValue();
            value.getClass();
            for (Map.Entry<String, MenuItemInCart> entry : value.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        m0 m0VarO = iCartService.getCart().o();
        iCartService.wipe();
        String str2 = updateGiftingCartItem.f65349l;
        List list = updateGiftingCartItem.f65342e;
        List<CartItem> list2 = updateGiftingCartItem.f65341d;
        ArrayList arrayList3 = updateGiftingCartItem.f65344g;
        Map<String, String> map = updateGiftingCartItem.p;
        List list3 = updateGiftingCartItem.f65343f;
        String str3 = updateGiftingCartItem.b;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar3 = updateGiftingCartItem.f65345h;
        String str4 = "";
        if (str2 == null) {
            str2 = "";
        }
        cVar.f62755c = str2;
        String str5 = updateGiftingCartItem.f65350m;
        if (str5 == null) {
            str5 = "";
        }
        cVar.f62756d = str5;
        if (bVar3 != null) {
            in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar4 = new in.swiggy.android.tejas.oldapi.models.cart.detip.b();
            bVar4.c(bVar3.getAmount());
            bVar4.d(bVar3.getOptIn());
            cVar.f62754a.x = bVar4;
        }
        e0 e0Var = new e0(0, "");
        v0 v0Var = new v0();
        if (arrayList3 != null) {
            arrayList = new ArrayList();
            for (Object obj : arrayList3) {
                String str6 = strC;
                List list4 = list3;
                if (Intrinsics.e(((CouponCode) obj).getBusinessLine(), "FOOD")) {
                    arrayList.add(obj);
                }
                list3 = list4;
                strC = str6;
            }
        } else {
            arrayList = null;
        }
        String str7 = strC;
        ?? r18 = list3;
        if (arrayList == null || arrayList.isEmpty()) {
            r1 = 0;
            code = null;
        } else {
            r1 = 0;
            code = ((CouponCode) arrayList.get(0)).getCode();
        }
        v0Var.mCouponCode = code;
        e0Var.mReviewedCart = v0Var;
        in.swiggy.android.repositories.cart.data.a aVar = cVar.f62754a;
        aVar.s = e0Var;
        Address address = new Address();
        address.Q0(updateGiftingCartItem.f65339a);
        aVar.o = address;
        if (list2 != null && !list2.isEmpty()) {
            for (CartItem cartItem : list2) {
                MenuItemInCart menuItemInCart2 = new MenuItemInCart();
                MenuItem menuItem = new MenuItem();
                String str8 = cartItem.q;
                String str9 = cartItem.u;
                Long l2 = cartItem.b;
                menuItem.mName = str8;
                List list5 = cartItem.f65059l;
                Class cls = Boolean.TYPE;
                str4 = str4;
                if (list5 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = list5.iterator();
                    while (it2.hasNext()) {
                        l lVar = (l) it2.next();
                        Iterator it3 = it2;
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        m0 m0Var = m0VarO;
                        in.swiggy.android.commons.shared.a aVar2 = new in.swiggy.android.commons.shared.a();
                        gsonBuilder.registerTypeAdapter(cls, aVar2);
                        gsonBuilder.registerTypeAdapter(cls, aVar2);
                        gsonBuilder.serializeNulls().setLenient();
                        Gson gsonCreate = gsonBuilder.create();
                        String string = lVar.toString();
                        List list6 = list;
                        arrayList4.add((AddonGroup) (gsonCreate == null ? gsonCreate.fromJson(string, AddonGroup.class) : GsonInstrumentation.fromJson(gsonCreate, string, AddonGroup.class)));
                        list = list6;
                        it2 = it3;
                        m0VarO = m0Var;
                    }
                    m0VarO = m0VarO;
                    list = list;
                    menuItem.mAddonGroups = arrayList4;
                } else {
                    m0VarO = m0VarO;
                    list = list;
                }
                String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(cartItem.a(menuItem.mAddonGroups), String.valueOf(l2), cartItem.e(null, null));
                if (linkedHashMap.containsKey(strA) && ((menuItemInCart = (MenuItemInCart) linkedHashMap.get(strA)) == null || (menuItem = menuItemInCart.m()) == null)) {
                    menuItem = new MenuItem();
                }
                l lVar2 = cartItem.f65060m;
                if (lVar2 != null) {
                    String strValueOf = String.valueOf(lVar2);
                    if (j.C(Boolean.valueOf(strValueOf.length() == 0))) {
                        GsonBuilder gsonBuilder2 = new GsonBuilder();
                        in.swiggy.android.commons.shared.a aVar3 = new in.swiggy.android.commons.shared.a();
                        gsonBuilder2.registerTypeAdapter(cls, aVar3);
                        gsonBuilder2.registerTypeAdapter(cls, aVar3);
                        gsonBuilder2.serializeNulls().setLenient();
                        Gson gsonCreate2 = gsonBuilder2.create();
                        menuItem.mVariants = (Variants) (gsonCreate2 == null ? gsonCreate2.fromJson(strValueOf, Variants.class) : GsonInstrumentation.fromJson(gsonCreate2, strValueOf, Variants.class));
                    }
                }
                l lVar3 = cartItem.n;
                if (lVar3 != null) {
                    String strValueOf2 = String.valueOf(lVar3);
                    if (j.C(Boolean.valueOf(strValueOf2.length() == 0))) {
                        GsonBuilder gsonBuilder3 = new GsonBuilder();
                        in.swiggy.android.commons.shared.a aVar4 = new in.swiggy.android.commons.shared.a();
                        gsonBuilder3.registerTypeAdapter(cls, aVar4);
                        gsonBuilder3.registerTypeAdapter(cls, aVar4);
                        gsonBuilder3.serializeNulls().setLenient();
                        Gson gsonCreate3 = gsonBuilder3.create();
                        menuItem.mVariantsV2 = (VariantsV2) (gsonCreate3 == null ? gsonCreate3.fromJson(strValueOf2, VariantsV2.class) : GsonInstrumentation.fromJson(gsonCreate3, strValueOf2, VariantsV2.class));
                    }
                }
                cVar.f62754a.p = (m0VarO == null || !Intrinsics.e(m0VarO.c(), str3)) ? null : m0VarO;
                String str10 = menuItem.mImagePath;
                if ((str10 == null || str10.length() == 0) && str9 != null && str9.length() != 0) {
                    menuItem.mImagePath = str9;
                }
                String str11 = cartItem.r;
                if (str11 == null) {
                    str11 = str4;
                }
                menuItem.cartContext = str11;
                menuItem.mId = String.valueOf(l2);
                menuItem.mRewardType = cartItem.f65052e;
                menuItem.isStrikeThrough = Boolean.valueOf(cartItem.o);
                menuItem.defaultVariantCombinationFinalPrice = Double.valueOf(cartItem.p);
                menuItem.itemOfferCartMeta = cartItem.t;
                menuItemInCart2.A(cartItem.f65057j);
                menuItemInCart2.B(cartItem.f65058k);
                menuItem.offerIds = cartItem.s;
                double d2 = cartItem.f65055h;
                if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    menuItem.D(d2);
                }
                menuItemInCart2.v(menuItem);
                menuItemInCart2.u(cartItem.f65056i);
                Integer num = cartItem.f65049a;
                if (num != null) {
                    int iIntValue = num.intValue();
                    r1 = 0;
                    cVar.updateCompoundMenuItem(menuItemInCart2.m(), iIntValue, cartItem.a(menuItem.mAddonGroups), cartItem.e(menuItem.mVariants, menuItem.mVariantsV2), "", menuItemInCart2.k());
                    str3 = str3;
                } else {
                    r1 = 0;
                }
            }
        }
        String str12 = str3;
        String str13 = str4;
        List<InstamartItem> list7 = list;
        Collection collection = (Collection) r18;
        if (collection == null || collection.isEmpty()) {
            List list8 = list2;
            if (list8 != null && !list8.isEmpty()) {
                ?? Edit = sharedPreferences.edit();
                Edit.putBoolean("isPlanAdded", r1);
                Edit.apply();
                ?? Edit2 = sharedPreferences.edit();
                Edit2.putInt("planID", r1);
                Edit2.apply();
            }
        } else {
            in.swiggy.android.repositories.cart.data.a aVar5 = cVar.f62754a;
            r18.getClass();
            Integer planID = ((d1) r18.get(r1)).getPlanID();
            aVar5.t = planID != null ? planID.intValue() : r1;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("planID", cVar.f62754a.t);
            editorEdit.apply();
        }
        if (map != null && !map.isEmpty()) {
            cVar.f62754a.N = map;
        }
        new Restaurant().mId = str12;
        iCartService.save();
        if (list7 != null) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(new in.swiggy.android.instamart_base.store.l("", 200, 38000.0d, 80000.0d, new in.swiggy.android.instamart_base.store.c(200, 15000.0d), null, 480));
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Object obj2 : arrayList5) {
                StoreType storeType = ((in.swiggy.android.instamart_base.store.l) obj2).f54250h;
                Object arrayList6 = linkedHashMap3.get(storeType);
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                    linkedHashMap3.put(storeType, arrayList6);
                }
                ((List) arrayList6).add(obj2);
            }
            int iA = o0.a(b0.q(arrayList5, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(iA);
            for (Object obj3 : arrayList5) {
                linkedHashMap4.put(((in.swiggy.android.instamart_base.store.l) obj3).f54244a, obj3);
            }
            ArrayList arrayListR = b0.r(linkedHashMap3.values());
            Iterable iterable = arrayList3 != null ? arrayList3 : EmptyList.f87280a;
            Boolean bool = updateGiftingCartItem.q;
            ?? BooleanValue = bool != null ? bool.booleanValue() : r1;
            ArrayList arrayList7 = new ArrayList();
            for (InstamartItem instamartItem : list7) {
                String itemId = instamartItem.getItemId();
                if (itemId != null && (storeId = instamartItem.getStoreId()) != null) {
                    int iIntValue2 = storeId.intValue();
                    Integer quantity = instamartItem.getQuantity();
                    if (quantity != null) {
                        int iIntValue3 = quantity.intValue();
                        InstamartItemMetadata metadata = instamartItem.getMetadata();
                        if (metadata != null && (productId = metadata.getProductId()) != null) {
                            InstamartItemMetadata metadata2 = instamartItem.getMetadata();
                            String parentProductId = metadata2 != null ? metadata2.getParentProductId() : null;
                            String shipmentId = instamartItem.getShipmentId();
                            String shipmentIdV2 = instamartItem.getShipmentIdV2();
                            InstamartItemMetadata metadata3 = instamartItem.getMetadata();
                            if (metadata3 == null || (variations2 = metadata3.getVariations()) == null) {
                                dDoubleValue = 0.0d;
                            } else {
                                Iterator it4 = variations2.iterator();
                                do {
                                    if (!it4.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it4.next();
                                } while (!Intrinsics.e(((InstamartItemVariation) next2).getId(), itemId));
                                InstamartItemVariation instamartItemVariation = (InstamartItemVariation) next2;
                                if (instamartItemVariation == null || (price = instamartItemVariation.getPrice()) == null || (offerPrice = price.getOfferPrice()) == null) {
                                    dDoubleValue = 0.0d;
                                } else {
                                    dDoubleValue = offerPrice.doubleValue();
                                }
                            }
                            InstamartItemMetadata metadata4 = instamartItem.getMetadata();
                            GiftBagType giftBagType = (metadata4 == null || (boolIsGiftBag = metadata4.isGiftBag()) == null || !boolIsGiftBag.booleanValue()) ? null : GiftBagType.SEPERATE;
                            String itemType = instamartItem.getItemType();
                            InstamartItemMetadata metadata5 = instamartItem.getMetadata();
                            if (metadata5 != null && (variations = metadata5.getVariations()) != null) {
                                Iterator it5 = variations.iterator();
                                do {
                                    if (!it5.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it5.next();
                                } while (!Intrinsics.e(((InstamartItemVariation) next).getId(), itemId));
                                InstamartItemVariation instamartItemVariation2 = (InstamartItemVariation) next;
                                if (instamartItemVariation2 != null) {
                                    Boolean outOfStock = instamartItem.getOutOfStock();
                                    boolean z = outOfStock == null || !outOfStock.booleanValue();
                                    Boolean stockLimited = instamartItem.getStockLimited();
                                    Variation variationI0 = h0.i0(instamartItemVariation2, dDoubleValue, itemId, z, stockLimited != null ? stockLimited.booleanValue() : false, false, String.valueOf(iIntValue2), shipmentId, shipmentIdV2, itemType);
                                    if (variationI0 != null) {
                                        String name = variationI0.isPrintItem() ? variationI0.getName() : instamartItem.getName();
                                        Variation variationCopy = variationI0.copy(((-9) & 1) != 0 ? variationI0.itemId : null, ((-9) & 2) != 0 ? variationI0.spinId : null, ((-9) & 4) != 0 ? variationI0.storeId : null, ((-9) & 8) != 0 ? variationI0.name : name == null ? str13 : name, ((-9) & 16) != 0 ? variationI0.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationI0.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationI0.subCategoryType : null, ((-9) & 128) != 0 ? variationI0.brandName : null, ((-9) & 256) != 0 ? variationI0.images : null, ((-9) & 512) != 0 ? variationI0.mediaItems : null, ((-9) & 1024) != 0 ? variationI0.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationI0.isSuperSaver : false, ((-9) & 4096) != 0 ? variationI0.price : null, ((-9) & 8192) != 0 ? variationI0.category : null, ((-9) & 16384) != 0 ? variationI0.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationI0.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationI0.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationI0.weightInfo : null, ((-9) & 262144) != 0 ? variationI0.inStock : false, ((-9) & 524288) != 0 ? variationI0.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationI0.isStockLimited : false, ((-9) & 2097152) != 0 ? variationI0.shipmentId : null, ((-9) & 4194304) != 0 ? variationI0.shortDescription : null, ((-9) & 8388608) != 0 ? variationI0.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationI0.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationI0.isRxRequired : false, ((-9) & 67108864) != 0 ? variationI0.isKycRequired : false, ((-9) & 134217728) != 0 ? variationI0.rxTag : null, ((-9) & 268435456) != 0 ? variationI0.healthTag : null, ((-9) & 536870912) != 0 ? variationI0.defaultTag : null, ((-9) & 1073741824) != 0 ? variationI0.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationI0.attributeTags : null, (131071 & 1) != 0 ? variationI0.isPrintItem : false, (131071 & 2) != 0 ? variationI0.printAttributes : null, (131071 & 4) != 0 ? variationI0.sla : null, (131071 & 8) != 0 ? variationI0.instamartProductRating : null, (131071 & 16) != 0 ? variationI0.isWishListed : false, (131071 & 32) != 0 ? variationI0.aiAttributeTags : null, (131071 & 64) != 0 ? variationI0.emiInfo : null, (131071 & 128) != 0 ? variationI0.offerPanels : null, (131071 & 256) != 0 ? variationI0.offerCallout : null, (131071 & 512) != 0 ? variationI0.stealDealInfo : null, (131071 & 1024) != 0 ? variationI0.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationI0.obdCallOut : null, (131071 & 4096) != 0 ? variationI0.prebookInfo : null, (131071 & 8192) != 0 ? variationI0.quantityLeftText : null, (131071 & 16384) != 0 ? variationI0.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationI0.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationI0.styleAttributes : null);
                                        Boolean freebie = instamartItem.getFreebie();
                                        arrayList7.add(in.swiggy.android.imCart.data.l.a(in.swiggy.android.imCart.utils.a.f(variationCopy, productId, freebie != null ? freebie.booleanValue() : false, 0, itemType, "", parentProductId, null, null, 196), iIntValue3, null, giftBagType, instamartItem.getItemType(), 0, null, null, null, null, null, 65181));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj4 : iterable) {
                if (Intrinsics.e(((CouponCode) obj4).getBusinessLine(), OrderInfo.JOB_TYPE_INSTAMART)) {
                    arrayList8.add(obj4);
                }
            }
            CouponCode couponCode = arrayList8.isEmpty() ? null : (CouponCode) arrayList8.get(0);
            String code2 = couponCode != null ? couponCode.getCode() : null;
            Boolean bool2 = Boolean.TRUE;
            Boolean bool3 = Boolean.FALSE;
            str = null;
            n.w(lifecycleCoroutineScope, null, null, new GiftingCartUtil$updateIMCart$1$1(bVar, new i(arrayListR, arrayList7, code2, "", bool2, "", "INSTANT", "", bool2, bool3, Boolean.valueOf((boolean) BooleanValue), bool3, (Integer) null, (List) null, 12288), yVar, bVar2, null), 3);
        } else {
            str = null;
        }
        if (arrayList3 != null) {
            arrayList2 = new ArrayList();
            for (Object obj5 : arrayList3) {
                if (Intrinsics.e(((CouponCode) obj5).getBusinessLine(), "GIFTING")) {
                    arrayList2.add(obj5);
                }
            }
        } else {
            arrayList2 = str;
        }
        ?? r10 = (arrayList2 == 0 || arrayList2.isEmpty()) ? str : (CouponCode) arrayList2.get(0);
        eVar.a(0, null, null, null, r10 != 0 ? r10.getCode() : str);
        if (list2 != null) {
            Iterator it6 = list2.iterator();
            while (it6.hasNext()) {
                Long l3 = ((CartItem) it6.next()).b;
                if (l3 != null) {
                    e.b(eVar, String.valueOf(l3.longValue()), GiftingItemType.FOOD, str7, 0, 24);
                }
            }
        }
        if (list7 != null) {
            Iterator it7 = list7.iterator();
            while (it7.hasNext()) {
                String itemId2 = ((InstamartItem) it7.next()).getItemId();
                if (itemId2 != null) {
                    e.b(eVar, itemId2, GiftingItemType.INSTAMART, null, 0, 24);
                }
            }
        }
    }
}

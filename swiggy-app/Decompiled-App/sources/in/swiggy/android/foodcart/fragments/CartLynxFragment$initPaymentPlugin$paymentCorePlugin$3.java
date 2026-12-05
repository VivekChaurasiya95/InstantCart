package in.swiggy.android.foodcart.fragments;

import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.tejas.feature.order.gifting.e;
import in.swiggy.android.tejas.feature.order.gifting.l;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initPaymentPlugin$paymentCorePlugin$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public CartLynxFragment$initPaymentPlugin$paymentCorePlugin$3(CartLynxFragment cartLynxFragment) {
        super(1, cartLynxFragment, CartLynxFragment.class, "logGiftablesPurchase", "logGiftablesPurchase(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l pricingInfo;
        List feePrices;
        Object next;
        in.swiggy.android.tejas.feature.order.gifting.c deliveryAddress;
        l pricingInfo2;
        String str = (String) obj;
        str.getClass();
        CartLynxFragment cartLynxFragment = (CartLynxFragment) this.receiver;
        in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
        cartLynxFragment.getClass();
        try {
            k kVar = Result.b;
            e eVar = (e) m.t().a(str, e.class);
            dagger.a aVar2 = cartLynxFragment.t2;
            if (aVar2 == null) {
                Intrinsics.l("imCart");
                throw null;
            }
            e0 cart = ((y) aVar2.get()).getCart();
            c0 c0Var = cart instanceof c0 ? (c0) cart : null;
            List list = c0Var != null ? c0Var.f52017a.b : null;
            if (list == null) {
                list = EmptyList.f87280a;
            }
            in.swiggy.android.tejas.feature.order.gifting.k priceTotal = (eVar == null || (pricingInfo2 = eVar.getPricingInfo()) == null) ? null : pricingInfo2.getPriceTotal();
            HashMap mapE = p0.e(new Pair("Item Name", CollectionsKt.b0(list, null, null, null, new in.swiggy.android.feature.menuv2.viewmodel.c(24), 31)), new Pair("Item Category", CollectionsKt.b0(list, null, null, null, new in.swiggy.android.feature.menuv2.viewmodel.c(25), 31)), new Pair("Item Price", CollectionsKt.b0(list, null, null, null, new in.swiggy.android.feature.menuv2.viewmodel.c(26), 31)), new Pair("Item Product ID", CollectionsKt.b0(list, null, null, null, new in.swiggy.android.feature.menuv2.viewmodel.c(27), 31)), new Pair("Item Spin ID", CollectionsKt.b0(list, null, null, null, new in.swiggy.android.feature.menuv2.viewmodel.c(28), 31)), new Pair("Item Image", CollectionsKt.b0(list, null, null, null, new in.swiggy.android.feature.menuv2.viewmodel.c(22), 31)), new Pair("Total Bill Paid", priceTotal != null ? Double.valueOf(priceTotal.getFinalPrice()) : null), new Pair("Total Discount", priceTotal != null ? Double.valueOf(priceTotal.getTotalDiscount()) : null), new Pair("User City", (eVar == null || (deliveryAddress = eVar.getDeliveryAddress()) == null) ? null : deliveryAddress.getCity()), new Pair("Order Date & Timestamp", Long.valueOf(System.currentTimeMillis())));
            if (eVar != null && (pricingInfo = eVar.getPricingInfo()) != null && (feePrices = pricingInfo.getFeePrices()) != null) {
                Iterator it = feePrices.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String feeType = ((in.swiggy.android.tejas.feature.order.gifting.d) next).getFeeType();
                    if (feeType != null && StringsKt.K(feeType, "DELIVERY", true)) {
                        break;
                    }
                }
                in.swiggy.android.tejas.feature.order.gifting.d dVar = (in.swiggy.android.tejas.feature.order.gifting.d) next;
                if (dVar != null) {
                    mapE.put("Delivery Fee", Double.valueOf(dVar.getFinalFee()));
                }
            }
            in.swiggy.android.analytics.impl.a aVar3 = cartLynxFragment.c0;
            if (aVar3 == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            aVar3.k("giftables_purchase", mapE);
            k kVar2 = Result.b;
            return Unit.f87273a;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            new Result.Failure(th);
        }
    }
}

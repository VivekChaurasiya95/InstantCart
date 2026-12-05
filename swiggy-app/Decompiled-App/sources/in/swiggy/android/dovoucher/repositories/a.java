package in.swiggy.android.dovoucher.repositories;

import com.bumptech.glide.e;
import com.google.gson.JsonObject;
import in.swiggy.android.dineout.api.c;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineCashCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealLocalCartV2;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItemMeta;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartLocation;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartMetaData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.PosContext;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.RewardsWidget;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.Slot;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.TicketContext;
import in.swiggy.koordinates.compass.core.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f47395a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f47396c;

    public a(c cVar, b bVar, in.swiggy.android.repositories.interfaces.a aVar) {
        cVar.getClass();
        bVar.getClass();
        aVar.getClass();
        this.f47395a = cVar;
        this.b = bVar;
        this.f47396c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(List list, String str, String str2, String str3, String str4, ContinuationImpl continuationImpl) {
        DineCashCartRepository$postDineCashCart$1 dineCashCartRepository$postDineCashCart$1;
        ArrayList arrayList;
        if (continuationImpl instanceof DineCashCartRepository$postDineCashCart$1) {
            dineCashCartRepository$postDineCashCart$1 = (DineCashCartRepository$postDineCashCart$1) continuationImpl;
            int i2 = dineCashCartRepository$postDineCashCart$1.f47392c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dineCashCartRepository$postDineCashCart$1.f47392c = i2 - Integer.MIN_VALUE;
            } else {
                dineCashCartRepository$postDineCashCart$1 = new DineCashCartRepository$postDineCashCart$1(this, continuationImpl);
            }
        } else {
            dineCashCartRepository$postDineCashCart$1 = new DineCashCartRepository$postDineCashCart$1(this, continuationImpl);
        }
        Object objD = dineCashCartRepository$postDineCashCart$1.f47391a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dineCashCartRepository$postDineCashCart$1.f47392c;
        try {
            if (i3 == 0) {
                l.b(objD);
                if (list.isEmpty()) {
                    k kVar = Result.b;
                    return new Result.Failure(new IllegalArgumentException("Dinecash cart items cannot be empty"));
                }
                DineCashCartData dineCashCartData = new DineCashCartData(new Long(System.currentTimeMillis() / 1000), str, (String) null, (String) null, (String) null, list, (String) null, str2, str3, str4, 92, (DefaultConstructorMarker) null);
                b bVar = this.b;
                bVar.getClass();
                Long requestTimeStamp = dineCashCartData.getRequestTimeStamp();
                CartMetaData cartMetaData = new CartMetaData(requestTimeStamp != null ? requestTimeStamp.longValue() : System.currentTimeMillis() / 1000, "", (String) null, dineCashCartData.getDealCategory(), (TicketContext) null, (PosContext) null, (String) null, (String) null, (String) null, (String) null, (Float) null, (String) null, (Float) null, (RewardsWidget) null, (String) null, (String) null, (String) null, dineCashCartData.getClientId(), (String) null, (in.swiggy.android.tejas.feature.common.a) null, 917428, (DefaultConstructorMarker) null);
                String requestType = dineCashCartData.getRequestType();
                List<VoucherItem> items = dineCashCartData.getItems();
                if (items != null) {
                    List<VoucherItem> list2 = items;
                    ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                    for (VoucherItem voucherItem : list2) {
                        String itemId = dineCashCartData.getItemId();
                        if (itemId == null) {
                            itemId = voucherItem.getItemId();
                        }
                        arrayList2.add(new CartItem((String) null, itemId, new CartItemMeta((Integer) null, (Slot) null, (String) null, (Integer) null, dineCashCartData.getChildItemId(), 15, (DefaultConstructorMarker) null), (Integer) 1, (Integer) null, (Integer) null, (Boolean) null, voucherItem.getServiceLine(), (String) null, (String) null, (List) null, (List) null, (Instructions) null, (String) null, (Integer) null, (Double) null, dineCashCartData.getType(), 65393, (DefaultConstructorMarker) null));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = null;
                }
                DinersCartPayLoad dinersCartPayLoad = new DinersCartPayLoad("DINE_CASH_STORE", (Boolean) null, cartMetaData, requestType, arrayList, new CartLocation(e.t(bVar), e.u(bVar)), (String) null, (String) null, (String) null, (Long) null, (String) null, (List) null, (String) null, (StealDealLocalCartV2) null, (JsonObject) null, (Long) null, (Long) null, (Boolean) null, 262082, (DefaultConstructorMarker) null);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                d dVar = d.f88225a;
                DineCashCartRepository$postDineCashCart$2 dineCashCartRepository$postDineCashCart$2 = new DineCashCartRepository$postDineCashCart$2(this, dinersCartPayLoad, null);
                dineCashCartRepository$postDineCashCart$1.f47392c = 1;
                objD = n.D(dVar, dineCashCartRepository$postDineCashCart$2, dineCashCartRepository$postDineCashCart$1);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objD);
            }
            return ((Result) objD).f87264a;
        } catch (Exception e2) {
            k kVar2 = Result.b;
            return new Result.Failure(e2);
        }
    }
}

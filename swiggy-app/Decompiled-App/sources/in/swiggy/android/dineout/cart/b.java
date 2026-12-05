package in.swiggy.android.dineout.cart;

import defpackage.e;
import in.swiggy.android.dovoucher.models.VoucherCartData;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealLocalCartV2;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f41532a;

    public b(g gVar) {
        gVar.getClass();
        this.f41532a = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        VoucherCartStorageAdapter$getCart$1 voucherCartStorageAdapter$getCart$1;
        if (continuationImpl instanceof VoucherCartStorageAdapter$getCart$1) {
            voucherCartStorageAdapter$getCart$1 = (VoucherCartStorageAdapter$getCart$1) continuationImpl;
            int i2 = voucherCartStorageAdapter$getCart$1.f41521c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voucherCartStorageAdapter$getCart$1.f41521c = i2 - Integer.MIN_VALUE;
            } else {
                voucherCartStorageAdapter$getCart$1 = new VoucherCartStorageAdapter$getCart$1(this, continuationImpl);
            }
        } else {
            voucherCartStorageAdapter$getCart$1 = new VoucherCartStorageAdapter$getCart$1(this, continuationImpl);
        }
        Object objB = voucherCartStorageAdapter$getCart$1.f41520a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voucherCartStorageAdapter$getCart$1.f41521c;
        if (i3 == 0) {
            l.b(objB);
            if (Intrinsics.e(str, "STEAL_DEAL_CART")) {
                voucherCartStorageAdapter$getCart$1.f41521c = 1;
                objB = ((in.swiggy.android.docart.persistance.a) this.f41532a).b(str);
                if (objB == obj) {
                    return obj;
                }
            }
            return null;
        }
        if (i3 != 1) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(objB);
        StealDealCartData stealDealCartData = objB instanceof StealDealCartData ? (StealDealCartData) objB : null;
        if (stealDealCartData != null) {
            List<VoucherItem> items = stealDealCartData.getItems();
            if (items == null) {
                items = EmptyList.f87280a;
            }
            return new VoucherCartData(items);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cc, code lost:
    
        if (kotlin.Unit.f87273a == r4) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, VoucherCartData voucherCartData, ContinuationImpl continuationImpl) {
        VoucherCartStorageAdapter$saveCart$1 voucherCartStorageAdapter$saveCart$1;
        VoucherCartData voucherCartData2;
        Object objB;
        String str2 = str;
        if (continuationImpl instanceof VoucherCartStorageAdapter$saveCart$1) {
            voucherCartStorageAdapter$saveCart$1 = (VoucherCartStorageAdapter$saveCart$1) continuationImpl;
            int i2 = voucherCartStorageAdapter$saveCart$1.f41525e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voucherCartStorageAdapter$saveCart$1.f41525e = i2 - Integer.MIN_VALUE;
            } else {
                voucherCartStorageAdapter$saveCart$1 = new VoucherCartStorageAdapter$saveCart$1(this, continuationImpl);
            }
        } else {
            voucherCartStorageAdapter$saveCart$1 = new VoucherCartStorageAdapter$saveCart$1(this, continuationImpl);
        }
        Object obj = voucherCartStorageAdapter$saveCart$1.f41523c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voucherCartStorageAdapter$saveCart$1.f41525e;
        g gVar = this.f41532a;
        if (i3 == 0) {
            l.b(obj);
            if (!Intrinsics.e(str2, "STEAL_DEAL_CART")) {
                return Unit.f87273a;
            }
            voucherCartStorageAdapter$saveCart$1.f41522a = str2;
            voucherCartData2 = voucherCartData;
            voucherCartStorageAdapter$saveCart$1.b = voucherCartData2;
            voucherCartStorageAdapter$saveCart$1.f41525e = 1;
            objB = ((in.swiggy.android.docart.persistance.a) gVar).b(str2);
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            VoucherCartData voucherCartData3 = voucherCartStorageAdapter$saveCart$1.b;
            String str3 = voucherCartStorageAdapter$saveCart$1.f41522a;
            l.b(obj);
            voucherCartData2 = voucherCartData3;
            str2 = str3;
            objB = obj;
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        StealDealCartData stealDealCartData = objB instanceof StealDealCartData ? (StealDealCartData) objB : null;
        List<VoucherItem> items = voucherCartData2.getItems();
        StealDealCartData stealDealCartData2 = new StealDealCartData(stealDealCartData != null ? stealDealCartData.getCouponCode() : null, stealDealCartData != null ? stealDealCartData.getRequestTimeStamp() : null, stealDealCartData != null ? stealDealCartData.getRestaurantId() : null, (String) null, (String) null, (String) null, items, stealDealCartData != null ? stealDealCartData.getLatestCartResponse() : null, stealDealCartData != null ? stealDealCartData.getCartResponseThresholdInMs() : null, stealDealCartData != null ? stealDealCartData.getLatestCartCallTimestamp() : null, (StealDealLocalCartV2) null, 1080, (DefaultConstructorMarker) null);
        voucherCartStorageAdapter$saveCart$1.f41522a = null;
        voucherCartStorageAdapter$saveCart$1.b = null;
        voucherCartStorageAdapter$saveCart$1.f41525e = 2;
        ((in.swiggy.android.docart.persistance.a) gVar).d(str2, stealDealCartData2);
    }
}

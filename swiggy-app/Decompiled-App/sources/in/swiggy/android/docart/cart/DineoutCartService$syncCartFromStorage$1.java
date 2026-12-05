package in.swiggy.android.docart.cart;

import defpackage.e;
import in.swiggy.android.dodigitalmenu.viewmodel.s;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineoutMenuCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docart.cart.DineoutCartService$syncCartFromStorage$1", f = "DineoutCartService.kt", l = {545, 546}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutCartService$syncCartFromStorage$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45491a;
    public final /* synthetic */ d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutCartService$syncCartFromStorage$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DineoutCartService$syncCartFromStorage$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutCartService$syncCartFromStorage$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r7 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<DigitalMenuCartItem> cartItems;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45491a;
        d dVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            this.f45491a = 1;
            if (dVar.g(this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        DineoutMenuCartData dineoutMenuCartData = obj instanceof DineoutMenuCartData ? (DineoutMenuCartData) obj : null;
        int quantity = 0;
        if (dineoutMenuCartData != null && (cartItems = dineoutMenuCartData.getCartItems()) != null) {
            Iterator<T> it = cartItems.iterator();
            while (it.hasNext()) {
                quantity += ((DigitalMenuCartItem) it.next()).getQuantity();
            }
        }
        s sVar = dVar.f45504h.f46448e;
        if (sVar != null) {
            sVar.invoke(Integer.valueOf(quantity));
        }
        return Unit.f87273a;
        g gVar = dVar.f45498a;
        String str = dVar.b;
        this.f45491a = 2;
        obj = ((in.swiggy.android.docart.persistance.a) gVar).b(str);
    }
}

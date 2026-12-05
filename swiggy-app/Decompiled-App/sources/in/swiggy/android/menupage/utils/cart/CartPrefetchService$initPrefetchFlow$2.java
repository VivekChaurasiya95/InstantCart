package in.swiggy.android.menupage.utils.cart;

import android.content.SharedPreferences;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.utils.cart.CartPrefetchService$initPrefetchFlow$2", f = "CartPrefetchService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "", APIConstants.PAYMENT_API_RESULT, "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class CartPrefetchService$initPrefetchFlow$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f56720a;
    public final /* synthetic */ e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartPrefetchService$initPrefetchFlow$2(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        CartPrefetchService$initPrefetchFlow$2 cartPrefetchService$initPrefetchFlow$2 = new CartPrefetchService$initPrefetchFlow$2(this.b, dVar);
        cartPrefetchService$initPrefetchFlow$2.f56720a = obj;
        return cartPrefetchService$initPrefetchFlow$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartPrefetchService$initPrefetchFlow$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f56720a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (fVar instanceof in.swiggy.android.tejas.h) {
            c cVar = new c((String) ((in.swiggy.android.tejas.h) fVar).c(), String.valueOf(System.currentTimeMillis()));
            e eVar = this.b;
            String strD = eVar.f56756j.d(c.Companion.serializer(), cVar);
            SharedPreferences.Editor editorEdit = eVar.b.edit();
            editorEdit.putString("cart_prefetch_cache", strD);
            editorEdit.commit();
        }
        return Unit.f87273a;
    }
}

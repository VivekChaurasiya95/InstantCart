package in.swiggy.android.foodcart.fragments;

import defpackage.e;
import in.swiggy.android.imCart.y;
import in.swiggy.koordinates.compass.core.dataModels.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcart.fragments.CartLynxFragment$clearGiftingCart$1", f = "CartLynxFragment.kt", l = {1605}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartLynxFragment$clearGiftingCart$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51143a;
    public final /* synthetic */ CartLynxFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartLynxFragment$clearGiftingCart$1(CartLynxFragment cartLynxFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cartLynxFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CartLynxFragment$clearGiftingCart$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartLynxFragment$clearGiftingCart$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51143a;
        CartLynxFragment cartLynxFragment = this.b;
        if (i2 == 0) {
            l.b(obj);
            dagger.a aVar = cartLynxFragment.v2;
            if (aVar == null) {
                Intrinsics.l("giftingIMCartLocalStorage");
                throw null;
            }
            in.swiggy.android.imCart.data.persistance.b bVar = (in.swiggy.android.imCart.data.persistance.b) aVar.get();
            this.f51143a = 1;
            if (bVar.a() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        dagger.a aVar2 = cartLynxFragment.t2;
        if (aVar2 != null) {
            ((y) aVar2.get()).C((j) ((in.swiggy.koordinates.compass.impl.c) cartLynxFragment.H1()).f85010f.getValue());
            return Unit.f87273a;
        }
        Intrinsics.l("imCart");
        throw null;
    }
}

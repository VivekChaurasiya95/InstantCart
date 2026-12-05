package in.swiggy.android.foodcart.fragments;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.navigation3.ui.j;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.l0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcart.fragments.CartLynxFragment$observeMatchState$1", f = "CartLynxFragment.kt", l = {1546}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartLynxFragment$observeMatchState$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51144a;
    public final /* synthetic */ CartLynxFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartLynxFragment$observeMatchState$1(CartLynxFragment cartLynxFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cartLynxFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CartLynxFragment$observeMatchState$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartLynxFragment$observeMatchState$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51144a;
        if (i2 == 0) {
            l.b(obj);
            CartLynxFragment cartLynxFragment = this.b;
            dagger.a aVar = cartLynxFragment.l2;
            if (aVar == null) {
                Intrinsics.l("matchStateManager");
                throw null;
            }
            in.swiggy.matchhours.state.a aVar2 = (in.swiggy.matchhours.state.a) aVar.get();
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(cartLynxFragment);
            in.swiggy.matchhours.state.b bVar = (in.swiggy.matchhours.state.b) aVar2;
            bVar.getClass();
            lifecycleScope.getClass();
            e0 e0VarU = i.u(bVar.f85145f, lifecycleScope, l0.b, in.swiggy.matchhours_kit.state.b.f85357c);
            d dVar = new d(cartLynxFragment, 0);
            this.f51144a = 1;
            Object objCollect = e0VarU.f87960a.collect(new j(dVar, 24), this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}

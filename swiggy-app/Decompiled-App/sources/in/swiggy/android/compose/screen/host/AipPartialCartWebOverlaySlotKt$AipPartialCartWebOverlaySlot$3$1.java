package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$3$1", f = "AipPartialCartWebOverlaySlot.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f33857a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$3$1(j1 j1Var, LifecycleOwner lifecycleOwner, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33857a = j1Var;
        this.b = lifecycleOwner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$3$1(this.f33857a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        LifecycleOwner lifecycleOwner = this.b;
        lifecycleOwner.getClass();
        j1 j1Var = this.f33857a;
        boolean z = j1Var.N2;
        if (z) {
            in.swiggy.android.partialcart.m mVarO3 = j1Var.O3();
            mVarO3.b.observe(lifecycleOwner, new k1(new w0(j1Var, 3)));
            mVarO3.f61690d.observe(lifecycleOwner, new k1(new w0(j1Var, 4)));
            mVarO3.f61692f.observe(lifecycleOwner, new k1(new w0(j1Var, 5)));
            if (j1Var.V2) {
                j1Var.V2 = false;
                mVarO3.f61694h.f(true, true);
            }
        }
        if (z) {
            if (!j1Var.Y2) {
                j1Var.Y2 = true;
                in.swiggy.android.partialcart.m mVarO4 = j1Var.O3();
                in.swiggy.android.partialcart.q qVar = mVarO4.f61693g;
                qVar.f61703f.z(new e1(j1Var, mVarO4, 0));
                qVar.f61704g.z(new e1(j1Var, mVarO4, 1));
                qVar.f61705h.z(new e1(j1Var, mVarO4, 2));
                qVar.f61706i.z(new e1(j1Var, mVarO4, 3));
            }
            j1Var.M.a(lifecycleOwner, MroCartScope.INSTANCE.normalizeScopeValue(j1Var.I.L), new w0(j1Var, 7));
        }
        return Unit.f87273a;
    }
}

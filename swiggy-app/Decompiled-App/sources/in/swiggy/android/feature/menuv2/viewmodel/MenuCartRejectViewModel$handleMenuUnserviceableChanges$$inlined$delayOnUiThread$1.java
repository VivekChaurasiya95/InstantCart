package in.swiggy.android.feature.menuv2.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.menuv2.viewmodel.MenuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1", f = "MenuCartRejectViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class MenuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49584a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f49585c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1(kotlin.coroutines.d dVar, d dVar2) {
        super(2, dVar);
        this.f49585c = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1 menuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1 = new MenuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1(dVar, this.f49585c);
        menuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1.b = obj;
        return menuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49584a;
        if (i2 == 0) {
            l.b(obj);
            this.b = d0Var;
            this.f49584a = 1;
            if (n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        d dVar = this.f49585c;
        in.swiggy.android.dish.impl.c cVar = dVar.v;
        if (cVar != null) {
            cVar.f43728a = true;
        }
        dVar.h4().wipe();
        dVar.x.f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.j.f56071a));
        dVar.A.f(true);
        dVar.H.f(true);
        return Unit.f87273a;
    }
}

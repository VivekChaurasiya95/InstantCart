package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$subscribeToCredEligibilityCallService$1", f = "HomeActivityViewModel.kt", l = {4313}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$subscribeToCredEligibilityCallService$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57802a;
    public final /* synthetic */ w b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$subscribeToCredEligibilityCallService$1(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$subscribeToCredEligibilityCallService$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$subscribeToCredEligibilityCallService$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57802a;
        int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            w wVar = this.b;
            dagger.a aVar = wVar.V;
            if (aVar == null) {
                Intrinsics.l("credEligibilityCallService");
                throw null;
            }
            kotlinx.coroutines.flow.g gVarD = kotlinx.coroutines.flow.m.d(kotlinx.coroutines.flow.i.c(((in.swiggy.android.mvvm.services.cred.b) aVar.get()).f57911a), 200L);
            u uVar = new u(wVar, i3);
            this.f57802a = 1;
            if (gVarD.collect(uVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}

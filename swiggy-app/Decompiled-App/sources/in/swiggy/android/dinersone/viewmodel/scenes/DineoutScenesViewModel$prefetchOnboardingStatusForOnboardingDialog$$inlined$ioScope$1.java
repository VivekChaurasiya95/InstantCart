package in.swiggy.android.dinersone.viewmodel.scenes;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dinersone.viewmodel.scenes.DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1", f = "DineoutScenesViewModel.kt", l = {158}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41605a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f41606c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1(kotlin.coroutines.d dVar, i iVar) {
        super(2, dVar);
        this.f41606c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1 dineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1 = new DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1(dVar, this.f41606c);
        dineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1.b = obj;
        return dineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41605a;
        i iVar = this.f41606c;
        if (i2 == 0) {
            l.b(obj);
            n nVarR3 = iVar.f41620e.R3();
            this.b = null;
            this.f41605a = 1;
            obj = kotlinx.coroutines.flow.i.k(nVarR3, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(iVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$lambda$0$$inlined$uiScope$1(null, (in.swiggy.android.tejas.f) obj, iVar), 2);
        return Unit.f87273a;
    }
}

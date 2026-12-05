package in.swiggy.android.fragments.scenesOnboarding;

import androidx.lifecycle.ViewModelKt;
import defpackage.e;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1", f = "ScenesOnboardingDialogViewModel.kt", l = {158}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ScenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51518a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f51519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.scenes.onboarding.d f51520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1(kotlin.coroutines.d dVar, d dVar2, in.swiggy.android.tejas.feature.scenes.onboarding.d dVar3) {
        super(2, dVar);
        this.f51519c = dVar2;
        this.f51520d = dVar3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1 scenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1 = new ScenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1(dVar, this.f51519c, this.f51520d);
        scenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1.b = obj;
        return scenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScenesOnboardingDialogViewModel$makeApiPostCall$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51518a;
        d dVar = this.f51519c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.dinersone.viewmodel.scenes.a aVar = dVar.f51525d;
            aVar.getClass();
            in.swiggy.android.dosceneshome.repository.a aVar2 = aVar.f41609d;
            aVar2.getClass();
            n nVarD = r.d(r.INSTANCE, aVar2.b.a(this.f51520d), null, aVar2.f47273e, null, aVar2.f47276h, null, 86);
            this.b = null;
            this.f51518a = 1;
            obj = i.k(nVarD, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(dVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new ScenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1(null, (in.swiggy.android.tejas.f) obj, dVar), 2);
        return Unit.f87273a;
    }
}

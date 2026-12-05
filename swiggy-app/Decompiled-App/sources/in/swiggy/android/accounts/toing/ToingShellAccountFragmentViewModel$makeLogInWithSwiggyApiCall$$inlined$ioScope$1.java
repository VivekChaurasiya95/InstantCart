package in.swiggy.android.accounts.toing;

import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.accounts.toing.ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1", f = "ToingShellAccountFragmentViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29686a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f29687c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1(kotlin.coroutines.d dVar, i iVar) {
        super(2, dVar);
        this.f29687c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1 toingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1 = new ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1(dVar, this.f29687c);
        toingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1.b = obj;
        return toingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29686a;
        i iVar = this.f29687c;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.feature.auth.c cVar = iVar.M3;
            if (cVar == null) {
                Intrinsics.l("shellLoginUseCase");
                throw null;
            }
            kotlinx.coroutines.flow.g gVarB = cVar.b(new Integer(1));
            this.b = null;
            this.f29686a = 1;
            obj = kotlinx.coroutines.flow.i.t(gVarB, this);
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
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            n.w(ViewModelKt.getViewModelScope(iVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$1(null, iVar, (in.swiggy.android.tejas.h) fVar), 2);
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            n.w(ViewModelKt.getViewModelScope(iVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new ToingShellAccountFragmentViewModel$makeLogInWithSwiggyApiCall$lambda$0$$inlined$uiScope$2(null, iVar, (in.swiggy.android.tejas.g) fVar), 2);
        }
        return Unit.f87273a;
    }
}

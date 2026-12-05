package in.swiggy.android.irctc.fragment;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.koordinates.core.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.irctc.fragment.IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1", f = "IrctcFragmentViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55271a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f55272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f55273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ApiSource f55274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1(kotlin.coroutines.d dVar, d dVar2, e eVar, ApiSource apiSource) {
        super(2, dVar);
        this.f55272c = dVar2;
        this.f55273d = eVar;
        this.f55274e = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1 irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1 = new IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1(dVar, this.f55272c, this.f55273d, this.f55274e);
        irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1.b = obj;
        return irctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55271a;
        d dVar = this.f55272c;
        if (i2 == 0) {
            l.b(obj);
            u1 u1Var = dVar.A0;
            if (u1Var != null) {
                this.b = null;
                this.f55271a = 1;
                if (n.i(u1Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        dVar.A0 = n.w(ViewModelKt.getViewModelScope(dVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$0$$inlined$uiScope$1(null, dVar, this.f55273d, this.f55274e), 2);
        return Unit.f87273a;
    }
}

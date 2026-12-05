package in.swiggy.android.mvvm.aarch;

import androidx.compose.runtime.s0;
import androidx.databinding.n;
import in.swiggy.android.commons.utils.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.aarch.CoreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1", f = "CoreViewModel.kt", l = {157}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class CoreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57502a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f57503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f57504d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1(kotlin.coroutines.d dVar, Function1 function1, n nVar) {
        super(2, dVar);
        this.f57503c = function1;
        this.f57504d = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        CoreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1 coreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1 = new CoreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1(dVar, this.f57503c, this.f57504d);
        coreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1.b = obj;
        return coreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57502a;
        if (i2 == 0) {
            l.b(obj);
            this.b = null;
            this.f57502a = 1;
            m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(this));
            mVar.t();
            o oVar = new o(2, this.f57503c);
            n nVar = this.f57504d;
            nVar.z(oVar);
            mVar.v(new s0(18, nVar, oVar));
            if (mVar.s() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}

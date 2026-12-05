package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryLandingUseCase$showSnackBar$$inlined$ioScope$1", f = "DiscoveryLandingUseCase.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DiscoveryLandingUseCase$showSnackBar$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42639a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f42640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.snackbar.datamodels.g f42641d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryLandingUseCase$showSnackBar$$inlined$ioScope$1(kotlin.coroutines.d dVar, y yVar, in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        super(2, dVar);
        this.f42640c = yVar;
        this.f42641d = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryLandingUseCase$showSnackBar$$inlined$ioScope$1 discoveryLandingUseCase$showSnackBar$$inlined$ioScope$1 = new DiscoveryLandingUseCase$showSnackBar$$inlined$ioScope$1(dVar, this.f42640c, this.f42641d);
        discoveryLandingUseCase$showSnackBar$$inlined$ioScope$1.b = obj;
        return discoveryLandingUseCase$showSnackBar$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryLandingUseCase$showSnackBar$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42639a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = null;
            this.f42639a = 1;
            if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        y yVar = this.f42640c;
        if (yVar.C1) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryLandingUseCase$showSnackBar$lambda$1$$inlined$uiScope$1(null, yVar, this.f42641d), 2);
        }
        return Unit.f87273a;
    }
}

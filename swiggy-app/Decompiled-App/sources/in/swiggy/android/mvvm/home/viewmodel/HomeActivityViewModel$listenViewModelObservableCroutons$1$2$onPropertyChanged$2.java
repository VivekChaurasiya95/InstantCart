package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$listenViewModelObservableCroutons$1$2$onPropertyChanged$2", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$listenViewModelObservableCroutons$1$2$onPropertyChanged$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57776a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$listenViewModelObservableCroutons$1$2$onPropertyChanged$2(w wVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f57776a = wVar;
        this.b = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$listenViewModelObservableCroutons$1$2$onPropertyChanged$2(this.f57776a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$listenViewModelObservableCroutons$1$2$onPropertyChanged$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        w wVar = this.f57776a;
        boolean zK5 = wVar.K5();
        boolean z = this.b;
        if (zK5) {
            wVar.C5(z);
        } else if (!z) {
            wVar.C5(true);
        }
        wVar.G4();
        return Unit.f87273a;
    }
}

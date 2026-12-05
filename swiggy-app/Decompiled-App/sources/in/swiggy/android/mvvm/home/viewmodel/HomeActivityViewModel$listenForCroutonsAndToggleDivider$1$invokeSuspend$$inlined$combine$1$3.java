package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$listenForCroutonsAndToggleDivider$1$invokeSuspend$$inlined$combine$1$3", f = "HomeActivityViewModel.kt", l = {234}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/h;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Lkotlin/Array;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeActivityViewModel$listenForCroutonsAndToggleDivider$1$invokeSuspend$$inlined$combine$1$3 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57770a;
    public /* synthetic */ kotlinx.coroutines.flow.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f57771c;

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HomeActivityViewModel$listenForCroutonsAndToggleDivider$1$invokeSuspend$$inlined$combine$1$3 homeActivityViewModel$listenForCroutonsAndToggleDivider$1$invokeSuspend$$inlined$combine$1$3 = new HomeActivityViewModel$listenForCroutonsAndToggleDivider$1$invokeSuspend$$inlined$combine$1$3(3, (kotlin.coroutines.d) obj3);
        homeActivityViewModel$listenForCroutonsAndToggleDivider$1$invokeSuspend$$inlined$combine$1$3.b = (kotlinx.coroutines.flow.h) obj;
        homeActivityViewModel$listenForCroutonsAndToggleDivider$1$invokeSuspend$$inlined$combine$1$3.f57771c = (Object[]) obj2;
        return homeActivityViewModel$listenForCroutonsAndToggleDivider$1$invokeSuspend$$inlined$combine$1$3.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57770a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.h hVar = this.b;
            boolean z = false;
            for (in.swiggy.dls.componentkit.basecrouton.ui.c cVar : (in.swiggy.dls.componentkit.basecrouton.ui.c[]) this.f57771c) {
                cVar.getClass();
                if (cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) {
                    z = true;
                    break;
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.b = null;
            this.f57771c = null;
            this.f57770a = 1;
            if (hVar.emit(boolValueOf, this) == coroutineSingletons) {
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

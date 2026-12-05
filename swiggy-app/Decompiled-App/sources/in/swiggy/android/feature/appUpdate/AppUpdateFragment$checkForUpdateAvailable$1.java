package in.swiggy.android.feature.appUpdate;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.appUpdate.AppUpdateFragment$checkForUpdateAvailable$1", f = "AppUpdateFragment.kt", l = {153}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AppUpdateFragment$checkForUpdateAvailable$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47726a;
    public final /* synthetic */ AppUpdateFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppUpdateFragment$checkForUpdateAvailable$1(AppUpdateFragment appUpdateFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = appUpdateFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppUpdateFragment$checkForUpdateAvailable$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppUpdateFragment$checkForUpdateAvailable$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47726a;
        if (i2 == 0) {
            l.b(obj);
            AppUpdateFragment appUpdateFragment = this.b;
            kotlinx.coroutines.flow.d0 d0Var = ((in.swiggy.android.apputils.appUpdate.e) appUpdateFragment.v1().get()).f30286d;
            d dVar = new d(appUpdateFragment, 0);
            this.f47726a = 1;
            if (d0Var.f87958a.collect(dVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}

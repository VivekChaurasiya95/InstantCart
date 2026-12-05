package in.swiggy.android.composer.feature.onboarding.compose.otp;

import androidx.compose.ui.focus.j;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.onboarding.compose.otp.OTPViewKt$OtpView$3$1", f = "OTPView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OTPViewKt$OtpView$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f38046a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f2 f38047c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPViewKt$OtpView$3$1(boolean z, j jVar, f2 f2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38046a = z;
        this.b = jVar;
        this.f38047c = f2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OTPViewKt$OtpView$3$1(this.f38046a, this.b, this.f38047c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPViewKt$OtpView$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (!this.f38046a) {
            ((m) this.b).c(true);
            f2 f2Var = this.f38047c;
            if (f2Var != null) {
                ((j1) f2Var).a();
            }
        }
        return Unit.f87273a;
    }
}

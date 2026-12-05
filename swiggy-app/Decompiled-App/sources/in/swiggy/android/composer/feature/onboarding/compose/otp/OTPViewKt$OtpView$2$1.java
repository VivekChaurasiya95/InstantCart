package in.swiggy.android.composer.feature.onboarding.compose.otp;

import androidx.compose.runtime.h1;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.onboarding.compose.otp.OTPViewKt$OtpView$2$1", f = "OTPView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OTPViewKt$OtpView$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f38043a;
    public final /* synthetic */ f2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f38044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f38045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPViewKt$OtpView$2$1(r rVar, f2 f2Var, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38043a = rVar;
        this.b = f2Var;
        this.f38044c = h1Var;
        this.f38045d = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OTPViewKt$OtpView$2$1(this.f38043a, this.b, this.f38044c, this.f38045d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPViewKt$OtpView$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h1 h1Var = this.f38044c;
        if (!((Boolean) h1Var.getValue()).booleanValue() && ((Lifecycle.State) this.f38045d.getValue()).isAtLeast(Lifecycle.State.RESUMED)) {
            r.a(this.f38043a);
            f2 f2Var = this.b;
            if (f2Var != null) {
                ((j1) f2Var).b();
            }
            h1Var.setValue(Boolean.TRUE);
        }
        return Unit.f87273a;
    }
}

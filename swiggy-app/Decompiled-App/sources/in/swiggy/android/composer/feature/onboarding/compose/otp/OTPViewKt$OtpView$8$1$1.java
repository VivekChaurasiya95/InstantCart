package in.swiggy.android.composer.feature.onboarding.compose.otp;

import androidx.compose.runtime.h1;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import com.facebook.appevents.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.ranges.r;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.onboarding.compose.otp.OTPViewKt$OtpView$8$1$1", f = "OTPView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OTPViewKt$OtpView$8$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38048a;
    public final /* synthetic */ h1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPViewKt$OtpView$8$1$1(h1 h1Var, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38048a = str;
        this.b = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OTPViewKt$OtpView$8$1$1(this.b, this.f38048a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPViewKt$OtpView$8$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h1 h1Var = this.b;
        long j2 = ((y) h1Var.getValue()).b;
        String str = this.f38048a;
        int length = str.length();
        int i2 = a1.f8308c;
        long jE = j.e(r.d((int) (j2 >> 32), 0, length), r.d((int) (j2 & 4294967295L), 0, length));
        if (!Intrinsics.e(((y) h1Var.getValue()).f8540a.b, str) || !a1.b(((y) h1Var.getValue()).b, jE)) {
            h1Var.setValue(new y(4, str, jE));
        }
        return Unit.f87273a;
    }
}

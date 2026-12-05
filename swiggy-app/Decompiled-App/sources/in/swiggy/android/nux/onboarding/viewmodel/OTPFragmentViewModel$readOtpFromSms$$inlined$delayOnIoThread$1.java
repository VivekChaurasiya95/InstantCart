package in.swiggy.android.nux.onboarding.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1", f = "OTPFragmentViewModel.kt", l = {145}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class OTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60958a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.nux.loginsignup.ui.otp.f f60959c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1(in.swiggy.android.nux.loginsignup.ui.otp.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f60959c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        OTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1 oTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1 = new OTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1(this.f60959c, dVar);
        oTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1.b = obj;
        return oTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60958a;
        if (i2 == 0) {
            l.b(obj);
            this.b = d0Var;
            this.f60958a = 1;
            if (n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        this.f60959c.t4("Sms-automatic");
        return Unit.f87273a;
    }
}

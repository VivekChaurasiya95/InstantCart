package in.swiggy.android.nux.viewmodels.loginsignup;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$pollCallVerificationStatus$1", f = "ForgotPasswordOTPViewModel.kt", l = {1307, 1321}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ForgotPasswordOTPViewModel$pollCallVerificationStatus$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61036a;
    public final /* synthetic */ coil.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f61037c;

    /* JADX INFO: renamed from: in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$1", f = "ForgotPasswordOTPViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n f61038a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(n nVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f61038a = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f61038a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            n nVar = this.f61038a;
            nVar.C4(nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_failed_error_message), true);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordOTPViewModel$pollCallVerificationStatus$1(coil.f fVar, n nVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f61037c = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ForgotPasswordOTPViewModel$pollCallVerificationStatus$1(this.b, this.f61037c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForgotPasswordOTPViewModel$pollCallVerificationStatus$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (kotlinx.coroutines.n.D(r9, r1, r8) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61036a;
        n nVar = this.f61037c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1 forgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1 = new ForgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1(this.b, nVar, null);
            this.f61036a = 1;
            obj = f0.h(90000L, forgotPasswordOTPViewModel$pollCallVerificationStatus$1$jobWithTimeout$1, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        if (((Unit) obj) == null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(nVar, null);
            this.f61036a = 2;
        }
        return Unit.f87273a;
    }
}

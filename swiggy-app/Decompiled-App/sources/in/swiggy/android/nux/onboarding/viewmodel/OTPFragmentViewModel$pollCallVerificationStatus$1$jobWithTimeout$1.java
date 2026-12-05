package in.swiggy.android.nux.onboarding.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1", f = "OTPFragmentViewModel.kt", l = {1435}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60948a;
    public final /* synthetic */ coil.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.nux.loginsignup.ui.otp.f f60949c;

    /* JADX INFO: renamed from: in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1", f = "OTPFragmentViewModel.kt", l = {1440}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b0 f60950a;
        public j b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f60951c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f60952d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f60953e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f60954f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ coil.f f60955g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.nux.loginsignup.ui.otp.f f60956h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(coil.f fVar, in.swiggy.android.nux.loginsignup.ui.otp.f fVar2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f60955g = fVar;
            this.f60956h = fVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f60955g, this.f60956h, dVar);
            anonymousClass1.f60954f = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002f  */
        /* JADX WARN: Code duplicated, block: B:12:0x004c A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004a -> B:13:0x004d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = r10.f60954f
                kotlinx.coroutines.d0 r0 = (kotlinx.coroutines.d0) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r10.f60953e
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L20
                if (r2 != r4) goto L1a
                int r2 = r10.f60952d
                int r5 = r10.f60951c
                in.swiggy.android.nux.onboarding.viewmodel.j r6 = r10.b
                kotlinx.coroutines.b0 r7 = r10.f60950a
                kotlin.l.b(r11)
                goto L4d
            L1a:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.e.f(r10)
                return r3
            L20:
                kotlin.l.b(r11)
                r11 = 0
                r2 = 45
                coil.f r5 = r10.f60955g
                in.swiggy.android.nux.loginsignup.ui.otp.f r6 = r10.f60956h
                r7 = r5
                r5 = r2
                r2 = r11
            L2d:
                if (r2 >= r5) goto L4f
                in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1$1$1 r11 = new in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1$1$1$1
                r11.<init>(r6, r3)
                r8 = 2
                kotlinx.coroutines.n.w(r0, r7, r3, r11, r8)
                r10.f60954f = r0
                r10.f60950a = r7
                r10.b = r6
                r10.f60951c = r5
                r10.f60952d = r2
                r10.f60953e = r4
                r8 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r11 = kotlinx.coroutines.n.l(r8, r10)
                if (r11 != r1) goto L4d
                return r1
            L4d:
                int r2 = r2 + r4
                goto L2d
            L4f:
                kotlin.Unit r10 = kotlin.Unit.f87273a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1(coil.f fVar, in.swiggy.android.nux.loginsignup.ui.otp.f fVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f60949c = fVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1(this.b, this.f60949c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPFragmentViewModel$pollCallVerificationStatus$1$jobWithTimeout$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60948a;
        if (i2 == 0) {
            l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f60949c, null);
            this.f60948a = 1;
            if (n.A(anonymousClass1, this) == coroutineSingletons) {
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

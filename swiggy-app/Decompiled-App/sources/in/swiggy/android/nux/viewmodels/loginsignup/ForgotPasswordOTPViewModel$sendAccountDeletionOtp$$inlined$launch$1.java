package in.swiggy.android.nux.viewmodels.loginsignup;

import in.swiggy.android.tejas.feature.user.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.viewmodels.loginsignup.ForgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1", f = "ForgotPasswordOTPViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ForgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61055a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f61056c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1(n nVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f61056c = nVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ForgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1 forgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1 = new ForgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1(this.f61056c, dVar);
        forgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1.b = obj;
        return forgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForgotPasswordOTPViewModel$sendAccountDeletionOtp$$inlined$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61055a;
        int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            n nVar = this.f61056c;
            r rVar = nVar.C0;
            if (rVar == null) {
                Intrinsics.l("userDeleteCheckUserCase");
                throw null;
            }
            kotlinx.coroutines.flow.g gVarB = rVar.b(new Integer(1));
            k kVar = new k(nVar, i3);
            this.b = null;
            this.f61055a = 1;
            if (gVarB.collect(kVar, this) == coroutineSingletons) {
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

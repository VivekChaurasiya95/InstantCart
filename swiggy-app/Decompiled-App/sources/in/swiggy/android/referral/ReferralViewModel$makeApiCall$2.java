package in.swiggy.android.referral;

import androidx.compose.runtime.w2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ReferralViewModel$makeApiCall$2", f = "ReferralViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSyncReferralData;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralViewModel$makeApiCall$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62545a;
    public final /* synthetic */ a0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralViewModel$makeApiCall$2(a0 a0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = a0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ReferralViewModel$makeApiCall$2 referralViewModel$makeApiCall$2 = new ReferralViewModel$makeApiCall$2(this.b, dVar);
        referralViewModel$makeApiCall$2.f62545a = obj;
        return referralViewModel$makeApiCall$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralViewModel$makeApiCall$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f62545a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        a0 a0Var = this.b;
        ((w2) a0Var.u).setValue(Boolean.FALSE);
        if (fVar == null) {
            a0Var.W3(null);
        } else if (fVar instanceof in.swiggy.android.tejas.h) {
            a0Var.p4((in.swiggy.android.tejas.h) fVar);
            if (Intrinsics.e(a0Var.v.getType(), ContactPermissionState.GRANTED.getType())) {
                if (a0Var.b.f62636c != null) {
                    a0Var.w4();
                } else {
                    a0Var.D4();
                }
            }
        } else if (fVar instanceof in.swiggy.android.tejas.g) {
            a0Var.n = new ArrayList();
            a0Var.W3(((in.swiggy.android.tejas.g) fVar).a());
        } else {
            a0Var.W3(null);
        }
        return Unit.f87273a;
    }
}

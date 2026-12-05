package in.swiggy.android.referral;

import androidx.compose.runtime.w2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ReferralViewModel$makePhoneNoPostApiCall$1$2", f = "ReferralViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/referral/model/b;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralViewModel$makePhoneNoPostApiCall$1$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62547a;
    public final /* synthetic */ a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f62548c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralViewModel$makePhoneNoPostApiCall$1$2(a0 a0Var, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = a0Var;
        this.f62548c = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ReferralViewModel$makePhoneNoPostApiCall$1$2 referralViewModel$makePhoneNoPostApiCall$1$2 = new ReferralViewModel$makePhoneNoPostApiCall$1$2(this.b, this.f62548c, dVar);
        referralViewModel$makePhoneNoPostApiCall$1$2.f62547a = obj;
        return referralViewModel$makePhoneNoPostApiCall$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralViewModel$makePhoneNoPostApiCall$1$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f62547a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        a0 a0Var = this.b;
        if (z) {
            in.swiggy.android.tejas.feature.referral.model.b bVar = (in.swiggy.android.tejas.feature.referral.model.b) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            if (bVar != null) {
                d.p2(a0Var, bVar, this.f62548c, new x(a0Var, 10), new x(a0Var, 11), false, null, 48);
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            String string = a0Var.R3().getString(in.swiggy.android.composer.d.oh_something_went_wrong);
            String string2 = a0Var.R3().getString(in.swiggy.android.composer.d.just_a_blip);
            String string3 = a0Var.R3().getString(in.swiggy.android.composer.d.retry);
            ((w2) a0Var.f62573g).setValue(new in.swiggy.android.composer.feature.referral.data.g(new in.swiggy.android.composer.feature.referral.data.l(string, string2, string3, new y(0, a0Var, string, string2), new u(a0Var, string, string2, string3, 1))));
        }
        return Unit.f87273a;
    }
}

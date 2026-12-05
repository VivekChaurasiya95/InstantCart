package in.swiggy.android.referral;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ReferralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2", f = "ReferralSearchViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/referral/model/b;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62534a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f62535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnapshotStateList f62536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f62537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f62538f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2(c0 c0Var, List list, SnapshotStateList snapshotStateList, h1 h1Var, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f62535c = list;
        this.f62536d = snapshotStateList;
        this.f62537e = h1Var;
        this.f62538f = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ReferralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2 referralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2 = new ReferralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2(this.b, this.f62535c, this.f62536d, this.f62537e, this.f62538f, dVar);
        referralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2.f62534a = obj;
        return referralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralSearchViewModel$makePhoneNoPostApiCallForSearch$1$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f62534a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        c0.L3(this.b, fVar, this.f62535c, null, this.f62536d, this.f62537e, this.f62538f, 4);
        return Unit.f87273a;
    }
}

package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.ReferralSearchScreenViewKt$ReferralSearchScreenView$1$3$1", f = "ReferralSearchScreenView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralSearchScreenViewKt$ReferralSearchScreenView$1$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f38333a;
    public final /* synthetic */ kotlin.jvm.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnapshotStateList f38334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f38335d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralSearchScreenViewKt$ReferralSearchScreenView$1$3$1(h1 h1Var, kotlin.jvm.functions.c cVar, SnapshotStateList snapshotStateList, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38333a = h1Var;
        this.b = cVar;
        this.f38334c = snapshotStateList;
        this.f38335d = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReferralSearchScreenViewKt$ReferralSearchScreenView$1$3$1(this.f38333a, this.b, this.f38334c, this.f38335d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralSearchScreenViewKt$ReferralSearchScreenView$1$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        h1 h1Var = this.f38333a;
        boolean zV0 = com.google.android.play.core.appupdate.b.v0((String) h1Var.getValue());
        h1 h1Var2 = this.f38335d;
        if (zV0) {
            this.b.invoke(this.f38334c, h1Var2, h1Var.getValue());
        } else {
            h1Var2.setValue(in.swiggy.android.composer.feature.referral.data.h.f38225a);
        }
        return Unit.f87273a;
    }
}

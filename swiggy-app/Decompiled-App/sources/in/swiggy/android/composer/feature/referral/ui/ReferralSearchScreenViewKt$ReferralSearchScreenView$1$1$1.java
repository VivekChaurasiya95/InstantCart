package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import in.swiggy.android.composer.feature.referral.data.e1;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.ReferralSearchScreenViewKt$ReferralSearchScreenView$1$1$1", f = "ReferralSearchScreenView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralSearchScreenViewKt$ReferralSearchScreenView$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f38331a;
    public final /* synthetic */ SnapshotStateList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnapshotStateList f38332c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralSearchScreenViewKt$ReferralSearchScreenView$1$1$1(e1 e1Var, SnapshotStateList snapshotStateList, SnapshotStateList snapshotStateList2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38331a = e1Var;
        this.b = snapshotStateList;
        this.f38332c = snapshotStateList2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReferralSearchScreenViewKt$ReferralSearchScreenView$1$1$1(this.f38331a, this.b, this.f38332c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralSearchScreenViewKt$ReferralSearchScreenView$1$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Collection collection;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        e1 e1Var = this.f38331a;
        if (e1Var == null || (collection = e1Var.f38209l) == null) {
            collection = EmptyList.f87280a;
        }
        Collection collection2 = collection;
        this.b.addAll(collection2);
        this.f38332c.addAll(collection2);
        return Unit.f87273a;
    }
}

package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.y2;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.ReferralSearchScreenViewKt$ReferralSearchScreenView$1$4$1", f = "ReferralSearchScreenView.kt", l = {157}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralSearchScreenViewKt$ReferralSearchScreenView$1$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38336a;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f38337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f38338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f38339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f38340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnapshotStateList f38341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnapshotStateList f38342h;

    /* JADX INFO: renamed from: in.swiggy.android.composer.feature.referral.ui.ReferralSearchScreenViewKt$ReferralSearchScreenView$1$4$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.ReferralSearchScreenViewKt$ReferralSearchScreenView$1$4$1$2", f = "ReferralSearchScreenView.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", FirebaseAnalytics.Param.INDEX, ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Integer, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f38343a;
        public final /* synthetic */ h1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h1 f38344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ y2 f38345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.functions.c f38346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ SnapshotStateList f38347f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ SnapshotStateList f38348g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(h1 h1Var, h1 h1Var2, y2 y2Var, kotlin.jvm.functions.c cVar, SnapshotStateList snapshotStateList, SnapshotStateList snapshotStateList2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = h1Var;
            this.f38344c = h1Var2;
            this.f38345d = y2Var;
            this.f38346e = cVar;
            this.f38347f = snapshotStateList;
            this.f38348g = snapshotStateList2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.b, this.f38344c, this.f38345d, this.f38346e, this.f38347f, this.f38348g, dVar);
            anonymousClass2.f38343a = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Integer) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer num = (Integer) this.f38343a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            h1 h1Var = this.b;
            if (!Intrinsics.e(h1Var.getValue(), in.swiggy.android.composer.feature.referral.data.d.f38179a) && com.google.android.play.core.appupdate.b.t0((String) this.f38344c.getValue()) && num != null && num.intValue() >= ((List) this.f38345d.getValue()).size() - 5) {
                this.f38346e.invoke(this.f38347f, this.f38348g, h1Var);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralSearchScreenViewKt$ReferralSearchScreenView$1$4$1(androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, h1 h1Var2, y2 y2Var, kotlin.jvm.functions.c cVar, SnapshotStateList snapshotStateList, SnapshotStateList snapshotStateList2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = d0Var;
        this.f38337c = h1Var;
        this.f38338d = h1Var2;
        this.f38339e = y2Var;
        this.f38340f = cVar;
        this.f38341g = snapshotStateList;
        this.f38342h = snapshotStateList2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReferralSearchScreenViewKt$ReferralSearchScreenView$1$4$1(this.b, this.f38337c, this.f38338d, this.f38339e, this.f38340f, this.f38341g, this.f38342h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralSearchScreenViewKt$ReferralSearchScreenView$1$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f38336a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.lazy.e(this.b, 14));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f38337c, this.f38338d, this.f38339e, this.f38340f, this.f38341g, this.f38342h, null);
            this.f38336a = 1;
            if (kotlinx.coroutines.flow.i.h(f0VarY, anonymousClass2, this) == coroutineSingletons) {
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

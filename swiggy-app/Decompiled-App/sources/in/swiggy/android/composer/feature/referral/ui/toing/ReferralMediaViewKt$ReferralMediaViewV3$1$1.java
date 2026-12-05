package in.swiggy.android.composer.feature.referral.ui.toing;

import androidx.compose.runtime.y2;
import in.swiggy.android.composer.feature.referral.data.j0;
import in.swiggy.android.composer.feature.referral.data.m0;
import in.swiggy.android.referral.k0;
import in.swiggy.android.referral.l0;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.toing.ReferralMediaViewKt$ReferralMediaViewV3$1$1", f = "ReferralMediaView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralMediaViewKt$ReferralMediaViewV3$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f38607a;
    public final /* synthetic */ y2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralMediaViewKt$ReferralMediaViewV3$1$1(k0 k0Var, y2 y2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38607a = k0Var;
        this.b = y2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReferralMediaViewKt$ReferralMediaViewV3$1$1(this.f38607a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralMediaViewKt$ReferralMediaViewV3$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        l0 l0Var = this.f38607a.f62616a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (((m0) this.b.getValue()) instanceof j0) {
            l0Var.e4("share-ticket");
            HashMap map = new HashMap();
            map.put("rive_status", "fallback");
            l0Var.y.a("rive_asset_loading", map);
        }
        return Unit.f87273a;
    }
}

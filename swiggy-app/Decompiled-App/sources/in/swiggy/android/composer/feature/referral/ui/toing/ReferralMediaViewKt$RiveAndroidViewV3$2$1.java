package in.swiggy.android.composer.feature.referral.ui.toing;

import app.rive.ViewModelInstance;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.toing.ReferralMediaViewKt$RiveAndroidViewV3$2$1", f = "ReferralMediaView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralMediaViewKt$RiveAndroidViewV3$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.rive.p f38610a;
    public final /* synthetic */ ViewModelInstance b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralMediaViewKt$RiveAndroidViewV3$2$1(in.swiggy.android.rive.p pVar, ViewModelInstance viewModelInstance, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38610a = pVar;
        this.b = viewModelInstance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReferralMediaViewKt$RiveAndroidViewV3$2$1(this.f38610a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralMediaViewKt$RiveAndroidViewV3$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        for (Pair pair : this.f38610a.f62951j) {
            this.b.setString((String) pair.f87263a, (String) pair.b);
        }
        return Unit.f87273a;
    }
}

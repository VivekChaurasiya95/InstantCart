package in.swiggy.android.discovery.contextualtrigger.triggers;

import android.animation.ValueAnimator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.contextualtrigger.triggers.FloatyCartOffsetHandler$animateTo$1", f = "FloatyCartOffsetHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatyCartOffsetHandler$animateTo$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f41696a;
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatyCartOffsetHandler$animateTo$1(k kVar, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f41696a = kVar;
        this.b = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatyCartOffsetHandler$animateTo$1(this.f41696a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatyCartOffsetHandler$animateTo$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        k kVar = this.f41696a;
        ValueAnimator valueAnimator = kVar.f41751j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = kVar.f41752k;
        int i3 = this.b;
        if (i3 == i2) {
            return Unit.f87273a;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i3);
        valueAnimatorOfInt.setDuration(kVar.f41747f);
        valueAnimatorOfInt.addUpdateListener(new androidx.camera.view.l(kVar, 7));
        valueAnimatorOfInt.addListener(new androidx.appcompat.widget.c(kVar, 10));
        valueAnimatorOfInt.start();
        kVar.f41751j = valueAnimatorOfInt;
        return Unit.f87273a;
    }
}

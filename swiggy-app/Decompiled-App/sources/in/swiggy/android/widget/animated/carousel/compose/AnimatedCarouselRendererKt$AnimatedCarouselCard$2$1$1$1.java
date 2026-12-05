package in.swiggy.android.widget.animated.carousel.compose;

import android.view.Surface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.animated.carousel.compose.AnimatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1", f = "AnimatedCarouselRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/r;", "Landroid/view/Surface;", "surface", "", "<unused var>", "", "<anonymous>", "(Landroidx/compose/foundation/r;Landroid/view/Surface;II)V"}, k = 3, mv = {2, 2, 0})
final class AnimatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1 extends SuspendLambda implements kotlin.jvm.functions.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ androidx.compose.foundation.r f68768a;
    public /* synthetic */ Surface b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.r f68769c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1(com.google.android.exoplayer2.r rVar, kotlin.coroutines.d dVar) {
        super(5, dVar);
        this.f68769c = rVar;
    }

    @Override // kotlin.jvm.functions.e
    public final Object c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ((Number) obj3).intValue();
        ((Number) obj4).intValue();
        AnimatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1 animatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1 = new AnimatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1(this.f68769c, (kotlin.coroutines.d) obj5);
        animatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1.f68768a = (androidx.compose.foundation.r) obj;
        animatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1.b = (Surface) obj2;
        return animatedCarouselRendererKt$AnimatedCarouselCard$2$1$1$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.foundation.r rVar = this.f68768a;
        Surface surface = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        com.google.android.exoplayer2.r rVar2 = this.f68769c;
        rVar2.d(surface);
        rVar.f4453a.f4478d = new h(rVar2, 1);
        return Unit.f87273a;
    }
}

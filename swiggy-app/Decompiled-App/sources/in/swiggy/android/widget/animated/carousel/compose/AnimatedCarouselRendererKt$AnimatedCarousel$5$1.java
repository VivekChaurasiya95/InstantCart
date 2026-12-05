package in.swiggy.android.widget.animated.carousel.compose;

import androidx.compose.runtime.h1;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.animated.carousel.compose.AnimatedCarouselRendererKt$AnimatedCarousel$5$1", f = "AnimatedCarouselRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AnimatedCarouselRendererKt$AnimatedCarousel$5$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68756a;
    public final /* synthetic */ com.google.android.exoplayer2.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f68757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f68758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedCarouselRendererKt$AnimatedCarousel$5$1(String str, com.google.android.exoplayer2.r rVar, boolean z, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f68756a = str;
        this.b = rVar;
        this.f68757c = z;
        this.f68758d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AnimatedCarouselRendererKt$AnimatedCarousel$5$1(this.f68756a, this.b, this.f68757c, this.f68758d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimatedCarouselRendererKt$AnimatedCarousel$5$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        v0 v0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        String str = this.f68756a;
        boolean zT = StringsKt.T(str);
        h1 h1Var = this.f68758d;
        com.google.android.exoplayer2.r rVar = this.b;
        if (zT) {
            rVar.stop();
            h1Var.setValue(Boolean.FALSE);
            return Unit.f87273a;
        }
        x0 x0VarI = rVar.i();
        if (!String.valueOf((x0VarI == null || (v0Var = x0VarI.b) == null) ? null : v0Var.f19772a).equals(str)) {
            h1Var.setValue(Boolean.FALSE);
            rVar.G(x0.b(str));
            rVar.b();
        }
        rVar.v(this.f68757c);
        return Unit.f87273a;
    }
}

package in.swiggy.android.mxn.feature.dineout.featureAds.ui;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.mxn.feature.dineout.featureAds.ui.AnimatedFeaturedDineoutWidget$initializeAutoScroll$1", f = "AnimatedFeaturedWidget.kt", l = {397, 402}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AnimatedFeaturedDineoutWidget$initializeAutoScroll$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58585a;
    public final /* synthetic */ Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AnimatedFeaturedDineoutWidget f58586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f58587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f58588e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedFeaturedDineoutWidget$initializeAutoScroll$1(Long l2, AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget, int i2, long j2, d dVar) {
        super(2, dVar);
        this.b = l2;
        this.f58586c = animatedFeaturedDineoutWidget;
        this.f58587d = i2;
        this.f58588e = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new AnimatedFeaturedDineoutWidget$initializeAutoScroll$1(this.b, this.f58586c, this.f58587d, this.f58588e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimatedFeaturedDineoutWidget$initializeAutoScroll$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (kotlinx.coroutines.n.l(r6, r8) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (kotlinx.coroutines.n.l(r8.f58588e, r8) == r0) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0046 -> B:23:0x0049). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58585a;
        int i3 = this.f58587d;
        AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget = this.f58586c;
        if (i2 == 0) {
            l.b(obj);
            Long l2 = this.b;
            if (l2 != null && animatedFeaturedDineoutWidget.f58579g < i3) {
                long jLongValue = l2.longValue();
                this.f58585a = 1;
            } else {
                if (animatedFeaturedDineoutWidget.f58579g >= i3) {
                    return Unit.f87273a;
                }
                this.f58585a = 2;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        AnimatedFeaturedDineoutWidget.n(animatedFeaturedDineoutWidget);
        if (animatedFeaturedDineoutWidget.f58579g >= i3) {
            return Unit.f87273a;
        }
        this.f58585a = 2;
        AnimatedFeaturedDineoutWidget.n(animatedFeaturedDineoutWidget);
        if (animatedFeaturedDineoutWidget.f58579g >= i3) {
            return Unit.f87273a;
        }
        this.f58585a = 2;
    }
}

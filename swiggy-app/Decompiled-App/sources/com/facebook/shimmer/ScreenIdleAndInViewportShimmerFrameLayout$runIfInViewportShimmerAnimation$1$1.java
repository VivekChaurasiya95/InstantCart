package com.facebook.shimmer;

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
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@c(c = "com.facebook.shimmer.ScreenIdleAndInViewportShimmerFrameLayout$runIfInViewportShimmerAnimation$1$1", f = "ScreenIdleAndInViewportShimmerFrameLayout.kt", l = {129}, m = "invokeSuspend", v = 1)
public final class ScreenIdleAndInViewportShimmerFrameLayout$runIfInViewportShimmerAnimation$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {
    int label;
    final /* synthetic */ ScreenIdleAndInViewportShimmerFrameLayout this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenIdleAndInViewportShimmerFrameLayout$runIfInViewportShimmerAnimation$1$1(ScreenIdleAndInViewportShimmerFrameLayout screenIdleAndInViewportShimmerFrameLayout, d<? super ScreenIdleAndInViewportShimmerFrameLayout$runIfInViewportShimmerAnimation$1$1> dVar) {
        super(2, dVar);
        this.this$0 = screenIdleAndInViewportShimmerFrameLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d<Unit> create(Object obj, d<?> dVar) {
        return new ScreenIdleAndInViewportShimmerFrameLayout$runIfInViewportShimmerAnimation$1$1(this.this$0, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(d0 d0Var, d<? super Unit> dVar) {
        return ((ScreenIdleAndInViewportShimmerFrameLayout$runIfInViewportShimmerAnimation$1$1) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            long j2 = this.this$0.animationDelayIfScreenIdle;
            this.label = 1;
            if (n.l(j2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        if (!this.this$0.isVisibleInViewport()) {
            return Unit.f87273a;
        }
        this.this$0.isShimmerVisible = true;
        this.this$0.startShimmer();
        ScreenIdleAndInViewportShimmerInterface callBackInterface = this.this$0.getCallBackInterface();
        if (callBackInterface != null) {
            callBackInterface.doOnShimmerAnimationStarted();
        }
        return Unit.f87273a;
    }
}

package com.swiggy.android.dw.renderer.view.ui.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.view.ui.view.VideoView$startTimerAndSetDurationText$1", f = "VideoView.kt", l = {350}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VideoView$startTimerAndSetDurationText$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25744a;
    public final /* synthetic */ s b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoView$startTimerAndSetDurationText$1(s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VideoView$startTimerAndSetDurationText$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoView$startTimerAndSetDurationText$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x001f -> B:12:0x0022). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0035
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.f25744a
            r2 = 1
            if (r1 == 0) goto L14
            if (r1 != r2) goto Ld
            kotlin.l.b(r6)
            goto L22
        Ld:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r5)
            r5 = 0
            return r5
        L14:
            kotlin.l.b(r6)
        L17:
            r5.f25744a = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = kotlinx.coroutines.n.l(r3, r5)
            if (r6 != r0) goto L22
            return r0
        L22:
            com.swiggy.android.dw.renderer.view.ui.view.s r6 = r5.b
            com.swiggy.android.dw.renderer.view.utils.video.c r1 = r6.f25790m
            com.swiggy.android.dw.renderer.view.ui.view.l r3 = r6.f25784g
            if (r3 == 0) goto L35
            com.google.android.exoplayer2.o1 r3 = r3.getPlayer()
            if (r3 == 0) goto L35
            long r3 = r3.q0()
            goto L37
        L35:
            r3 = 0
        L37:
            r1.f25837a = r3
            com.swiggy.android.dw.renderer.view.ui.view.q r6 = r6.f25785h
            if (r6 == 0) goto L17
            r6.g()
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.android.dw.renderer.view.ui.view.VideoView$startTimerAndSetDurationText$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

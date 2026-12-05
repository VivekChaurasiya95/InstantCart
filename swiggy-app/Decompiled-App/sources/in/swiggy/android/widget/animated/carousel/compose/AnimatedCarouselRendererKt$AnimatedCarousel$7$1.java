package in.swiggy.android.widget.animated.carousel.compose;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.animated.carousel.compose.AnimatedCarouselRendererKt$AnimatedCarousel$7$1", f = "AnimatedCarouselRenderer.kt", l = {296}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AnimatedCarouselRendererKt$AnimatedCarousel$7$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68760a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f68762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f68763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.r f68764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1 f68765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f68766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ HashMap f68767i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedCarouselRendererKt$AnimatedCarousel$7$1(boolean z, HashMap map, com.google.android.exoplayer2.r rVar, g1 g1Var, h1 h1Var, HashMap map2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f68762d = z;
        this.f68763e = map;
        this.f68764f = rVar;
        this.f68765g = g1Var;
        this.f68766h = h1Var;
        this.f68767i = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AnimatedCarouselRendererKt$AnimatedCarousel$7$1(this.f68762d, this.f68763e, this.f68764f, this.f68765g, this.f68766h, this.f68767i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimatedCarouselRendererKt$AnimatedCarousel$7$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003b -> B:16:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x005b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r14.f68761c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L12
            long r4 = r14.b
            int r1 = r14.f68760a
            kotlin.l.b(r15)
            goto L3e
        L12:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r14)
            return r2
        L18:
            kotlin.l.b(r15)
            boolean r15 = r14.f68762d
            if (r15 != 0) goto L22
            kotlin.Unit r14 = kotlin.Unit.f87273a
            return r14
        L22:
            androidx.compose.runtime.g1 r15 = r14.f68765g
            androidx.compose.runtime.s2 r15 = (androidx.compose.runtime.s2) r15
            int r15 = r15.i()
            long r4 = android.os.SystemClock.elapsedRealtime()
            r1 = r15
        L2f:
            r14.f68760a = r1
            r14.b = r4
            r14.f68761c = r3
            r6 = 250(0xfa, double:1.235E-321)
            java.lang.Object r15 = kotlinx.coroutines.n.l(r6, r14)
            if (r15 != r0) goto L3e
            return r0
        L3e:
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r4 = r6 - r4
            androidx.compose.runtime.h1 r15 = r14.f68766h
            java.lang.Object r15 = r15.getValue()
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            if (r15 == r1) goto L55
            kotlin.Unit r14 = kotlin.Unit.f87273a
            return r14
        L55:
            r8 = 0
            int r15 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r15 <= 0) goto L7e
            java.lang.Integer r15 = new java.lang.Integer
            r15.<init>(r1)
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r1)
            java.util.HashMap r11 = r14.f68763e
            java.lang.Object r10 = r11.get(r10)
            java.lang.Long r10 = (java.lang.Long) r10
            if (r10 == 0) goto L74
            long r12 = r10.longValue()
            goto L75
        L74:
            r12 = r8
        L75:
            long r12 = r12 + r4
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r12)
            r11.put(r15, r4)
        L7e:
            com.google.android.exoplayer2.r r15 = r14.f68764f
            long r4 = r15.getDuration()
            java.lang.Long r15 = new java.lang.Long
            r15.<init>(r4)
            long r4 = r15.longValue()
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 <= 0) goto L92
            goto L93
        L92:
            r15 = r2
        L93:
            if (r15 == 0) goto La8
            long r4 = r15.longValue()
            java.lang.Integer r15 = new java.lang.Integer
            r15.<init>(r1)
            java.lang.Long r8 = new java.lang.Long
            r8.<init>(r4)
            java.util.HashMap r4 = r14.f68767i
            r4.put(r15, r8)
        La8:
            r4 = r6
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.animated.carousel.compose.AnimatedCarouselRendererKt$AnimatedCarousel$7$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

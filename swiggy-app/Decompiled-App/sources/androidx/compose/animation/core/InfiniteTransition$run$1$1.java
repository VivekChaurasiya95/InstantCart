package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", f = "InfiniteTransition.kt", l = {172, 193}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class InfiniteTransition$run$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$FloatRef f2403a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f2405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f2406e;

    /* JADX INFO: renamed from: androidx.compose.animation.core.InfiniteTransition$run$1$1$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", f = "InfiniteTransition.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass3 extends SuspendLambda implements Function2<Float, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ float f2407a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, dVar);
            anonymousClass3.f2407a = ((Number) obj).floatValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create(Float.valueOf(((Number) obj).floatValue()), (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(this.f2407a > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniteTransition$run$1$1(androidx.compose.runtime.h1 h1Var, i0 i0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f2405d = h1Var;
        this.f2406e = i0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InfiniteTransition$run$1$1 infiniteTransition$run$1$1 = new InfiniteTransition$run$1$1(this.f2405d, this.f2406e, dVar);
        infiniteTransition$run$1$1.f2404c = obj;
        return infiniteTransition$run$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InfiniteTransition$run$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d A[PHI: r9 r10
  0x003d: PHI (r9v2 kotlin.jvm.internal.Ref$FloatRef) = 
  (r9v0 kotlin.jvm.internal.Ref$FloatRef)
  (r9v1 kotlin.jvm.internal.Ref$FloatRef)
  (r9v1 kotlin.jvm.internal.Ref$FloatRef)
  (r9v4 kotlin.jvm.internal.Ref$FloatRef)
 binds: [B:10:0x002b, B:15:0x0059, B:17:0x0073, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]
  0x003d: PHI (r10v2 kotlinx.coroutines.d0) = 
  (r10v0 kotlinx.coroutines.d0)
  (r10v1 kotlinx.coroutines.d0)
  (r10v1 kotlinx.coroutines.d0)
  (r10v4 kotlinx.coroutines.d0)
 binds: [B:10:0x002b, B:15:0x0059, B:17:0x0073, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0054 A[PHI: r9 r10
  0x0054: PHI (r9v1 kotlin.jvm.internal.Ref$FloatRef) = (r9v2 kotlin.jvm.internal.Ref$FloatRef), (r9v3 kotlin.jvm.internal.Ref$FloatRef) binds: [B:12:0x0051, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]
  0x0054: PHI (r10v1 kotlinx.coroutines.d0) = (r10v2 kotlinx.coroutines.d0), (r10v3 kotlinx.coroutines.d0) binds: [B:12:0x0051, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0059 -> B:11:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0073 -> B:11:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.b
            r2 = 0
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L2b
            if (r1 == r3) goto L1f
            if (r1 != r4) goto L19
            kotlin.jvm.internal.Ref$FloatRef r1 = r12.f2403a
            java.lang.Object r5 = r12.f2404c
            kotlinx.coroutines.d0 r5 = (kotlinx.coroutines.d0) r5
            kotlin.l.b(r13)
            r9 = r1
            r10 = r5
            goto L3d
        L19:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r12)
            return r2
        L1f:
            kotlin.jvm.internal.Ref$FloatRef r1 = r12.f2403a
            java.lang.Object r5 = r12.f2404c
            kotlinx.coroutines.d0 r5 = (kotlinx.coroutines.d0) r5
            kotlin.l.b(r13)
            r9 = r1
            r10 = r5
            goto L54
        L2b:
            kotlin.l.b(r13)
            java.lang.Object r13 = r12.f2404c
            kotlinx.coroutines.d0 r13 = (kotlinx.coroutines.d0) r13
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            r5 = 1065353216(0x3f800000, float:1.0)
            r1.f87426a = r5
            r10 = r13
            r9 = r1
        L3d:
            androidx.compose.animation.core.a r6 = new androidx.compose.animation.core.a
            r11 = 1
            androidx.compose.runtime.h1 r7 = r12.f2405d
            androidx.compose.animation.core.i0 r8 = r12.f2406e
            r6.<init>(r7, r8, r9, r10, r11)
            r12.f2404c = r10
            r12.f2403a = r9
            r12.b = r3
            java.lang.Object r13 = androidx.compose.animation.core.r.k(r6, r12)
            if (r13 != r0) goto L54
            goto L75
        L54:
            float r13 = r9.f87426a
            r1 = 0
            int r13 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r13 != 0) goto L3d
            androidx.activity.e r13 = new androidx.activity.e
            r13.<init>(r10, r3)
            kotlinx.coroutines.flow.f0 r13 = androidx.compose.runtime.t.y(r13)
            androidx.compose.animation.core.InfiniteTransition$run$1$1$3 r1 = new androidx.compose.animation.core.InfiniteTransition$run$1$1$3
            r1.<init>(r4, r2)
            r12.f2404c = r10
            r12.f2403a = r9
            r12.b = r4
            java.lang.Object r13 = kotlinx.coroutines.flow.i.l(r13, r1, r12)
            if (r13 != r0) goto L3d
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.InfiniteTransition$run$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

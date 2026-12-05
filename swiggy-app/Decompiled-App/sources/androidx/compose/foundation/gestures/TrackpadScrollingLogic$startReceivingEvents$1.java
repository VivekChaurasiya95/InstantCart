package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.TrackpadScrollingLogic$startReceivingEvents$1", f = "TrackpadScrollingLogic.kt", l = {99, 99}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class TrackpadScrollingLogic$startReceivingEvents$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p1 f3329a;
    public j1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f3332e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackpadScrollingLogic$startReceivingEvents$1(p1 p1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3332e = p1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackpadScrollingLogic$startReceivingEvents$1 trackpadScrollingLogic$startReceivingEvents$1 = new TrackpadScrollingLogic$startReceivingEvents$1(this.f3332e, dVar);
        trackpadScrollingLogic$startReceivingEvents$1.f3331d = obj;
        return trackpadScrollingLogic$startReceivingEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackpadScrollingLogic$startReceivingEvents$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:7:0x0013, B:17:0x0033, B:19:0x003d, B:23:0x0053, B:14:0x0028), top: B:31:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0064 -> B:17:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.f3330c
            androidx.compose.foundation.gestures.p1 r2 = r8.f3332e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L2c
            if (r1 == r4) goto L20
            if (r1 != r3) goto L1a
            java.lang.Object r1 = r8.f3331d
            kotlinx.coroutines.d0 r1 = (kotlinx.coroutines.d0) r1
            kotlin.l.b(r9)     // Catch: java.lang.Throwable -> L18
            r9 = r1
            goto L33
        L18:
            r8 = move-exception
            goto L6b
        L1a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            return r5
        L20:
            androidx.compose.foundation.gestures.j1 r1 = r8.b
            androidx.compose.foundation.gestures.p1 r6 = r8.f3329a
            java.lang.Object r7 = r8.f3331d
            kotlinx.coroutines.d0 r7 = (kotlinx.coroutines.d0) r7
            kotlin.l.b(r9)     // Catch: java.lang.Throwable -> L18
            goto L53
        L2c:
            kotlin.l.b(r9)
            java.lang.Object r9 = r8.f3331d
            kotlinx.coroutines.d0 r9 = (kotlinx.coroutines.d0) r9
        L33:
            kotlin.coroutines.CoroutineContext r1 = r9.getCoroutineContext()     // Catch: java.lang.Throwable -> L18
            boolean r1 = kotlinx.coroutines.n.t(r1)     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L66
            androidx.compose.foundation.gestures.j1 r1 = r2.f3427a     // Catch: java.lang.Throwable -> L18
            kotlinx.coroutines.channels.b r6 = r2.f3409f     // Catch: java.lang.Throwable -> L18
            r8.f3331d = r9     // Catch: java.lang.Throwable -> L18
            r8.f3329a = r2     // Catch: java.lang.Throwable -> L18
            r8.b = r1     // Catch: java.lang.Throwable -> L18
            r8.f3330c = r4     // Catch: java.lang.Throwable -> L18
            java.lang.Object r6 = r6.l(r8)     // Catch: java.lang.Throwable -> L18
            if (r6 != r0) goto L50
            goto L63
        L50:
            r7 = r9
            r9 = r6
            r6 = r2
        L53:
            androidx.compose.foundation.gestures.o1 r9 = (androidx.compose.foundation.gestures.o1) r9     // Catch: java.lang.Throwable -> L18
            r8.f3331d = r7     // Catch: java.lang.Throwable -> L18
            r8.f3329a = r5     // Catch: java.lang.Throwable -> L18
            r8.b = r5     // Catch: java.lang.Throwable -> L18
            r8.f3330c = r3     // Catch: java.lang.Throwable -> L18
            java.lang.Object r9 = androidx.compose.foundation.gestures.p1.d(r6, r1, r9, r8)     // Catch: java.lang.Throwable -> L18
            if (r9 != r0) goto L64
        L63:
            return r0
        L64:
            r9 = r7
            goto L33
        L66:
            r2.f3410g = r5
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        L6b:
            r2.f3410g = r5
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TrackpadScrollingLogic$startReceivingEvents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

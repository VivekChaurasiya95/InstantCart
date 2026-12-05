package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1", f = "AndroidOverscroll.android.kt", l = {788, 792}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 1, 0})
final class AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f2924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f2924d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1 androidEdgeEffectOverscrollEffect$pointerInputNode$1$1 = new AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1(this.f2924d, dVar);
        androidEdgeEffectOverscrollEffect$pointerInputNode$1$1.f2923c = obj;
        return androidEdgeEffectOverscrollEffect$pointerInputNode$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e A[LOOP:1: B:24:0x007a->B:28:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0092 A[EDGE_INSN: B:43:0x0092->B:30:0x0092 BREAK  A[LOOP:1: B:24:0x007a->B:28:0x008e], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004a -> B:17:0x004d). Please report as a decompilation issue!!! */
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
            r2 = 2
            r3 = 0
            androidx.compose.foundation.e r4 = r12.f2924d
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L1d
            if (r1 != r2) goto L17
            java.lang.Object r1 = r12.f2923c
            androidx.compose.ui.input.pointer.g0 r1 = (androidx.compose.ui.input.pointer.g0) r1
            kotlin.l.b(r13)
            goto L4d
        L17:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r12)
            return r3
        L1d:
            java.lang.Object r1 = r12.f2923c
            androidx.compose.ui.input.pointer.g0 r1 = (androidx.compose.ui.input.pointer.g0) r1
            kotlin.l.b(r13)
            goto L38
        L25:
            kotlin.l.b(r13)
            java.lang.Object r13 = r12.f2923c
            r1 = r13
            androidx.compose.ui.input.pointer.g0 r1 = (androidx.compose.ui.input.pointer.g0) r1
            r12.f2923c = r1
            r12.b = r5
            java.lang.Object r13 = androidx.compose.foundation.gestures.k1.b(r1, r12, r2)
            if (r13 != r0) goto L38
            goto L4c
        L38:
            androidx.compose.ui.input.pointer.q r13 = (androidx.compose.ui.input.pointer.q) r13
            long r5 = r13.f7554a
            r4.f3028h = r5
            long r5 = r13.f7555c
            r4.b = r5
        L42:
            r12.f2923c = r1
            r12.b = r2
            java.lang.Object r13 = androidx.compose.ui.input.pointer.g0.d(r1, r12)
            if (r13 != r0) goto L4d
        L4c:
            return r0
        L4d:
            androidx.compose.ui.input.pointer.j r13 = (androidx.compose.ui.input.pointer.j) r13
            java.util.List r13 = r13.f7545a
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = r13.size()
            r5.<init>(r6)
            r6 = r13
            java.util.Collection r6 = (java.util.Collection) r6
            int r6 = r6.size()
            r7 = 0
            r8 = r7
        L63:
            if (r8 >= r6) goto L76
            java.lang.Object r9 = r13.get(r8)
            r10 = r9
            androidx.compose.ui.input.pointer.q r10 = (androidx.compose.ui.input.pointer.q) r10
            boolean r10 = r10.f7556d
            if (r10 == 0) goto L73
            r5.add(r9)
        L73:
            int r8 = r8 + 1
            goto L63
        L76:
            int r13 = r5.size()
        L7a:
            if (r7 >= r13) goto L91
            java.lang.Object r6 = r5.get(r7)
            r8 = r6
            androidx.compose.ui.input.pointer.q r8 = (androidx.compose.ui.input.pointer.q) r8
            long r8 = r8.f7554a
            long r10 = r4.f3028h
            boolean r8 = in.swiggy.android.listingkit.e.x(r8, r10)
            if (r8 == 0) goto L8e
            goto L92
        L8e:
            int r7 = r7 + 1
            goto L7a
        L91:
            r6 = r3
        L92:
            androidx.compose.ui.input.pointer.q r6 = (androidx.compose.ui.input.pointer.q) r6
            if (r6 != 0) goto L9d
            java.lang.Object r13 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            r6 = r13
            androidx.compose.ui.input.pointer.q r6 = (androidx.compose.ui.input.pointer.q) r6
        L9d:
            if (r6 == 0) goto La7
            long r7 = r6.f7554a
            r4.f3028h = r7
            long r6 = r6.f7555c
            r4.b = r6
        La7:
            boolean r13 = r5.isEmpty()
            if (r13 == 0) goto L42
            r12 = -1
            r4.f3028h = r12
            kotlin.Unit r12 = kotlin.Unit.f87273a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

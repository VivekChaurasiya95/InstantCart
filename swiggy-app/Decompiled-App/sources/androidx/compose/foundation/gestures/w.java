package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.platform.r2;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f3473a = 0.125f / 18.0f;

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082 A[LOOP:0: B:23:0x006e->B:27:0x0082, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0086 A[EDGE_INSN: B:54:0x0086->B:29:0x0086 BREAK  A[LOOP:0: B:23:0x006e->B:27:0x0082], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005c -> B:22:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(androidx.compose.ui.input.pointer.g0 r17, long r18, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.w.a(androidx.compose.ui.input.pointer.g0, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c8 A[LOOP:0: B:24:0x00b3->B:28:0x00c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d1 A[EDGE_INSN: B:66:0x00d1->B:30:0x00d1 BREAK  A[LOOP:0: B:24:0x00b3->B:28:0x00c8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0166 -> B:60:0x016d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(androidx.compose.ui.input.pointer.g0 r18, long r19, int r21, androidx.compose.animation.core.g0 r22, kotlin.coroutines.jvm.internal.BaseContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.w.b(androidx.compose.ui.input.pointer.g0, long, int, androidx.compose.animation.core.g0, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    public static final Object c(androidx.compose.ui.input.pointer.g0 g0Var, long j2, ContinuationImpl continuationImpl) {
        DragGestureDetectorKt$awaitLongPressOrCancellation$1 dragGestureDetectorKt$awaitLongPressOrCancellation$1;
        Object obj;
        androidx.compose.ui.input.pointer.q qVar;
        Ref$BooleanRef ref$BooleanRef;
        if (continuationImpl instanceof DragGestureDetectorKt$awaitLongPressOrCancellation$1) {
            dragGestureDetectorKt$awaitLongPressOrCancellation$1 = (DragGestureDetectorKt$awaitLongPressOrCancellation$1) continuationImpl;
            int i2 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.f3080e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitLongPressOrCancellation$1.f3080e = i2 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitLongPressOrCancellation$1 = new DragGestureDetectorKt$awaitLongPressOrCancellation$1(continuationImpl);
            }
        } else {
            dragGestureDetectorKt$awaitLongPressOrCancellation$1 = new DragGestureDetectorKt$awaitLongPressOrCancellation$1(continuationImpl);
        }
        Object obj2 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.f3079d;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.f3080e;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj2);
                if (!i(g0Var.f7534f.s, j2)) {
                    List list = g0Var.f7534f.s.f7545a;
                    int size = list.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            obj = null;
                            break;
                        }
                        obj = list.get(i4);
                        if (in.swiggy.android.listingkit.e.x(((androidx.compose.ui.input.pointer.q) obj).f7554a, j2)) {
                            break;
                        }
                        i4++;
                    }
                    qVar = (androidx.compose.ui.input.pointer.q) obj;
                    if (qVar != null) {
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                        ref$ObjectRef2.f87429a = qVar;
                        long jB = g0Var.g().b();
                        Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                        Function2 dragGestureDetectorKt$awaitLongPressOrCancellation$2 = new DragGestureDetectorKt$awaitLongPressOrCancellation$2(ref$BooleanRef2, ref$ObjectRef2, ref$ObjectRef, null);
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.f3077a = qVar;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.b = ref$ObjectRef;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.f3078c = ref$BooleanRef2;
                        dragGestureDetectorKt$awaitLongPressOrCancellation$1.f3080e = 1;
                        if (g0Var.i(jB, dragGestureDetectorKt$awaitLongPressOrCancellation$2, dragGestureDetectorKt$awaitLongPressOrCancellation$1) == obj3) {
                            return obj3;
                        }
                        ref$BooleanRef = ref$BooleanRef2;
                        j2 = ref$ObjectRef;
                    }
                }
                return null;
            }
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$BooleanRef = dragGestureDetectorKt$awaitLongPressOrCancellation$1.f3078c;
            Ref$ObjectRef ref$ObjectRef3 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.b;
            qVar = dragGestureDetectorKt$awaitLongPressOrCancellation$1.f3077a;
            kotlin.l.b(obj2);
            j2 = ref$ObjectRef3;
            if (ref$BooleanRef.f87424a) {
                androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) j2.f87429a;
                return qVar2 == null ? qVar : qVar2;
            }
            return null;
        } catch (PointerEventTimeoutCancellationException unused) {
            androidx.compose.ui.input.pointer.q qVar3 = (androidx.compose.ui.input.pointer.q) j2.f87429a;
            return qVar3 == null ? qVar : qVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc A[LOOP:0: B:26:0x00b7->B:30:0x00cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5 A[EDGE_INSN: B:68:0x00d5->B:32:0x00d5 BREAK  A[LOOP:0: B:26:0x00b7->B:30:0x00cc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0163 -> B:62:0x0169). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(androidx.compose.ui.input.pointer.g0 r18, long r19, androidx.compose.animation.core.g0 r21, kotlin.coroutines.jvm.internal.BaseContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.w.d(androidx.compose.ui.input.pointer.g0, long, androidx.compose.animation.core.g0, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final Object e(androidx.compose.ui.input.pointer.v vVar, androidx.compose.foundation.text.m1 m1Var, androidx.compose.foundation.text.n1 n1Var, androidx.compose.foundation.text.n1 n1Var2, androidx.compose.animation.core.g0 g0Var, kotlin.coroutines.d dVar) {
        Object objF = d0.f(vVar, new DragGestureDetectorKt$detectDragGestures$13(new androidx.activity.compose.b(9), new v(m1Var, 0), g0Var, n1Var2, new androidx.compose.foundation.o1(n1Var, 2), null), dVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objF != coroutineSingletons) {
            objF = Unit.f87273a;
        }
        return objF == coroutineSingletons ? objF : Unit.f87273a;
    }

    public static Object f(androidx.compose.ui.input.pointer.v vVar, com.moengage.richnotification.internal.b bVar, Function2 function2, kotlin.coroutines.d dVar, int i2) {
        androidx.activity.m0 m0Var = new androidx.activity.m0(12);
        Function0 bVar2 = bVar;
        if ((i2 & 2) != 0) {
            bVar2 = new androidx.activity.compose.b(7);
        }
        Object objF = d0.f(vVar, new DragGestureDetectorKt$detectHorizontalDragGestures$5(m0Var, function2, bVar2, new androidx.activity.compose.b(8), null), dVar);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object g(androidx.compose.ui.input.pointer.g0 r4, long r5, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1) r0
            int r1 = r0.f3108d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3108d = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f3107c
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f3108d
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            kotlin.jvm.functions.Function1 r4 = r0.b
            androidx.compose.ui.input.pointer.g0 r5 = r0.f3106a
            kotlin.l.b(r8)
            r7 = r4
            r4 = r5
            goto L44
        L2d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r4)
            r4 = 0
            return r4
        L34:
            kotlin.l.b(r8)
        L37:
            r0.f3106a = r4
            r0.b = r7
            r0.f3108d = r3
            java.lang.Object r8 = a(r4, r5, r0)
            if (r8 != r1) goto L44
            return r1
        L44:
            androidx.compose.ui.input.pointer.q r8 = (androidx.compose.ui.input.pointer.q) r8
            if (r8 != 0) goto L4b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4b:
            boolean r5 = androidx.compose.ui.input.pointer.y.d(r8)
            if (r5 == 0) goto L54
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L54:
            r7.invoke(r8)
            long r5 = r8.f7554a
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.w.g(androidx.compose.ui.input.pointer.g0, long, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e A[LOOP:0: B:24:0x0088->B:28:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x00a8 A[EDGE_INSN: B:73:0x00a8->B:30:0x00a8 BREAK  A[LOOP:0: B:24:0x0088->B:28:0x009e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:23:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(androidx.compose.ui.input.pointer.g0 r17, long r18, androidx.compose.animation.core.e1 r20, kotlin.coroutines.jvm.internal.BaseContinuationImpl r21) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.w.h(androidx.compose.ui.input.pointer.g0, long, androidx.compose.animation.core.e1, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final boolean i(androidx.compose.ui.input.pointer.j jVar, long j2) {
        Object obj;
        List list = jVar.f7545a;
        int size = list.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (in.swiggy.android.listingkit.e.x(((androidx.compose.ui.input.pointer.q) obj).f7554a, j2)) {
                break;
            }
            i2++;
        }
        androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) obj;
        if (qVar != null && qVar.f7556d) {
            z = true;
        }
        return true ^ z;
    }

    public static final float j(r2 r2Var, int i2) {
        return i2 == 2 ? r2Var.f() * f3473a : r2Var.f();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0418 -> B:91:0x03c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x0456 -> B:164:0x05b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x0460 -> B:117:0x0475). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x0595 -> B:159:0x059b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:163:0x05b0 -> B:164:0x05b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x0612 -> B:174:0x0615). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0235 -> B:31:0x0236). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x02cc -> B:31:0x0236). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0326 -> B:77:0x038e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x037a -> B:74:0x0383). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17661. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final java.lang.Object k(androidx.compose.ui.input.pointer.g0 r26, androidx.compose.ui.input.pointer.q r27, androidx.activity.compose.b r28, androidx.compose.foundation.gestures.v r29, androidx.compose.animation.core.g0 r30, androidx.compose.foundation.text.n1 r31, androidx.compose.foundation.o1 r32, kotlin.coroutines.jvm.internal.BaseContinuationImpl r33) {
        /*
            Method dump skipped, instruction units count: 1766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.w.k(androidx.compose.ui.input.pointer.g0, androidx.compose.ui.input.pointer.q, androidx.activity.compose.b, androidx.compose.foundation.gestures.v, androidx.compose.animation.core.g0, androidx.compose.foundation.text.n1, androidx.compose.foundation.o1, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }
}

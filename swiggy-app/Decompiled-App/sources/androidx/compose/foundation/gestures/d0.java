package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d0 {
    public static final void a(in.swiggy.android.mvvm.home.e1 e1Var, androidx.compose.ui.input.indirect.b bVar, Orientation orientation, androidx.compose.ui.input.indirect.a aVar, k0 k0Var, long j2) {
        float fIntBitsToFloat;
        androidx.collection.l0 l0Var = (androidx.collection.l0) k0Var.f3388c;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (bVar.f7457c >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (bVar.f7457c & 4294967295L));
        if (g(bVar)) {
            k0Var.b = 0;
            l0Var.d();
        }
        if (!b(bVar) && !g(bVar)) {
            if (l0Var.b == 3) {
                int i2 = k0Var.b;
                k0Var.b = i2 + 1;
                l0Var.n(i2, bVar);
            } else {
                l0Var.a(bVar);
            }
            if (k0Var.b == 3) {
                k0Var.b = 0;
            }
            Object[] objArr = l0Var.f2162a;
            int i3 = l0Var.b;
            float fIntBitsToFloat4 = 0.0f;
            for (int i4 = 0; i4 < i3; i4++) {
                fIntBitsToFloat4 += Float.intBitsToFloat((int) (((androidx.compose.ui.input.indirect.b) objArr[i4]).f7457c >> 32));
            }
            int i5 = l0Var.b;
            fIntBitsToFloat2 = fIntBitsToFloat4 / i5;
            Object[] objArr2 = l0Var.f2162a;
            float fIntBitsToFloat5 = 0.0f;
            for (int i6 = 0; i6 < i5; i6++) {
                fIntBitsToFloat5 += Float.intBitsToFloat((int) (((androidx.compose.ui.input.indirect.b) objArr2[i6]).f7457c & 4294967295L));
            }
            fIntBitsToFloat3 = fIntBitsToFloat5 / l0Var.b;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        if (orientation != null) {
            int i7 = aVar.f7455a;
            if (i7 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            } else if (i7 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            jFloatToRawIntBits = orientation == Orientation.Horizontal ? (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) : (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        ((androidx.camera.core.streamsharing.h) e1Var.f57568a).d(bVar.b, androidx.compose.ui.geometry.b.g(jFloatToRawIntBits, j2));
    }

    public static final boolean b(androidx.compose.ui.input.indirect.b bVar) {
        return bVar.f7462h && !bVar.f7458d;
    }

    public static final boolean c(float f2) {
        return Float.isNaN(f2) || Math.abs(f2) < 0.5f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(f1 f1Var, float f2, androidx.compose.animation.core.i iVar, ContinuationImpl continuationImpl) {
        ScrollExtensionsKt$animateScrollBy$1 scrollExtensionsKt$animateScrollBy$1;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof ScrollExtensionsKt$animateScrollBy$1) {
            scrollExtensionsKt$animateScrollBy$1 = (ScrollExtensionsKt$animateScrollBy$1) continuationImpl;
            int i2 = scrollExtensionsKt$animateScrollBy$1.f3199c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$animateScrollBy$1.f3199c = i2 - Integer.MIN_VALUE;
            } else {
                scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuationImpl);
            }
        } else {
            scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuationImpl);
        }
        Object obj = scrollExtensionsKt$animateScrollBy$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = scrollExtensionsKt$animateScrollBy$1.f3199c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            Function2 scrollExtensionsKt$animateScrollBy$2 = new ScrollExtensionsKt$animateScrollBy$2(f2, iVar, ref$FloatRef2, null);
            scrollExtensionsKt$animateScrollBy$1.f3198a = ref$FloatRef2;
            scrollExtensionsKt$animateScrollBy$1.f3199c = 1;
            if (f1Var.c(MutatePriority.Default, scrollExtensionsKt$animateScrollBy$2, scrollExtensionsKt$animateScrollBy$1) == obj2) {
                return obj2;
            }
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$FloatRef = scrollExtensionsKt$animateScrollBy$1.f3198a;
            kotlin.l.b(obj);
        }
        return new Float(ref$FloatRef.f87426a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079 A[LOOP:0: B:22:0x006c->B:26:0x0079, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0053 A[EDGE_INSN: B:31:0x0053->B:18:0x0053 BREAK  A[LOOP:0: B:22:0x006c->B:26:0x0079], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005d -> B:21:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(androidx.compose.ui.input.pointer.g0 r8, androidx.compose.ui.input.pointer.PointerEventPass r9, kotlin.coroutines.jvm.internal.BaseContinuationImpl r10) {
        /*
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3 r0 = (androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3) r0
            int r1 = r0.f3155d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3155d = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3 r0 = new androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f3154c
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f3155d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2f
            androidx.compose.ui.input.pointer.PointerEventPass r8 = r0.b
            androidx.compose.ui.input.pointer.g0 r9 = r0.f3153a
            kotlin.l.b(r10)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L60
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            r8 = 0
            return r8
        L36:
            kotlin.l.b(r10)
            androidx.compose.ui.input.pointer.i0 r10 = r8.f7534f
            androidx.compose.ui.input.pointer.j r10 = r10.s
            java.util.List r10 = r10.f7545a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r3
        L47:
            if (r5 >= r2) goto L7f
            java.lang.Object r6 = r10.get(r5)
            androidx.compose.ui.input.pointer.q r6 = (androidx.compose.ui.input.pointer.q) r6
            boolean r6 = r6.f7556d
            if (r6 == 0) goto L7c
        L53:
            r0.f3153a = r8
            r0.b = r9
            r0.f3155d = r4
            java.lang.Object r10 = r8.a(r9, r0)
            if (r10 != r1) goto L60
            return r1
        L60:
            androidx.compose.ui.input.pointer.j r10 = (androidx.compose.ui.input.pointer.j) r10
            java.util.List r10 = r10.f7545a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r3
        L6c:
            if (r5 >= r2) goto L7f
            java.lang.Object r6 = r10.get(r5)
            androidx.compose.ui.input.pointer.q r6 = (androidx.compose.ui.input.pointer.q) r6
            boolean r6 = r6.f7556d
            if (r6 == 0) goto L79
            goto L53
        L79:
            int r5 = r5 + 1
            goto L6c
        L7c:
            int r5 = r5 + 1
            goto L47
        L7f:
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.d0.e(androidx.compose.ui.input.pointer.g0, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final Object f(androidx.compose.ui.input.pointer.v vVar, Function2 function2, kotlin.coroutines.d dVar) {
        Object objA1 = ((androidx.compose.ui.input.pointer.i0) vVar).a1(new ForEachGestureKt$awaitEachGesture$2(dVar.getContext(), function2, null), dVar);
        return objA1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA1 : Unit.f87273a;
    }

    public static final boolean g(androidx.compose.ui.input.indirect.b bVar) {
        return !bVar.f7462h && bVar.f7458d;
    }

    public static final long h(androidx.compose.ui.input.indirect.b bVar, Orientation orientation, androidx.compose.ui.input.indirect.a aVar, boolean z) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j2;
        long j3 = bVar.f7461g;
        if (orientation != null) {
            int i2 = aVar.f7455a;
            if (i2 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
            } else if (i2 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j3 & 4294967295L));
            }
            if (orientation == Orientation.Horizontal) {
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                jFloatToRawIntBits = Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                j2 = jFloatToRawIntBits2 << 32;
            } else {
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                j2 = jFloatToRawIntBits3 << 32;
            }
            j3 = j2 | (jFloatToRawIntBits & 4294967295L);
        }
        long jF = androidx.compose.ui.geometry.b.f(i(bVar, orientation, aVar), j3);
        if (z || !bVar.f7463i) {
            return jF;
        }
        return 0L;
    }

    public static final long i(androidx.compose.ui.input.indirect.b bVar, Orientation orientation, androidx.compose.ui.input.indirect.a aVar) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j2;
        if (orientation == null) {
            return bVar.f7457c;
        }
        int i2 = aVar.f7455a;
        if (i2 == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.f7457c >> 32));
        } else {
            if (i2 != 2) {
                return bVar.f7457c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.f7457c & 4294967295L));
        }
        if (orientation == Orientation.Horizontal) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            j2 = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j2 = jFloatToRawIntBits3 << 32;
        }
        return j2 | (4294967295L & jFloatToRawIntBits);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object j(f1 f1Var, float f2, ContinuationImpl continuationImpl) {
        ScrollExtensionsKt$scrollBy$1 scrollExtensionsKt$scrollBy$1;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof ScrollExtensionsKt$scrollBy$1) {
            scrollExtensionsKt$scrollBy$1 = (ScrollExtensionsKt$scrollBy$1) continuationImpl;
            int i2 = scrollExtensionsKt$scrollBy$1.f3205c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$scrollBy$1.f3205c = i2 - Integer.MIN_VALUE;
            } else {
                scrollExtensionsKt$scrollBy$1 = new ScrollExtensionsKt$scrollBy$1(continuationImpl);
            }
        } else {
            scrollExtensionsKt$scrollBy$1 = new ScrollExtensionsKt$scrollBy$1(continuationImpl);
        }
        Object obj = scrollExtensionsKt$scrollBy$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = scrollExtensionsKt$scrollBy$1.f3205c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            Function2 scrollExtensionsKt$scrollBy$2 = new ScrollExtensionsKt$scrollBy$2(ref$FloatRef2, f2, null);
            scrollExtensionsKt$scrollBy$1.f3204a = ref$FloatRef2;
            scrollExtensionsKt$scrollBy$1.f3205c = 1;
            if (f1Var.c(MutatePriority.Default, scrollExtensionsKt$scrollBy$2, scrollExtensionsKt$scrollBy$1) == obj2) {
                return obj2;
            }
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$FloatRef = scrollExtensionsKt$scrollBy$1.f3204a;
            kotlin.l.b(obj);
        }
        return new Float(ref$FloatRef.f87426a);
    }

    public static Object k(f1 f1Var, SuspendLambda suspendLambda) {
        Object objC = f1Var.c(MutatePriority.Default, new ScrollExtensionsKt$stopScroll$2(2, null), suspendLambda);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }
}

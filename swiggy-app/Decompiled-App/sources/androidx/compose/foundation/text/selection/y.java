package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.o1;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.m1;
import androidx.compose.foundation.text.m2;
import androidx.compose.foundation.text.q1;
import androidx.compose.runtime.y1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static final void a(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1854833411);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = i0.f5166a;
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            defpackage.w.B(6, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h0(qVar, fVar, i2);
        }
    }

    public static final void b(boolean z, ResolvedTextDirection resolvedTextDirection, p0 p0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        m2 m2VarD;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1344558920);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(resolvedTextDirection.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(p0Var) ? 256 : 128;
        }
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i5 = i3 & 14;
            boolean zG = (i5 == 4) | i0Var.g(p0Var);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new n0(p0Var, z);
                i0Var.t0(objU);
            }
            q1 q1Var = (q1) objU;
            boolean zI = (i5 == 4) | i0Var.i(p0Var);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new r0(p0Var, z);
                i0Var.t0(objU2);
            }
            l lVar = (l) objU2;
            boolean zG2 = androidx.compose.ui.text.a1.g(p0Var.o().b);
            int i6 = (int) (z ? p0Var.o().b >> 32 : p0Var.o().b & 4294967295L);
            i1 i1Var = p0Var.f5195d;
            float fE = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (i1Var != null && (m2VarD = i1Var.d()) != null) {
                androidx.compose.ui.text.x0 x0Var = m2VarD.f4920a;
                if (i6 >= 0) {
                    androidx.compose.ui.text.w0 w0Var2 = x0Var.f8700a;
                    androidx.compose.ui.text.x xVar = x0Var.b;
                    if (w0Var2.f8684a.b.length() != 0) {
                        int iMin = Math.min(xVar.d(i6), Math.min(xVar.b - 1, xVar.f8697f - 1));
                        if (i6 <= xVar.c(iMin, false)) {
                            xVar.l(iMin);
                            ArrayList arrayList = xVar.f8699h;
                            androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) arrayList.get(com.facebook.appevents.f.l(iMin, arrayList));
                            androidx.compose.ui.text.a aVar = zVar.f8709a;
                            int i7 = iMin - zVar.f8711d;
                            androidx.compose.ui.text.android.n nVar = aVar.f8303d;
                            fE = nVar.e(i7) - nVar.g(i7);
                        }
                    }
                }
            }
            boolean zI2 = i0Var.i(q1Var);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new s0(q1Var, i4);
                i0Var.t0(objU3);
            }
            k.a.n(lVar, z, resolvedTextDirection, zG2, 0L, fE, androidx.compose.ui.input.pointer.f0.a(androidx.compose.ui.n.b, q1Var, (PointerInputEventHandler) objU3), i0Var, (i3 << 3) & 1008);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(z, resolvedTextDirection, p0Var, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[LOOP:0: B:19:0x004c->B:23:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(androidx.compose.ui.input.pointer.g0 r7, kotlin.coroutines.jvm.internal.BaseContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1) r0
            int r1 = r0.f5069c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5069c = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f5069c
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            androidx.compose.ui.input.pointer.g0 r7 = r0.f5068a
            kotlin.l.b(r8)
            goto L40
        L29:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r7)
            r7 = 0
            return r7
        L30:
            kotlin.l.b(r8)
        L33:
            androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r0.f5068a = r7
            r0.f5069c = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L40
            return r1
        L40:
            androidx.compose.ui.input.pointer.j r8 = (androidx.compose.ui.input.pointer.j) r8
            java.util.List r2 = r8.f7545a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        L4c:
            if (r5 >= r4) goto L5e
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.input.pointer.q r6 = (androidx.compose.ui.input.pointer.q) r6
            boolean r6 = androidx.compose.ui.input.pointer.y.a(r6)
            if (r6 != 0) goto L5b
            goto L33
        L5b:
            int r5 = r5 + 1
            goto L4c
        L5e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.y.c(androidx.compose.ui.input.pointer.g0, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c7, code lost:
    
        if (r14 == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(androidx.compose.ui.input.pointer.g0 g0Var, q1 q1Var, androidx.compose.ui.input.pointer.j jVar, int i2, BaseContinuationImpl baseContinuationImpl) throws Throwable {
        SelectionGesturesKt$touchSelectionSubsequentPress$1 selectionGesturesKt$touchSelectionSubsequentPress$1;
        long jD;
        Ref$LongRef ref$LongRef;
        if (baseContinuationImpl instanceof SelectionGesturesKt$touchSelectionSubsequentPress$1) {
            selectionGesturesKt$touchSelectionSubsequentPress$1 = (SelectionGesturesKt$touchSelectionSubsequentPress$1) baseContinuationImpl;
            int i3 = selectionGesturesKt$touchSelectionSubsequentPress$1.f5086f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$touchSelectionSubsequentPress$1.f5086f = i3 - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$touchSelectionSubsequentPress$1 = new SelectionGesturesKt$touchSelectionSubsequentPress$1(baseContinuationImpl);
            }
        } else {
            selectionGesturesKt$touchSelectionSubsequentPress$1 = new SelectionGesturesKt$touchSelectionSubsequentPress$1(baseContinuationImpl);
        }
        Object objK = selectionGesturesKt$touchSelectionSubsequentPress$1.f5085e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = selectionGesturesKt$touchSelectionSubsequentPress$1.f5086f;
        try {
            if (i4 == 0) {
                kotlin.l.b(objK);
                androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) CollectionsKt.U(jVar.f7545a);
                jD = qVar.d();
                q1Var.d(qVar.e(), i2 > 2 ? v.f5223c : v.b);
                ref$LongRef = new Ref$LongRef();
                ref$LongRef.f87428a = 9205357640488583168L;
                long jB = g0Var.g().b();
                SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 selectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 = new SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1(jD, ref$LongRef, null);
                selectionGesturesKt$touchSelectionSubsequentPress$1.f5082a = g0Var;
                selectionGesturesKt$touchSelectionSubsequentPress$1.b = q1Var;
                selectionGesturesKt$touchSelectionSubsequentPress$1.f5083c = ref$LongRef;
                selectionGesturesKt$touchSelectionSubsequentPress$1.f5084d = jD;
                selectionGesturesKt$touchSelectionSubsequentPress$1.f5086f = 1;
                objK = g0Var.k(jB, selectionGesturesKt$touchSelectionSubsequentPress$downResolution$1, selectionGesturesKt$touchSelectionSubsequentPress$1);
                if (objK == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i4 == 1) {
                long j2 = selectionGesturesKt$touchSelectionSubsequentPress$1.f5084d;
                ref$LongRef = selectionGesturesKt$touchSelectionSubsequentPress$1.f5083c;
                q1 q1Var2 = selectionGesturesKt$touchSelectionSubsequentPress$1.b;
                androidx.compose.ui.input.pointer.g0 g0Var2 = selectionGesturesKt$touchSelectionSubsequentPress$1.f5082a;
                try {
                    kotlin.l.b(objK);
                    jD = j2;
                    q1Var = q1Var2;
                    g0Var = g0Var2;
                } catch (CancellationException e2) {
                    e = e2;
                    q1Var = q1Var2;
                    q1Var.onCancel();
                    throw e;
                }
            } else {
                if (i4 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q1Var = selectionGesturesKt$touchSelectionSubsequentPress$1.b;
                g0Var = selectionGesturesKt$touchSelectionSubsequentPress$1.f5082a;
                kotlin.l.b(objK);
            }
            if (((Boolean) objK).booleanValue()) {
                List list = g0Var.f7534f.s.f7545a;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) list.get(i5);
                    if (androidx.compose.ui.input.pointer.y.c(qVar2)) {
                        qVar2.a();
                    }
                }
                q1Var.b();
            } else {
                q1Var.onCancel();
            }
            return Unit.f87273a;
            DownResolution downResolution = (DownResolution) objK;
            if (downResolution == null) {
                downResolution = DownResolution.Timeout;
            }
            if (downResolution == DownResolution.Cancel) {
                q1Var.onCancel();
                return Unit.f87273a;
            }
            if (downResolution == DownResolution.Up) {
                q1Var.b();
                return Unit.f87273a;
            }
            if (downResolution == DownResolution.Drag) {
                q1Var.f(ref$LongRef.f87428a);
            }
            m1 m1Var = new m1(q1Var, 2);
            selectionGesturesKt$touchSelectionSubsequentPress$1.f5082a = g0Var;
            selectionGesturesKt$touchSelectionSubsequentPress$1.b = q1Var;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f5083c = null;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f5086f = 2;
            objK = androidx.compose.foundation.gestures.w.g(g0Var, jD, m1Var, selectionGesturesKt$touchSelectionSubsequentPress$1);
        } catch (CancellationException e3) {
            e = e3;
        }
    }

    public static final Object e(androidx.compose.ui.input.pointer.v vVar, com.bumptech.glide.manager.q qVar, q1 q1Var, kotlin.coroutines.d dVar) {
        androidx.compose.ui.input.pointer.i0 i0Var = (androidx.compose.ui.input.pointer.i0) vVar;
        i0Var.getClass();
        Object objF = androidx.compose.foundation.gestures.d0.f(vVar, new SelectionGesturesKt$awaitSelectionGestures$2(new androidx.compose.foundation.lazy.staggeredgrid.j(androidx.compose.ui.node.k.j(i0Var).B), qVar, q1Var, null), dVar);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:21:0x004f, B:44:0x00ba, B:46:0x00c2, B:48:0x00d1, B:50:0x00dd, B:41:0x009e), top: B:99:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:21:0x004f, B:44:0x00ba, B:46:0x00c2, B:48:0x00d1, B:50:0x00dd, B:41:0x009e), top: B:99:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:21:0x004f, B:44:0x00ba, B:46:0x00c2, B:48:0x00d1, B:50:0x00dd, B:41:0x009e), top: B:99:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0176, code lost:
    
        if (r3 == r8) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(androidx.compose.ui.input.pointer.g0 g0Var, com.bumptech.glide.manager.q qVar, androidx.compose.foundation.lazy.staggeredgrid.j jVar, androidx.compose.ui.input.pointer.j jVar2, BaseContinuationImpl baseContinuationImpl) {
        SelectionGesturesKt$mouseSelection$1 selectionGesturesKt$mouseSelection$1;
        defpackage.e eVar;
        boolean z;
        Ref$BooleanRef ref$BooleanRef;
        i1 i1Var;
        boolean z2;
        List list;
        int size;
        androidx.compose.ui.input.pointer.q qVar2;
        androidx.compose.ui.input.pointer.g0 g0Var2 = g0Var;
        com.bumptech.glide.manager.q qVar3 = qVar;
        if (baseContinuationImpl instanceof SelectionGesturesKt$mouseSelection$1) {
            selectionGesturesKt$mouseSelection$1 = (SelectionGesturesKt$mouseSelection$1) baseContinuationImpl;
            int i2 = selectionGesturesKt$mouseSelection$1.f5077e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$mouseSelection$1.f5077e = i2 - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$mouseSelection$1 = new SelectionGesturesKt$mouseSelection$1(baseContinuationImpl);
            }
        } else {
            selectionGesturesKt$mouseSelection$1 = new SelectionGesturesKt$mouseSelection$1(baseContinuationImpl);
        }
        SelectionGesturesKt$mouseSelection$1 selectionGesturesKt$mouseSelection$2 = selectionGesturesKt$mouseSelection$1;
        Object objG = selectionGesturesKt$mouseSelection$2.f5076d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = selectionGesturesKt$mouseSelection$2.f5077e;
        int i4 = 0;
        int i5 = 1;
        try {
            try {
                if (i3 == 0) {
                    kotlin.l.b(objG);
                    androidx.compose.ui.input.pointer.q qVar4 = (androidx.compose.ui.input.pointer.q) jVar2.f7545a.get(0);
                    if (androidx.compose.ui.input.pointer.y.g(jVar2.f7548e)) {
                        long jE = qVar4.e();
                        p0 p0Var = (p0) qVar3.f15518d;
                        i1 i1Var2 = p0Var.f5195d;
                        if (i1Var2 == null || i1Var2.d() == null || !p0Var.l()) {
                            z2 = false;
                        } else {
                            p0Var.s = -1;
                            androidx.compose.ui.focus.r rVar = p0Var.f5202k;
                            if (rVar != null) {
                                androidx.compose.ui.focus.r.a(rVar);
                            }
                            qVar3.g(p0Var.o(), jE, false, v.f5222a);
                            z2 = true;
                        }
                        if (z2) {
                            qVar4.a();
                            long jD = qVar4.d();
                            o1 o1Var = new o1(qVar3, 15);
                            selectionGesturesKt$mouseSelection$2.f5074a = g0Var2;
                            selectionGesturesKt$mouseSelection$2.b = qVar3;
                            selectionGesturesKt$mouseSelection$2.f5077e = 1;
                            objG = androidx.compose.foundation.gestures.w.g(g0Var2, jD, o1Var, selectionGesturesKt$mouseSelection$2);
                            if (objG == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            if (((Boolean) objG).booleanValue()) {
                                list = g0Var2.f7534f.s.f7545a;
                                size = list.size();
                                while (i4 < size) {
                                    qVar2 = (androidx.compose.ui.input.pointer.q) list.get(i4);
                                    if (androidx.compose.ui.input.pointer.y.c(qVar2)) {
                                        qVar2.a();
                                    }
                                    i4++;
                                }
                            }
                            qVar3.f();
                        }
                    } else {
                        int iS = jVar.s();
                        defpackage.e eVar2 = v.f5222a;
                        if (iS != 1) {
                            eVar = iS != 2 ? v.f5223c : v.b;
                        } else {
                            eVar = eVar2;
                        }
                        long jE2 = qVar4.e();
                        int iS2 = jVar.s();
                        p0 p0Var2 = (p0) qVar3.f15518d;
                        if (!p0Var2.l() || p0Var2.o().f8540a.b.length() == 0 || (i1Var = p0Var2.f5195d) == null || i1Var.d() == null) {
                            z = false;
                        } else {
                            androidx.compose.ui.focus.r rVar2 = p0Var2.f5202k;
                            if (rVar2 != null) {
                                androidx.compose.ui.focus.r.a(rVar2);
                            }
                            p0Var2.n = jE2;
                            p0Var2.s = -1;
                            p0Var2.h(true);
                            long jG = qVar3.g(p0Var2.o(), p0Var2.n, true, eVar);
                            if (iS2 >= 2) {
                                qVar3.b = true;
                                qVar3.f15517c = new androidx.compose.ui.text.a1(jG);
                            }
                            z = true;
                        }
                        if (z) {
                            ref$BooleanRef = new Ref$BooleanRef();
                            ref$BooleanRef.f87424a = !eVar.equals(eVar2);
                            long jD2 = qVar4.d();
                            u0 u0Var = new u0(i5, qVar3, eVar, ref$BooleanRef);
                            selectionGesturesKt$mouseSelection$2.f5074a = g0Var2;
                            selectionGesturesKt$mouseSelection$2.b = qVar3;
                            selectionGesturesKt$mouseSelection$2.f5075c = ref$BooleanRef;
                            selectionGesturesKt$mouseSelection$2.f5077e = 2;
                            objG = androidx.compose.foundation.gestures.w.g(g0Var2, jD2, u0Var, selectionGesturesKt$mouseSelection$2);
                        }
                    }
                } else if (i3 == 1) {
                    qVar3 = selectionGesturesKt$mouseSelection$2.b;
                    g0Var2 = selectionGesturesKt$mouseSelection$2.f5074a;
                    kotlin.l.b(objG);
                    if (((Boolean) objG).booleanValue()) {
                        list = g0Var2.f7534f.s.f7545a;
                        size = list.size();
                        while (i4 < size) {
                            qVar2 = (androidx.compose.ui.input.pointer.q) list.get(i4);
                            if (androidx.compose.ui.input.pointer.y.c(qVar2)) {
                                qVar2.a();
                            }
                            i4++;
                        }
                    }
                    qVar3.f();
                } else {
                    if (i3 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Ref$BooleanRef ref$BooleanRef2 = selectionGesturesKt$mouseSelection$2.f5075c;
                    qVar3 = selectionGesturesKt$mouseSelection$2.b;
                    androidx.compose.ui.input.pointer.g0 g0Var3 = selectionGesturesKt$mouseSelection$2.f5074a;
                    kotlin.l.b(objG);
                    ref$BooleanRef = ref$BooleanRef2;
                    g0Var2 = g0Var3;
                    if (((Boolean) objG).booleanValue() && ref$BooleanRef.f87424a) {
                        List list2 = g0Var2.f7534f.s.f7545a;
                        int size2 = list2.size();
                        while (i4 < size2) {
                            androidx.compose.ui.input.pointer.q qVar5 = (androidx.compose.ui.input.pointer.q) list2.get(i4);
                            if (androidx.compose.ui.input.pointer.y.c(qVar5)) {
                                qVar5.a();
                            }
                            i4++;
                        }
                    }
                    qVar3.f();
                }
                return Unit.f87273a;
            } catch (Throwable th) {
                qVar3.f();
                throw th;
            }
        } catch (Throwable th2) {
            qVar3.f();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ae, code lost:
    
        if (r15 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object g(androidx.compose.ui.input.pointer.g0 g0Var, q1 q1Var, androidx.compose.ui.input.pointer.j jVar, BaseContinuationImpl baseContinuationImpl) {
        SelectionGesturesKt$touchSelectionFirstPress$1 selectionGesturesKt$touchSelectionFirstPress$1;
        androidx.compose.ui.input.pointer.q qVar;
        if (baseContinuationImpl instanceof SelectionGesturesKt$touchSelectionFirstPress$1) {
            selectionGesturesKt$touchSelectionFirstPress$1 = (SelectionGesturesKt$touchSelectionFirstPress$1) baseContinuationImpl;
            int i2 = selectionGesturesKt$touchSelectionFirstPress$1.f5081e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$touchSelectionFirstPress$1.f5081e = i2 - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$touchSelectionFirstPress$1 = new SelectionGesturesKt$touchSelectionFirstPress$1(baseContinuationImpl);
            }
        } else {
            selectionGesturesKt$touchSelectionFirstPress$1 = new SelectionGesturesKt$touchSelectionFirstPress$1(baseContinuationImpl);
        }
        Object objC = selectionGesturesKt$touchSelectionFirstPress$1.f5080d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = selectionGesturesKt$touchSelectionFirstPress$1.f5081e;
        try {
            if (i3 == 0) {
                kotlin.l.b(objC);
                qVar = (androidx.compose.ui.input.pointer.q) CollectionsKt.U(jVar.f7545a);
                long jD = qVar.d();
                selectionGesturesKt$touchSelectionFirstPress$1.f5078a = g0Var;
                selectionGesturesKt$touchSelectionFirstPress$1.b = q1Var;
                selectionGesturesKt$touchSelectionFirstPress$1.f5079c = qVar;
                selectionGesturesKt$touchSelectionFirstPress$1.f5081e = 1;
                objC = androidx.compose.foundation.gestures.w.c(g0Var, jD, selectionGesturesKt$touchSelectionFirstPress$1);
                if (objC == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                androidx.compose.ui.input.pointer.q qVar2 = selectionGesturesKt$touchSelectionFirstPress$1.f5079c;
                q1Var = selectionGesturesKt$touchSelectionFirstPress$1.b;
                androidx.compose.ui.input.pointer.g0 g0Var2 = selectionGesturesKt$touchSelectionFirstPress$1.f5078a;
                kotlin.l.b(objC);
                qVar = qVar2;
                g0Var = g0Var2;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q1Var = selectionGesturesKt$touchSelectionFirstPress$1.b;
                g0Var = selectionGesturesKt$touchSelectionFirstPress$1.f5078a;
                kotlin.l.b(objC);
            }
            if (((Boolean) objC).booleanValue()) {
                List list = g0Var.f7534f.s.f7545a;
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    androidx.compose.ui.input.pointer.q qVar3 = (androidx.compose.ui.input.pointer.q) list.get(i4);
                    if (androidx.compose.ui.input.pointer.y.c(qVar3)) {
                        qVar3.a();
                    }
                }
                q1Var.b();
            } else {
                q1Var.onCancel();
            }
            return Unit.f87273a;
            androidx.compose.ui.input.pointer.q qVar4 = (androidx.compose.ui.input.pointer.q) objC;
            if (qVar4 != null) {
                if (androidx.compose.ui.geometry.b.c(androidx.compose.ui.geometry.b.f(qVar.e(), qVar4.e())) < androidx.compose.foundation.gestures.w.j(g0Var.g(), qVar.j())) {
                    q1Var.d(qVar4.e(), z.a());
                    long jD2 = qVar4.d();
                    m1 m1Var = new m1(q1Var, 1);
                    selectionGesturesKt$touchSelectionFirstPress$1.f5078a = g0Var;
                    selectionGesturesKt$touchSelectionFirstPress$1.b = q1Var;
                    selectionGesturesKt$touchSelectionFirstPress$1.f5079c = null;
                    selectionGesturesKt$touchSelectionFirstPress$1.f5081e = 2;
                    objC = androidx.compose.foundation.gestures.w.g(g0Var, jD2, m1Var, selectionGesturesKt$touchSelectionFirstPress$1);
                }
            }
            return Unit.f87273a;
        } catch (CancellationException e2) {
            q1Var.onCancel();
            throw e2;
        }
    }
}

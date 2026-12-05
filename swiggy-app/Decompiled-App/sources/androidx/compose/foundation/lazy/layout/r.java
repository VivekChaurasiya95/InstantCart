package androidx.compose.foundation.lazy.layout;

import android.view.View;
import androidx.compose.foundation.d2;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.a2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {
    public static final void a(final Function0 function0, final androidx.compose.ui.q qVar, final c1 c1Var, final s0 s0Var, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1055276397);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16) | (i0Var.g(c1Var) ? 256 : 128) | (i0Var.g(s0Var) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            final androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(function0, i0Var);
            l0.b(androidx.compose.runtime.internal.g.d(-933153643, new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.lazy.layout.p0
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.ui.q qVarThen;
                    androidx.compose.runtime.saveable.c cVar = (androidx.compose.runtime.saveable.c) obj;
                    ((Integer) obj3).getClass();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                    Object objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = new n0(cVar, new h0(h1VarW, 1));
                        i0Var2.t0(objU);
                    }
                    final n0 n0Var = (n0) objU;
                    Object objU2 = i0Var2.U();
                    if (objU2 == w0Var) {
                        e1 e1Var = new e1();
                        e1Var.f3971a = n0Var;
                        androidx.collection.h0 h0Var = androidx.collection.t0.f2197a;
                        e1Var.b = new androidx.collection.h0();
                        objU2 = new a2(e1Var);
                        i0Var2.t0(objU2);
                    }
                    final a2 a2Var = (a2) objU2;
                    final c1 c1Var2 = c1Var;
                    if (c1Var2 != null) {
                        i0Var2.j0(1743490539);
                        i0Var2.j0(887527095);
                        final s1 s1Var = u1.f4077a;
                        if (s1Var != null) {
                            i0Var2.j0(1345554384);
                        } else {
                            i0Var2.j0(1345603457);
                            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                            boolean zG = i0Var2.g(view);
                            Object objU3 = i0Var2.U();
                            if (zG || objU3 == w0Var) {
                                Object tag = view.getTag(d2.compose_prefetch_scheduler);
                                s1 aVar = tag instanceof s1 ? (s1) tag : null;
                                if (aVar == null) {
                                    aVar = new a(view);
                                    view.setTag(d2.compose_prefetch_scheduler, aVar);
                                }
                                objU3 = aVar;
                                i0Var2.t0(objU3);
                            }
                            s1Var = (s1) objU3;
                        }
                        i0Var2.s(false);
                        i0Var2.s(false);
                        Object[] objArr = {c1Var2, n0Var, a2Var, s1Var};
                        boolean zG2 = i0Var2.g(c1Var2) | i0Var2.i(n0Var) | i0Var2.i(a2Var) | i0Var2.i(s1Var);
                        Object objU4 = i0Var2.U();
                        if (zG2 || objU4 == w0Var) {
                            objU4 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.r0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    r1 r1Var = new r1(n0Var, a2Var, s1Var);
                                    c1 c1Var3 = c1Var2;
                                    c1Var3.f3950c = r1Var;
                                    return new androidx.activity.compose.e(c1Var3, 3);
                                }
                            };
                            i0Var2.t0(objU4);
                        }
                        androidx.compose.runtime.j.f(objArr, (Function1) objU4, i0Var2);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(1744076749);
                        i0Var2.s(false);
                    }
                    int i4 = d1.f3967a;
                    androidx.compose.ui.q qVar2 = qVar;
                    if (c1Var2 != null && (qVarThen = qVar2.then(new x1(c1Var2))) != null) {
                        qVar2 = qVarThen;
                    }
                    boolean zG3 = i0Var2.g(n0Var);
                    s0 s0Var2 = s0Var;
                    boolean zG4 = zG3 | i0Var2.g(s0Var2);
                    Object objU5 = i0Var2.U();
                    if (zG4 || objU5 == w0Var) {
                        objU5 = new androidx.compose.foundation.contextmenu.f(5, n0Var, s0Var2);
                        i0Var2.t0(objU5);
                    }
                    androidx.compose.ui.layout.f0.c(a2Var, qVar2, (Function2) objU5, i0Var2, 8);
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 6);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(qVar, c1Var, s0Var, i2) { // from class: androidx.compose.foundation.lazy.layout.q0
                public final /* synthetic */ androidx.compose.ui.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ c1 f4051c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ s0 f4052d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    r.a(this.f4050a, this.b, this.f4051c, this.f4052d, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(o0 o0Var, Object obj, int i2, Object obj2, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1439843069);
        int i4 = (i0Var.g(o0Var) ? 4 : 2) | i3 | (i0Var.g(obj) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128) | (i0Var.g(obj2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            ((androidx.compose.runtime.saveable.c) obj).e(obj2, androidx.compose.runtime.internal.g.d(980966366, new androidx.compose.animation.core.i1(i2, o0Var, obj2), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(o0Var, obj, i2, obj2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc A[Catch: ItemFoundInScroll -> 0x01ca, TryCatch #5 {ItemFoundInScroll -> 0x01ca, blocks: (B:37:0x00c7, B:38:0x00c9, B:39:0x00cc, B:58:0x0127, B:40:0x00d5, B:41:0x00e0), top: B:118:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d5 A[Catch: ItemFoundInScroll -> 0x01ca, TryCatch #5 {ItemFoundInScroll -> 0x01ca, blocks: (B:37:0x00c7, B:38:0x00c9, B:39:0x00cc, B:58:0x0127, B:40:0x00d5, B:41:0x00e0), top: B:118:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0 A[Catch: ItemFoundInScroll -> 0x01ca, TRY_LEAVE, TryCatch #5 {ItemFoundInScroll -> 0x01ca, blocks: (B:37:0x00c7, B:38:0x00c9, B:39:0x00cc, B:58:0x0127, B:40:0x00d5, B:41:0x00e0), top: B:118:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec A[Catch: ItemFoundInScroll -> 0x01c4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {ItemFoundInScroll -> 0x01c4, blocks: (B:35:0x00c3, B:43:0x00ec, B:57:0x0116, B:59:0x012c, B:63:0x0141, B:67:0x0149), top: B:112:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:54:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0113  */
    /* JADX WARN: Code duplicated, block: B:56:0x0115  */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0140  */
    /* JADX WARN: Code duplicated, block: B:65:0x0144  */
    /* JADX WARN: Code duplicated, block: B:66:0x0147  */
    /* JADX WARN: Code duplicated, block: B:76:0x0199  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0199 -> B:18:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(androidx.compose.foundation.lazy.a0 r28, int r29, int r30, int r31, androidx.compose.ui.unit.d r32, kotlin.coroutines.jvm.internal.ContinuationImpl r33) {
        /*
            Method dump skipped, instruction units count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.r.c(androidx.compose.foundation.lazy.a0, int, int, int, androidx.compose.ui.unit.d, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final boolean d(boolean z, androidx.compose.foundation.lazy.a0 a0Var, int i2, int i3) {
        if (z) {
            if (a0Var.c() > i2) {
                return true;
            }
            return a0Var.c() == i2 && a0Var.d() > i3;
        }
        if (a0Var.c() < i2) {
            return true;
        }
        return a0Var.c() == i2 && a0Var.d() < i3;
    }

    public static final List e(h hVar, int i2, int i3, ArrayList arrayList, androidx.collection.a0 a0Var, int i4, int i5, int i6, Function1 function1) {
        int i7;
        androidx.collection.a0 a0Var2;
        long j2;
        long j3;
        int i8;
        Object obj;
        int i9;
        if (hVar == null || arrayList.isEmpty() || (i7 = a0Var.b) == 0) {
            return EmptyList.f87280a;
        }
        int i10 = -1;
        if (i3 - i2 < 0 || i7 == 0) {
            a0Var2 = androidx.collection.o.f2176a;
        } else {
            IntRange intRangeK = kotlin.ranges.r.k(0, i7);
            int i11 = intRangeK.f87487a;
            int i12 = intRangeK.b;
            int iC = -1;
            if (i11 <= i12) {
                while (a0Var.c(i11) <= i2) {
                    iC = a0Var.c(i11);
                    if (i11 == i12) {
                        break;
                    }
                    i11++;
                }
            }
            if (iC == -1) {
                a0Var2 = androidx.collection.o.f2176a;
            } else {
                androidx.collection.a0 a0Var3 = androidx.collection.o.f2176a;
                a0Var2 = new androidx.collection.a0(1);
                a0Var2.a(iC);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            Object obj2 = arrayList.get(i13);
            int index = ((u0) obj2).getIndex();
            int[] iArr = a0Var.f2098a;
            int i14 = a0Var.b;
            for (int i15 = 0; i15 < i14; i15++) {
                if (iArr[i15] == index) {
                    arrayList3.add(obj2);
                    break;
                }
            }
        }
        int[] iArr2 = a0Var2.f2098a;
        int i16 = a0Var2.b;
        int i17 = 0;
        while (i17 < i16) {
            int i18 = iArr2[i17];
            Iterator it = arrayList.iterator();
            int i19 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i19 = i10;
                    break;
                }
                if (((u0) it.next()).getIndex() == i18) {
                    break;
                }
                i19++;
            }
            u0 u0Var = i19 == i10 ? (u0) function1.invoke(Integer.valueOf(i18)) : (u0) arrayList.remove(i19);
            int iF = u0Var.f();
            if (i19 == i10) {
                j2 = 4294967295L;
                i8 = Integer.MIN_VALUE;
            } else {
                long jI = u0Var.i(0);
                if (u0Var.d()) {
                    j2 = 4294967295L;
                    j3 = jI & 4294967295L;
                } else {
                    j2 = 4294967295L;
                    j3 = jI >> 32;
                }
                i8 = (int) j3;
            }
            int size2 = arrayList3.size();
            int i20 = 0;
            while (true) {
                if (i20 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i20);
                if (((u0) obj).getIndex() != i18) {
                    break;
                }
                i20++;
            }
            u0 u0Var2 = (u0) obj;
            if (u0Var2 != null) {
                long jI2 = u0Var2.i(0);
                i9 = (int) (u0Var2.d() ? jI2 & j2 : jI2 >> 32);
            } else {
                i9 = Integer.MIN_VALUE;
            }
            int iMax = i8 == Integer.MIN_VALUE ? -i4 : Math.max(-i4, i8);
            if (i9 != Integer.MIN_VALUE) {
                iMax = Math.min(iMax, i9 - iF);
            }
            u0Var.h();
            u0Var.e(iMax, 0, i5, i6);
            arrayList2.add(u0Var);
            i17++;
            i10 = -1;
        }
        return arrayList2;
    }

    public static androidx.compose.runtime.h1 f() {
        return androidx.compose.runtime.t.o(Unit.f87273a, androidx.compose.runtime.w0.f6820c);
    }

    public static final void j(androidx.compose.runtime.h1 h1Var) {
        h1Var.setValue(Unit.f87273a);
    }

    public static final boolean k(androidx.compose.foundation.lazy.a0 a0Var, int i2) {
        return i2 <= a0Var.e() && a0Var.c() <= i2;
    }

    public static final androidx.compose.ui.q l(x xVar, f.b bVar, Orientation orientation) {
        return new q(xVar, bVar, orientation);
    }

    public Object g(int i2) {
        m mVarB = h().b(i2);
        return mVarB.f4025c.getType().invoke(Integer.valueOf(i2 - mVarB.f4024a));
    }

    public abstract o1 h();

    public Object i(int i2) {
        Object objInvoke;
        m mVarB = h().b(i2);
        int i3 = i2 - mVarB.f4024a;
        Function1 key = mVarB.f4025c.getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(i3))) == null) ? new DefaultLazyKey(i2) : objInvoke;
    }
}

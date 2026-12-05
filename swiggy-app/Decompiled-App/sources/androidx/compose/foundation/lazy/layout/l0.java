package androidx.compose.foundation.lazy.layout;

import androidx.camera.camera2.internal.d2;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.k2;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.z2;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0[] f4022a = new d0[0];
    public static final d2 b = new d2(3);

    public static final void a(Object obj, int i2, z0 z0Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        x0 x0Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(872548579);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.i(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.i(z0Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.i(fVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            boolean zG = i0Var.g(obj) | i0Var.g(z0Var);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new x0(obj, z0Var);
                i0Var.t0(objU);
            }
            x0 x0Var2 = (x0) objU;
            x0Var2.f4087c = i2;
            androidx.compose.runtime.h1 h1Var = x0Var2.f4091g;
            androidx.compose.runtime.x xVar = androidx.compose.ui.layout.r1.f7694a;
            androidx.compose.ui.layout.q1 q1Var = (androidx.compose.ui.layout.q1) i0Var.k(xVar);
            androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
            Function1 function1E = fVarD != null ? fVarD.e() : null;
            androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
            try {
                if (q1Var != ((androidx.compose.ui.layout.q1) ((w2) h1Var).getValue())) {
                    ((w2) h1Var).setValue(q1Var);
                    if (x0Var2.f4088d > 0) {
                        x0 x0Var3 = x0Var2.f4089e;
                        if (x0Var3 != null) {
                            x0Var3.b();
                        }
                        if (q1Var != null) {
                            x0Var = (x0) q1Var;
                            x0Var.a();
                        } else {
                            x0Var = null;
                        }
                        x0Var2.f4089e = x0Var;
                    }
                }
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                boolean zG2 = i0Var.g(x0Var2);
                Object objU2 = i0Var.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = new s(x0Var2, 2);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.e(x0Var2, (Function1) objU2, i0Var);
                androidx.compose.runtime.j.a(xVar.a(x0Var2), fVar, i0Var, ((i4 >> 6) & 112) | 8);
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                throw th;
            }
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(obj, i2, z0Var, fVar, i3, 0);
        }
    }

    public static final void b(final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-709502251);
        int i3 = 1;
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            z2 z2Var = androidx.compose.runtime.saveable.h.f6682a;
            androidx.compose.runtime.saveable.f fVar2 = (androidx.compose.runtime.saveable.f) i0Var.k(z2Var);
            androidx.compose.runtime.saveable.d dVarI = in.swiggy.android.instamart_widgets.di.a.I(i0Var);
            Object[] objArr = {fVar2};
            androidx.work.impl.model.e eVar = new androidx.work.impl.model.e(i3, new k2(5), new androidx.activity.compose.i(17, fVar2, dVarI));
            boolean zI = i0Var.i(fVar2) | i0Var.i(dVarI);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.activity.compose.g(4, fVar2, dVarI);
                i0Var.t0(objU);
            }
            m1 m1Var = (m1) androidx.compose.runtime.saveable.k.b(objArr, eVar, (Function0) objU, i0Var, 0);
            androidx.compose.runtime.j.a(z2Var.a(m1Var), androidx.compose.runtime.internal.g.d(-412824043, new androidx.compose.foundation.contextmenu.f(6, fVar, m1Var), i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(i2) { // from class: androidx.compose.foundation.lazy.layout.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(7);
                    l0.b(this.f4036a, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final int c(int i2, androidx.compose.runtime.collection.c cVar) {
        int i3 = cVar.f6311c - 1;
        int i4 = 0;
        while (i4 < i3) {
            int iA = defpackage.w.a(i3, i4, 2, i4);
            Object[] objArr = cVar.f6310a;
            int i5 = ((m) objArr[iA]).f4024a;
            if (i5 != i2) {
                if (i5 < i2) {
                    i4 = iA + 1;
                    if (i2 < ((m) objArr[i4]).f4024a) {
                    }
                } else {
                    i3 = iA - 1;
                }
            }
            return iA;
        }
        return i4;
    }

    public static final List d(o0 o0Var, z0 z0Var, f.b bVar) {
        IntRange intRange;
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) bVar.f27420a;
        if (!(cVar.f6311c != 0) && z0Var.f4098a.isEmpty()) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        if (((androidx.compose.runtime.collection.c) bVar.f27420a).f6311c != 0) {
            int i2 = cVar.f6311c;
            if (i2 == 0) {
                com.google.gson.internal.c.u("MutableVector is empty.");
                return null;
            }
            Object[] objArr = cVar.f6310a;
            int i3 = ((p) objArr[0]).f4039a;
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = ((p) objArr[i4]).f4039a;
                if (i5 < i3) {
                    i3 = i5;
                }
            }
            if (i3 < 0) {
                androidx.compose.foundation.internal.a.a("negative minIndex");
            }
            int i6 = cVar.f6311c;
            if (i6 == 0) {
                com.google.gson.internal.c.u("MutableVector is empty.");
                return null;
            }
            Object[] objArr2 = cVar.f6310a;
            int i7 = ((p) objArr2[0]).b;
            for (int i8 = 0; i8 < i6; i8++) {
                int i9 = ((p) objArr2[i8]).b;
                if (i9 > i7) {
                    i7 = i9;
                }
            }
            intRange = new IntRange(i3, Math.min(i7, o0Var.b() - 1), 1);
        } else {
            IntRange.f87476e.getClass();
            intRange = IntRange.f87477f;
        }
        int size = z0Var.f4098a.size();
        for (int i10 = 0; i10 < size; i10++) {
            x0 x0Var = (x0) z0Var.get(i10);
            int iE = e(x0Var.f4087c, o0Var, x0Var.f4086a);
            int i11 = intRange.f87487a;
            if ((iE > intRange.b || i11 > iE) && iE >= 0 && iE < o0Var.b()) {
                arrayList.add(Integer.valueOf(iE));
            }
        }
        int i12 = intRange.f87487a;
        int i13 = intRange.b;
        if (i12 <= i13) {
            while (true) {
                arrayList.add(Integer.valueOf(i12));
                if (i12 == i13) {
                    break;
                }
                i12++;
            }
        }
        return arrayList;
    }

    public static final int e(int i2, o0 o0Var, Object obj) {
        int iC;
        return (obj == null || o0Var.b() == 0 || (i2 < o0Var.b() && obj.equals(o0Var.d(i2))) || (iC = o0Var.c(obj)) == -1) ? i2 : iC;
    }

    public static final androidx.compose.ui.q f(androidx.compose.ui.q qVar, kotlin.reflect.h hVar, g1 g1Var, Orientation orientation, boolean z) {
        return qVar.then(new h1(hVar, g1Var, orientation, z));
    }

    public static final List g(int i2, int i3, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return EmptyList.f87280a;
        }
        ArrayList arrayListG0 = CollectionsKt.G0(list);
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            u0 u0Var = (u0) arrayList.get(i4);
            int index = u0Var.getIndex();
            if (i2 <= index && index <= i3) {
                arrayListG0.add(u0Var);
            }
        }
        kotlin.collections.e0.t(arrayListG0, b);
        return arrayListG0;
    }
}

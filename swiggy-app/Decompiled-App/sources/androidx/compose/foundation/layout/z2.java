package androidx.compose.foundation.layout;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f3707a = new o0();
    public static final androidx.activity.m0 b = new androidx.activity.m0(24);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.activity.m0 f3708c = new androidx.activity.m0(25);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.activity.m0 f3709d = new androidx.activity.m0(26);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.appcompat.app.c0 f3710e = new androidx.appcompat.app.c0(26);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.appcompat.app.c0 f3711f = new androidx.appcompat.app.c0(27);

    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x0087  */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0092  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public static final void a(androidx.compose.ui.q qVar, androidx.compose.ui.c cVar, boolean z, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        androidx.compose.ui.c cVar2;
        androidx.compose.ui.q qVar2;
        boolean z4;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.ui.c cVar3;
        androidx.compose.ui.layout.z0 z0VarD;
        boolean z5;
        boolean zG;
        Object objU;
        int i6;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(380139498);
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= i0Var.g(cVar) ? 32 : 16;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i4 |= i0Var.h(z2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.i(fVar)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i5 = 1;
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var.Z(i4 & 1, z3)) {
                if (i7 != 0) {
                    qVar = androidx.compose.ui.n.b;
                }
                if (i8 != 0) {
                    cVar3 = androidx.compose.ui.b.f6879a;
                } else {
                    cVar3 = cVar;
                }
                if (i9 != 0) {
                    z2 = false;
                }
                z0VarD = r.d(cVar3, z2);
                if ((i4 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zG = z5 | i0Var.g(z0VarD);
                objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new androidx.compose.foundation.contextmenu.f(i5, z0VarD, fVar);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.layout.f0.b(qVar, (Function2) objU, i0Var, i4 & 14, 0);
                cVar2 = cVar3;
                z4 = z2;
                qVar2 = qVar;
            } else {
                i0Var.c0();
                cVar2 = cVar;
                qVar2 = qVar;
                z4 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new x(qVar2, cVar2, z4, fVar, i2, i3);
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i2 & 3072) == 0) {
            if (i0Var.i(fVar)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        i5 = 1;
        if ((i4 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var.Z(i4 & 1, z3)) {
            if (i7 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            if (i8 != 0) {
                cVar3 = androidx.compose.ui.b.f6879a;
            } else {
                cVar3 = cVar;
            }
            if (i9 != 0) {
                z2 = false;
            }
            z0VarD = r.d(cVar3, z2);
            if ((i4 & 7168) == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            zG = z5 | i0Var.g(z0VarD);
            objU = i0Var.U();
            if (zG) {
                objU = new androidx.compose.foundation.contextmenu.f(i5, z0VarD, fVar);
                i0Var.t0(objU);
            } else {
                objU = new androidx.compose.foundation.contextmenu.f(i5, z0VarD, fVar);
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.f0.b(qVar, (Function2) objU, i0Var, i4 & 14, 0);
            cVar2 = cVar3;
            z4 = z2;
            qVar2 = qVar;
        } else {
            i0Var.c0();
            cVar2 = cVar;
            qVar2 = qVar;
            z4 = z2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new x(qVar2, cVar2, z4, fVar, i2, i3);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, g gVar, j jVar, z0 z0Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6887j;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1956591841);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(gVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(jVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(fVar2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.e(Integer.MAX_VALUE) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.e(Integer.MAX_VALUE) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.g(z0Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var.i(fVar) ? 8388608 : 4194304;
        }
        int i5 = i3;
        if (i0Var.Z(i5 & 1, (i5 & 4793491) != 4793490)) {
            int i6 = i5 & 3670016;
            boolean z = i6 == 1048576;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new w0(z0Var.f3706a);
                i0Var.t0(objU);
            }
            w0 w0Var2 = (w0) objU;
            int i7 = i5 >> 3;
            boolean zG = ((((i7 & 14) ^ 6) > 4 && i0Var.g(gVar)) || (i7 & 6) == 4) | ((((i7 & 112) ^ 48) > 32 && i0Var.g(jVar)) || (i7 & 48) == 32) | ((((i7 & 896) ^ 384) > 256 && i0Var.g(fVar2)) || (i7 & 384) == 256) | ((((i7 & 7168) ^ 3072) > 2048 && i0Var.e(Integer.MAX_VALUE)) || (i7 & 3072) == 2048) | ((((57344 & i7) ^ 24576) > 16384 && i0Var.e(Integer.MAX_VALUE)) || (i7 & 24576) == 16384) | i0Var.g(w0Var2);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                i4 = i6;
                y0 y0Var = new y0(gVar, jVar, gVar.e(), new g0(fVar2), jVar.e(), w0Var2);
                i0Var.t0(y0Var);
                objU2 = y0Var;
            } else {
                i4 = i6;
            }
            y0 y0Var2 = (y0) objU2;
            boolean z2 = (i4 == 1048576) | ((i5 & 29360128) == 8388608) | ((i5 & 458752) == 131072);
            Object objU3 = i0Var.U();
            Object obj = objU3;
            if (z2 || objU3 == w0Var) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new androidx.compose.runtime.internal.f(new s0(fVar, 0), true, -1192950673));
                z0Var.getClass();
                int i8 = t0.f3650a[z0Var.f3706a.ordinal()];
                i0Var.t0(arrayList);
                obj = arrayList;
            }
            androidx.compose.runtime.internal.f fVarB = androidx.compose.ui.layout.i0.b((List) obj);
            boolean zG2 = i0Var.g(y0Var2);
            Object objU4 = i0Var.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new androidx.compose.ui.layout.e1(y0Var2);
                i0Var.t0(objU4);
            }
            androidx.compose.ui.layout.z0 z0Var2 = (androidx.compose.ui.layout.z0) objU4;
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
            androidx.compose.runtime.j.r(i0Var, z0Var2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            defpackage.w.B(0, fVarB, i0Var, true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.r1(qVar, gVar, jVar, z0Var, fVar, i2, 1);
        }
    }

    public static final void c(androidx.compose.ui.q qVar, g gVar, j jVar, androidx.compose.ui.f fVar, int i2, int i3, androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.m mVar, int i4, int i5) {
        int i6;
        j jVar2;
        int i7;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1303174015);
        if ((i4 & 6) == 0) {
            i6 = (i0Var.g(qVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var.g(gVar) ? 32 : 16;
        }
        int i8 = i5 & 4;
        if (i8 != 0) {
            i6 |= 384;
        } else if ((i4 & 384) == 0) {
            i6 |= i0Var.g(jVar) ? 256 : 128;
        }
        int i9 = i6 | 224256;
        if ((i4 & 1572864) == 0) {
            i9 |= i0Var.i(fVar2) ? 1048576 : 524288;
        }
        if (i0Var.Z(i9 & 1, (599187 & i9) != 599186)) {
            if (i8 != 0) {
                jVar = k.f3587c;
            }
            fVar = androidx.compose.ui.b.f6887j;
            j jVar3 = jVar;
            b(qVar, gVar, jVar3, z0.b, fVar2, i0Var, (i9 & 14) | 1572864 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (57344 & i9) | (458752 & i9) | ((i9 << 3) & 29360128));
            i2 = Integer.MAX_VALUE;
            i7 = Integer.MAX_VALUE;
            jVar2 = jVar3;
        } else {
            i0Var.c0();
            jVar2 = jVar;
            i7 = i3;
        }
        androidx.compose.ui.f fVar3 = fVar;
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r0(qVar, gVar, jVar2, fVar3, i2, i7, fVar2, i4, i5);
        }
    }

    public static int d(int i2, int i3, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i3, i2);
        List list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i4);
            float fD = n1.d(n1.c(y0Var));
            if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                int iMin2 = Math.min(y0Var.O(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, y0Var.b(iMin2));
            } else if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 += fD;
            }
        }
        int iRound = f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i2 - iMin, 0) / f2);
        int size2 = list2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) list.get(i5);
            float fD2 = n1.d(n1.c(y0Var2));
            if (fD2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                iMax = Math.max(iMax, y0Var2.b(iRound != Integer.MAX_VALUE ? Math.round(iRound * fD2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public static int e(int i2, int i3, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i4 = 0;
        float f2 = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i5);
            float fD = n1.d(n1.c(y0Var));
            int iO = y0Var.O(i2);
            if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i4 += iO;
            } else if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 += fD;
                iMax = Math.max(iMax, Math.round(iO / fD));
            }
        }
        return ((list.size() - 1) * i3) + Math.round(iMax * f2) + i4;
    }

    public static int f(int i2, int i3, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i3, i2);
        List list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i4);
            float fD = n1.d(n1.c(y0Var));
            if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                int iMin2 = Math.min(y0Var.O(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, y0Var.y(iMin2));
            } else if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 += fD;
            }
        }
        int iRound = f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i2 - iMin, 0) / f2);
        int size2 = list2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) list.get(i5);
            float fD2 = n1.d(n1.c(y0Var2));
            if (fD2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                iMax = Math.max(iMax, y0Var2.y(iRound != Integer.MAX_VALUE ? Math.round(iRound * fD2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public static int g(int i2, int i3, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i4 = 0;
        float f2 = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i5);
            float fD = n1.d(n1.c(y0Var));
            int iH = y0Var.H(i2);
            if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i4 += iH;
            } else if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 += fD;
                iMax = Math.max(iMax, Math.round(iH / fD));
            }
        }
        return ((list.size() - 1) * i3) + Math.round(iMax * f2) + i4;
    }

    public static final j1 h(x2 x2Var, androidx.compose.runtime.m mVar) {
        return new j1(x2Var, (androidx.compose.ui.unit.d) ((androidx.compose.runtime.i0) mVar).k(androidx.compose.ui.platform.i1.f8066h));
    }

    public static final androidx.compose.ui.q i(androidx.compose.ui.q qVar) {
        return qVar.then(new p2(androidx.compose.ui.platform.t1.a(), f3708c));
    }

    public static final void j(androidx.compose.ui.layout.y0 y0Var, y0 y0Var2, long j2, Function1 function1) {
        if (n1.d(n1.c(y0Var)) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            y0Var2.getClass();
            y0Var.y(y0Var.H(Integer.MAX_VALUE));
            return;
        }
        n1.c(y0Var);
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        function1.invoke(t1VarR);
        y0Var2.getClass();
        t1VarR.m0();
        t1VarR.k0();
    }

    public static final androidx.compose.ui.q k(androidx.compose.ui.q qVar) {
        return qVar.then(new p2(androidx.compose.ui.platform.t1.a(), f3709d));
    }

    public static final t1 l(b bVar) {
        return new t1(bVar);
    }

    public static final androidx.compose.ui.q m(androidx.compose.ui.q qVar) {
        return qVar.then(new p2(androidx.compose.ui.platform.t1.a(), b));
    }

    public static final androidx.compose.ui.q n(androidx.compose.ui.q qVar, b bVar) {
        return qVar.then(new h0(bVar, androidx.compose.ui.platform.t1.a(), f3711f));
    }

    public static final androidx.compose.ui.q o(androidx.compose.ui.q qVar, b bVar) {
        return qVar.then(new h0(bVar, androidx.compose.ui.platform.t1.a(), f3710e));
    }
}

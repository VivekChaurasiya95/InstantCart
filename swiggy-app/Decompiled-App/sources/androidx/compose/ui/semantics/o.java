package androidx.compose.ui.semantics;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import androidx.collection.p0;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.x1;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.geometry.c f8244a = new androidx.compose.ui.geometry.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 10.0f);

    public static final androidx.collection.b0 a(v vVar, Function1 function1) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            t tVarA = vVar.a();
            if (tVarA.f8247c.I() && tVarA.f8247c.H()) {
                androidx.compose.ui.geometry.c cVarG = tVarA.g();
                androidx.collection.b0 b0Var = new androidx.collection.b0(48);
                androidx.appcompat.app.w wVar = new androidx.appcompat.app.w(5);
                wVar.v(com.facebook.internal.x.y0(cVarG));
                d(new androidx.appcompat.app.w(5), wVar, b0Var, tVarA, tVarA, function1);
                return b0Var;
            }
            androidx.collection.b0 b0Var2 = androidx.collection.q.f2187a;
            b0Var2.getClass();
            return b0Var2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void b(androidx.appcompat.app.w wVar, androidx.appcompat.app.w wVar2, androidx.collection.b0 b0Var, t tVar, t tVar2, Function1 function1) {
        androidx.appcompat.app.w wVar3 = wVar;
        Region region = (Region) wVar3.f330a;
        androidx.appcompat.app.w wVar4 = wVar2;
        Region region2 = (Region) wVar4.f330a;
        if (!tVar2.f8247c.I() || !tVar2.f8247c.H() || region2.isEmpty()) {
            if (tVar2.o()) {
                c(b0Var, tVar, tVar2);
                return;
            }
            return;
        }
        androidx.compose.ui.geometry.c cVarN = tVar2.n();
        if (cVarN.f()) {
            androidx.compose.ui.node.i iVarF = tVar2.f();
            if (iVarF == null) {
                androidx.compose.ui.node.t tVar3 = (androidx.compose.ui.node.t) tVar2.f8247c.G.f7780d;
                cVarN = com.facebook.internal.x.O(tVar3).G(tVar3, false);
            } else {
                cVarN = androidx.compose.ui.node.c0.b(((androidx.compose.ui.p) iVarF).f7911a, e(tVar2.f8248d, m.b) != null, false);
            }
        }
        androidx.compose.ui.unit.l lVarY0 = com.facebook.internal.x.y0(cVarN);
        wVar3.v(lVarY0);
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i2 = tVar2.f8250f;
            t tVar4 = tVar;
            if (i2 == tVar4.f8250f) {
                i2 = -1;
            }
            Rect bounds = region.getBounds();
            u uVar = new u(tVar2, new androidx.compose.ui.unit.l(bounds.left, bounds.top, bounds.right, bounds.bottom));
            androidx.collection.b0 b0Var2 = b0Var;
            b0Var2.i(i2, uVar);
            List listJ = t.j(4, tVar2);
            int size = listJ.size() - 1;
            while (-1 < size) {
                if (!((Boolean) function1.invoke(listJ.get(size))).booleanValue()) {
                    b(wVar3, wVar4, b0Var2, tVar4, (t) listJ.get(size), function1);
                }
                size--;
                wVar3 = wVar;
                wVar4 = wVar2;
                b0Var2 = b0Var;
                tVar4 = tVar;
            }
            if (g(tVar2)) {
                region2.op(lVarY0.f8734a, lVarY0.b, lVarY0.f8735c, lVarY0.f8736d, Region.Op.DIFFERENCE);
            }
        }
    }

    public static final void c(androidx.collection.b0 b0Var, t tVar, t tVar2) {
        f0 f0Var;
        t tVarL = tVar2.l();
        androidx.compose.ui.geometry.c cVarG = (tVarL == null || (f0Var = tVarL.f8247c) == null || !f0Var.I()) ? f8244a : tVarL.g();
        int i2 = tVar2.f8250f;
        if (i2 == tVar.f8250f) {
            i2 = -1;
        }
        b0Var.i(i2, new u(tVar2, com.facebook.internal.x.y0(cVarG)));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(androidx.appcompat.app.w wVar, androidx.appcompat.app.w wVar2, androidx.collection.b0 b0Var, t tVar, t tVar2, Function1 function1) {
        boolean z;
        androidx.compose.ui.geometry.c cVarB;
        g1 g1Var;
        boolean z2;
        androidx.collection.b0 b0Var2 = b0Var;
        t tVar3 = tVar;
        Function1 function2 = function1;
        int i2 = tVar3.f8250f;
        Region region = (Region) wVar.f330a;
        androidx.appcompat.app.w wVar3 = wVar2;
        Region region2 = (Region) wVar3.f330a;
        f0 f0Var = tVar2.f8247c;
        n nVar = tVar2.f8248d;
        int i3 = tVar2.f8250f;
        boolean z3 = (f0Var.I() && tVar2.f8247c.H()) ? false : true;
        if (!region2.isEmpty() || i3 == i2) {
            if (!z3 || tVar2.o()) {
                androidx.compose.ui.unit.l lVarY0 = com.facebook.internal.x.y0(tVar2.n());
                wVar.v(lVarY0);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (tVar2.o()) {
                        c(b0Var, tVar, tVar2);
                        return;
                    } else {
                        if (i3 == -1) {
                            Rect bounds = region.getBounds();
                            b0Var2.i(i3, new u(tVar2, new androidx.compose.ui.unit.l(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                b0Var2.i(i3, new u(tVar2, new androidx.compose.ui.unit.l(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List listJ = t.j(4, tVar2);
                if (nVar.f8242c) {
                    t tVarL = tVar2.l();
                    while (true) {
                        g1Var = null;
                        g1Var = null;
                        if (tVarL == null) {
                            tVarL = null;
                            break;
                        }
                        p0 p0Var = tVarL.f8248d.f8241a;
                        if (p0Var.c(w.w) || p0Var.c(w.v)) {
                            break;
                        } else {
                            tVarL = tVarL.l();
                        }
                    }
                    if (tVarL == null) {
                        z2 = false;
                    } else {
                        g1 g1VarD = tVar2.d();
                        if (g1VarD == null) {
                            g1VarD = null;
                        } else {
                            if (!g1VarD.h1().n) {
                                g1VarD = null;
                            }
                            if (g1VarD == null) {
                                g1VarD = null;
                            }
                        }
                        g1 g1VarD2 = tVarL.d();
                        if (g1VarD2 != null) {
                            if (!g1VarD2.h1().n) {
                                g1VarD2 = null;
                            }
                            if (g1VarD2 != null) {
                                g1Var = g1VarD2;
                            }
                        }
                        if (g1VarD == null || g1Var == null) {
                            z2 = false;
                        } else {
                            androidx.compose.ui.geometry.c cVarG = g1Var.G(g1VarD, false);
                            z2 = !cVarG.equals(cVarG.e(kotlin.jvm.internal.u.a(0L, com.facebook.appevents.cloudbridge.c.g0(g1Var.f7712c))));
                        }
                    }
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    androidx.appcompat.app.w wVar4 = new androidx.appcompat.app.w(5);
                    x1 x1VarF = tVar2.f();
                    if (x1VarF == null) {
                        androidx.compose.ui.node.t tVar4 = (androidx.compose.ui.node.t) tVar2.f8247c.G.f7780d;
                        cVarB = com.facebook.internal.x.O(tVar4).G(tVar4, false);
                    } else {
                        cVarB = androidx.compose.ui.node.c0.b(((androidx.compose.ui.p) x1VarF).f7911a, e(nVar, m.b) != null, false);
                    }
                    wVar4.v(com.facebook.internal.x.y0(cVarB));
                    int size = listJ.size() - 1;
                    while (-1 < size) {
                        if (!((Boolean) function2.invoke(listJ.get(size))).booleanValue()) {
                            b(new androidx.appcompat.app.w(5), wVar4, b0Var2, tVar3, (t) listJ.get(size), function2);
                        }
                        size--;
                        b0Var2 = b0Var;
                        tVar3 = tVar;
                    }
                } else {
                    int size2 = listJ.size() - 1;
                    while (-1 < size2) {
                        if (!((Boolean) function2.invoke(listJ.get(size2))).booleanValue()) {
                            d(wVar, wVar3, b0Var, tVar, (t) listJ.get(size2), function2);
                        }
                        size2--;
                        wVar3 = wVar2;
                        function2 = function1;
                    }
                }
                if (g(tVar2)) {
                    region2.op(lVarY0.f8734a, lVarY0.b, lVarY0.f8735c, lVarY0.f8736d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final Object e(n nVar, a0 a0Var) {
        Object objG = nVar.f8241a.g(a0Var);
        return objG == null ? SemanticsConfigurationKt$getOrNull$1.b.invoke() : objG;
    }

    public static final boolean f(t tVar) {
        g1 g1VarD = tVar.d();
        p0 p0Var = tVar.f8248d.f8241a;
        return (g1VarD != null ? g1VarD.p1() : false) || p0Var.c(w.q) || p0Var.c(w.p);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[LOOP:0: B:9:0x001b->B:21:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b A[SYNTHETIC] */
    public static final boolean g(t tVar) {
        if (!f(tVar)) {
            n nVar = tVar.f8248d;
            if (nVar.f8242c) {
                return true;
            }
            p0 p0Var = nVar.f8241a;
            Object[] objArr = p0Var.b;
            Object[] objArr2 = p0Var.f2183c;
            long[] jArr = p0Var.f2182a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                int i5 = (i2 << 3) + i4;
                                Object obj = objArr[i5];
                                Object obj2 = objArr2[i5];
                                if (((a0) obj).f8216c) {
                                    return true;
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 == 8) {
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    } else if (i2 != length) {
                        i2++;
                    }
                }
            }
        }
        return false;
    }
}

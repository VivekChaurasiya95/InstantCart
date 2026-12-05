package androidx.constraintlayout.core.widgets.analyzer;

import androidx.appcompat.widget.a1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f9133a;
    public final ArrayList b = new ArrayList();

    public n(s sVar) {
        this.f9133a = null;
        this.f9133a = sVar;
    }

    public static long c(g gVar, long j2) {
        s sVar = gVar.f9120d;
        ArrayList arrayList = gVar.f9127k;
        if (sVar instanceof k) {
            return j2;
        }
        int size = arrayList.size();
        long jMin = j2;
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = (e) arrayList.get(i2);
            if (eVar instanceof g) {
                g gVar2 = (g) eVar;
                if (gVar2.f9120d != sVar) {
                    jMin = Math.min(jMin, c(gVar2, ((long) gVar2.f9122f) + j2));
                }
            }
        }
        g gVar3 = sVar.f9150i;
        g gVar4 = sVar.f9149h;
        if (gVar != gVar3) {
            return jMin;
        }
        long j3 = j2 - sVar.j();
        return Math.min(Math.min(jMin, c(gVar4, j3)), j3 - ((long) gVar4.f9122f));
    }

    public static long d(g gVar, long j2) {
        s sVar = gVar.f9120d;
        ArrayList arrayList = gVar.f9127k;
        if (sVar instanceof k) {
            return j2;
        }
        int size = arrayList.size();
        long jMax = j2;
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = (e) arrayList.get(i2);
            if (eVar instanceof g) {
                g gVar2 = (g) eVar;
                if (gVar2.f9120d != sVar) {
                    jMax = Math.max(jMax, d(gVar2, ((long) gVar2.f9122f) + j2));
                }
            }
        }
        g gVar3 = sVar.f9149h;
        g gVar4 = sVar.f9150i;
        if (gVar != gVar3) {
            return jMax;
        }
        long j3 = sVar.j() + j2;
        return Math.max(Math.max(jMax, d(gVar4, j3)), j3 - ((long) gVar4.f9122f));
    }

    public final void a(s sVar) {
        this.b.add(sVar);
    }

    public final long b(androidx.constraintlayout.core.widgets.f fVar, int i2) {
        float f2;
        long j2;
        s sVar = this.f9133a;
        if (!(sVar instanceof d) ? i2 != 0 ? (sVar instanceof p) : (sVar instanceof m) : ((d) sVar).f9147f == i2) {
            return 0L;
        }
        g gVar = (i2 == 0 ? fVar.f9175d : fVar.f9176e).f9149h;
        g gVar2 = (i2 == 0 ? fVar.f9175d : fVar.f9176e).f9150i;
        g gVar3 = sVar.f9149h;
        g gVar4 = sVar.f9149h;
        g gVar5 = sVar.f9150i;
        boolean zContains = gVar3.f9128l.contains(gVar);
        boolean zContains2 = gVar5.f9128l.contains(gVar2);
        long j3 = sVar.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                return Math.max(d(gVar4, gVar4.f9122f), ((long) gVar4.f9122f) + j3);
            }
            if (zContains2) {
                return Math.max(-c(gVar5, gVar5.f9122f), ((long) (-gVar5.f9122f)) + j3);
            }
            return (sVar.j() + ((long) gVar4.f9122f)) - ((long) gVar5.f9122f);
        }
        long jD = d(gVar4, 0L);
        long jC = c(gVar5, 0L);
        long j4 = jD - j3;
        int i3 = gVar5.f9122f;
        if (j4 >= (-i3)) {
            j4 += (long) i3;
        }
        long j5 = gVar4.f9122f;
        long j6 = ((-jC) - j3) - j5;
        if (j6 >= j5) {
            j6 -= j5;
        }
        androidx.constraintlayout.core.widgets.e eVar = sVar.b;
        if (i2 == 0) {
            f2 = eVar.f0;
        } else if (i2 == 1) {
            f2 = eVar.g0;
        } else {
            eVar.getClass();
            f2 = -1.0f;
        }
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            j2 = (long) ((j4 / (1.0f - f2)) + (j6 / f2));
        } else {
            j2 = 0;
        }
        float f3 = j2;
        return (((long) gVar4.f9122f) + ((((long) ((f3 * f2) + 0.5f)) + j3) + ((long) a1.a(1.0f, f2, f3, 0.5f)))) - ((long) gVar5.f9122f);
    }
}

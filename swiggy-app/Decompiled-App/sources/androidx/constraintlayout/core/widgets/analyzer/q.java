package androidx.constraintlayout.core.widgets.analyzer;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f9137f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f9138a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f9140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9141e;

    public final boolean a(androidx.constraintlayout.core.widgets.e eVar) {
        ArrayList arrayList = this.f9138a;
        if (arrayList.contains(eVar)) {
            return false;
        }
        arrayList.add(eVar);
        return true;
    }

    public final void b(ArrayList arrayList) {
        int size = this.f9138a.size();
        if (this.f9141e != -1 && size > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                q qVar = (q) arrayList.get(i2);
                if (this.f9141e == qVar.b) {
                    d(this.f9139c, qVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int c(androidx.constraintlayout.core.c cVar, int i2) {
        int iN;
        int iN2;
        ArrayList arrayList = this.f9138a;
        if (arrayList.size() == 0) {
            return 0;
        }
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) ((androidx.constraintlayout.core.widgets.e) arrayList.get(0)).V;
        cVar.t();
        fVar.c(cVar, false);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((androidx.constraintlayout.core.widgets.e) arrayList.get(i3)).c(cVar, false);
        }
        if (i2 == 0 && fVar.D0 > 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.m(fVar, cVar, arrayList, 0);
        }
        if (i2 == 1 && fVar.E0 > 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.m(fVar, cVar, arrayList, 1);
        }
        try {
            cVar.p();
        } catch (Exception e2) {
            System.err.println(e2.toString() + "\n" + Arrays.toString(e2.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f9140d = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) arrayList.get(i4);
            in.swiggy.android.discovery.sheets.a aVar = new in.swiggy.android.discovery.sheets.a(7);
            new WeakReference(eVar);
            androidx.constraintlayout.core.c.n(eVar.J);
            androidx.constraintlayout.core.c.n(eVar.K);
            androidx.constraintlayout.core.c.n(eVar.L);
            androidx.constraintlayout.core.c.n(eVar.M);
            androidx.constraintlayout.core.c.n(eVar.N);
            this.f9140d.add(aVar);
        }
        if (i2 == 0) {
            iN = androidx.constraintlayout.core.c.n(fVar.J);
            iN2 = androidx.constraintlayout.core.c.n(fVar.L);
            cVar.t();
        } else {
            iN = androidx.constraintlayout.core.c.n(fVar.K);
            iN2 = androidx.constraintlayout.core.c.n(fVar.M);
            cVar.t();
        }
        return iN2 - iN;
    }

    public final void d(int i2, q qVar) {
        int i3 = qVar.b;
        for (androidx.constraintlayout.core.widgets.e eVar : this.f9138a) {
            qVar.a(eVar);
            if (i2 == 0) {
                eVar.s0 = i3;
            } else {
                eVar.t0 = i3;
            }
        }
        this.f9141e = i3;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i2 = this.f9139c;
        if (i2 == 0) {
            str = "Horizontal";
        } else if (i2 == 1) {
            str = "Vertical";
        } else {
            str = i2 == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String strR = androidx.camera.camera2.internal.l.r(sb, this.b, "] <");
        for (androidx.constraintlayout.core.widgets.e eVar : this.f9138a) {
            StringBuilder sbZ = androidx.camera.camera2.internal.l.z(strR, " ");
            sbZ.append(eVar.k0);
            strR = sbZ.toString();
        }
        return strR.concat(" >");
    }
}

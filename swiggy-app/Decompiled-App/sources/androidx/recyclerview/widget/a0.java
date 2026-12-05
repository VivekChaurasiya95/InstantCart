package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f11375e = new ThreadLocal();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f11376f = new y(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f11377a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f11379d;

    public static w1 c(RecyclerView recyclerView, int i2, long j2) {
        int iC = recyclerView.f11351f.C();
        for (int i3 = 0; i3 < iC; i3++) {
            w1 w1VarS = RecyclerView.S(recyclerView.f11351f.B(i3));
            if (w1VarS.f11578c == i2 && !w1VarS.x()) {
                return null;
            }
        }
        l1 l1Var = recyclerView.f11348c;
        try {
            recyclerView.c0();
            w1 w1VarL = l1Var.l(i2, j2);
            if (w1VarL != null) {
                if (!w1VarL.w() || w1VarL.x()) {
                    l1Var.a(w1VarL, false);
                } else {
                    l1Var.i(w1VarL.f11577a);
                }
            }
            return w1VarL;
        } finally {
            recyclerView.d0(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i2, int i3) {
        if (recyclerView.s && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var = recyclerView.g1;
        m0Var.f6351a = i2;
        m0Var.b = i3;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    public final void b(long j2) {
        z zVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        z zVar2;
        ArrayList arrayList = this.f11379d;
        ArrayList arrayList2 = this.f11377a;
        int size = arrayList2.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i3);
            int windowVisibility = recyclerView3.getWindowVisibility();
            androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var = recyclerView3.g1;
            if (windowVisibility == 0) {
                m0Var.c(recyclerView3, false);
                i2 += m0Var.f6352c;
            }
        }
        arrayList.ensureCapacity(i2);
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i5);
            if (recyclerView4.getWindowVisibility() == 0) {
                androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var2 = recyclerView4.g1;
                int iAbs = Math.abs(m0Var2.b) + Math.abs(m0Var2.f6351a);
                for (int i6 = 0; i6 < m0Var2.f6352c * 2; i6 += 2) {
                    if (i4 >= arrayList.size()) {
                        zVar2 = new z();
                        arrayList.add(zVar2);
                    } else {
                        zVar2 = (z) arrayList.get(i4);
                    }
                    int[] iArr = (int[]) m0Var2.f6353d;
                    int i7 = iArr[i6 + 1];
                    zVar2.f11604a = i7 <= iAbs;
                    zVar2.b = iAbs;
                    zVar2.f11605c = i7;
                    zVar2.f11606d = recyclerView4;
                    zVar2.f11607e = iArr[i6];
                    i4++;
                }
            }
        }
        Collections.sort(arrayList, f11376f);
        for (int i8 = 0; i8 < arrayList.size() && (recyclerView = (zVar = (z) arrayList.get(i8)).f11606d) != null; i8++) {
            w1 w1VarC = c(recyclerView, zVar.f11607e, zVar.f11604a ? Long.MAX_VALUE : j2);
            if (w1VarC != null && w1VarC.b != null && w1VarC.w() && !w1VarC.x() && (recyclerView2 = (RecyclerView) w1VarC.b.get()) != null) {
                if (recyclerView2.D && recyclerView2.f11351f.C() != 0) {
                    l1 l1Var = recyclerView2.f11348c;
                    a1 a1Var = recyclerView2.M;
                    if (a1Var != null) {
                        a1Var.f();
                    }
                    d1 d1Var = recyclerView2.n;
                    if (d1Var != null) {
                        d1Var.x0(l1Var);
                        recyclerView2.n.y0(l1Var);
                    }
                    l1Var.f11505a.clear();
                    l1Var.g();
                }
                androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var3 = recyclerView2.g1;
                m0Var3.c(recyclerView2, true);
                if (m0Var3.f6352c != 0) {
                    try {
                        androidx.core.os.l.a("RV Nested Prefetch");
                        s1 s1Var = recyclerView2.p1;
                        v0 v0Var = recyclerView2.f11358m;
                        s1Var.f11552d = 1;
                        s1Var.f11553e = v0Var.e();
                        s1Var.f11555g = false;
                        s1Var.f11556h = false;
                        s1Var.f11557i = false;
                        for (int i9 = 0; i9 < m0Var3.f6352c * 2; i9 += 2) {
                            c(recyclerView2, ((int[]) m0Var3.f6353d)[i9], j2);
                        }
                        androidx.core.os.l.b();
                    } catch (Throwable th) {
                        androidx.core.os.l.b();
                        throw th;
                    }
                }
            }
            zVar.a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f11377a;
        try {
            androidx.core.os.l.a("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f11378c);
                }
            }
        } finally {
            this.b = 0L;
            androidx.core.os.l.b();
        }
    }
}

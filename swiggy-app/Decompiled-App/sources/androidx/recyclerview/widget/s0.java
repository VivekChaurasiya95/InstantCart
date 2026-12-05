package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f11549a;

    public /* synthetic */ s0(RecyclerView recyclerView) {
        this.f11549a = recyclerView;
    }

    public void a(a aVar) {
        int i2 = aVar.f11372a;
        RecyclerView recyclerView = this.f11549a;
        if (i2 == 1) {
            recyclerView.n.k0(aVar.b, aVar.f11374d);
            return;
        }
        if (i2 == 2) {
            recyclerView.n.n0(aVar.b, aVar.f11374d);
        } else if (i2 == 4) {
            recyclerView.n.p0(recyclerView, aVar.b, aVar.f11374d);
        } else {
            if (i2 != 8) {
                return;
            }
            recyclerView.n.m0(aVar.b, aVar.f11374d);
        }
    }

    public void b(int i2, int i3, Object obj) {
        int i4;
        int i5;
        RecyclerView recyclerView = this.f11549a;
        int iC = recyclerView.f11351f.C();
        int i6 = i3 + i2;
        for (int i7 = 0; i7 < iC; i7++) {
            View viewB = recyclerView.f11351f.B(i7);
            w1 w1VarS = RecyclerView.S(viewB);
            if (w1VarS != null && !w1VarS.N() && (i5 = w1VarS.f11578c) >= i2 && i5 < i6) {
                w1VarS.h(2);
                w1VarS.g(obj);
                ((e1) viewB.getLayoutParams()).f11440c = true;
            }
        }
        l1 l1Var = recyclerView.f11348c;
        ArrayList arrayList = l1Var.f11506c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w1 w1Var = (w1) arrayList.get(size);
            if (w1Var != null && (i4 = w1Var.f11578c) >= i2 && i4 < i6) {
                w1Var.h(2);
                l1Var.h(size);
            }
        }
        recyclerView.C1 = true;
    }

    public void c(int i2, int i3) {
        RecyclerView recyclerView = this.f11549a;
        int iC = recyclerView.f11351f.C();
        for (int i4 = 0; i4 < iC; i4++) {
            w1 w1VarS = RecyclerView.S(recyclerView.f11351f.B(i4));
            if (w1VarS != null && !w1VarS.N() && w1VarS.f11578c >= i2) {
                w1VarS.E(i3, false);
                recyclerView.p1.f11554f = true;
            }
        }
        ArrayList arrayList = recyclerView.f11348c.f11506c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            w1 w1Var = (w1) arrayList.get(i5);
            if (w1Var != null && w1Var.f11578c >= i2) {
                w1Var.E(i3, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.A1 = true;
    }

    public void d(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        RecyclerView recyclerView = this.f11549a;
        int iC = recyclerView.f11351f.C();
        int i11 = -1;
        if (i2 < i3) {
            i5 = i2;
            i4 = i3;
            i6 = -1;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i12 = 0; i12 < iC; i12++) {
            w1 w1VarS = RecyclerView.S(recyclerView.f11351f.B(i12));
            if (w1VarS != null && (i10 = w1VarS.f11578c) >= i5 && i10 <= i4) {
                if (i10 == i2) {
                    w1VarS.E(i3 - i2, false);
                } else {
                    w1VarS.E(i6, false);
                }
                recyclerView.p1.f11554f = true;
            }
        }
        ArrayList arrayList = recyclerView.f11348c.f11506c;
        if (i2 < i3) {
            i8 = i2;
            i7 = i3;
        } else {
            i7 = i2;
            i8 = i3;
            i11 = 1;
        }
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            w1 w1Var = (w1) arrayList.get(i13);
            if (w1Var != null && (i9 = w1Var.f11578c) >= i8 && i9 <= i7) {
                if (i9 == i2) {
                    w1Var.E(i3 - i2, false);
                } else {
                    w1Var.E(i11, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.A1 = true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    public void e(w1 w1Var, androidx.compose.material.f1 f1Var, androidx.compose.material.f1 f1Var2) {
        boolean zK;
        w1Var.K(false);
        RecyclerView recyclerView = this.f11549a;
        z1 z1Var = (z1) recyclerView.M;
        if (f1Var != null) {
            z1Var.getClass();
            int i2 = f1Var.b;
            int i3 = f1Var2.b;
            if (i2 == i3 && f1Var.f5574c == f1Var2.f5574c) {
                z1Var.i(w1Var);
                zK = true;
            } else {
                zK = z1Var.k(w1Var, i2, f1Var.f5574c, i3, f1Var2.f5574c);
            }
        } else {
            z1Var.i(w1Var);
            zK = true;
        }
        if (zK) {
            recyclerView.f0();
        }
    }

    public void f(w1 w1Var, androidx.compose.material.f1 f1Var, androidx.compose.material.f1 f1Var2) {
        boolean zK;
        RecyclerView recyclerView = this.f11549a;
        recyclerView.f11348c.m(w1Var);
        recyclerView.f(w1Var);
        w1Var.K(false);
        z1 z1Var = (z1) recyclerView.M;
        z1Var.getClass();
        int i2 = f1Var.b;
        int i3 = f1Var.f5574c;
        View view = w1Var.f11577a;
        int left = f1Var2 == null ? view.getLeft() : f1Var2.b;
        int top = f1Var2 == null ? view.getTop() : f1Var2.f5574c;
        if (w1Var.z() || (i2 == left && i3 == top)) {
            z1Var.l(w1Var);
            zK = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zK = z1Var.k(w1Var, i2, i3, left, top);
        }
        if (zK) {
            recyclerView.f0();
        }
    }
}

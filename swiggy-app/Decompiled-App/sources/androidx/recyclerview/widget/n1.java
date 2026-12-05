package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f11521a;

    public n1(RecyclerView recyclerView) {
        this.f11521a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.x0
    public final void a() {
        RecyclerView recyclerView = this.f11521a;
        recyclerView.m(null);
        recyclerView.p1.f11554f = true;
        recyclerView.h0(true);
        if (recyclerView.f11350e.t()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.x0
    public final void c(int i2, int i3, Object obj) {
        RecyclerView recyclerView = this.f11521a;
        recyclerView.m(null);
        androidx.compose.ui.node.w1 w1Var = recyclerView.f11350e;
        ArrayList arrayList = (ArrayList) w1Var.f7905d;
        if (i3 < 1) {
            return;
        }
        arrayList.add(w1Var.u(obj, 4, i2, i3));
        w1Var.b |= 4;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // androidx.recyclerview.widget.x0
    public final void d(int i2, int i3) {
        RecyclerView recyclerView = this.f11521a;
        recyclerView.m(null);
        androidx.compose.ui.node.w1 w1Var = recyclerView.f11350e;
        ArrayList arrayList = (ArrayList) w1Var.f7905d;
        if (i3 < 1) {
            return;
        }
        arrayList.add(w1Var.u(null, 1, i2, i3));
        w1Var.b |= 1;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // androidx.recyclerview.widget.x0
    public final void e(int i2, int i3) {
        RecyclerView recyclerView = this.f11521a;
        recyclerView.m(null);
        androidx.compose.ui.node.w1 w1Var = recyclerView.f11350e;
        ArrayList arrayList = (ArrayList) w1Var.f7905d;
        if (i2 == i3) {
            return;
        }
        arrayList.add(w1Var.u(null, 8, i2, i3));
        w1Var.b |= 8;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // androidx.recyclerview.widget.x0
    public final void f(int i2, int i3) {
        RecyclerView recyclerView = this.f11521a;
        recyclerView.m(null);
        androidx.compose.ui.node.w1 w1Var = recyclerView.f11350e;
        ArrayList arrayList = (ArrayList) w1Var.f7905d;
        if (i3 < 1) {
            return;
        }
        arrayList.add(w1Var.u(null, 2, i2, i3));
        w1Var.b |= 2;
        if (arrayList.size() == 1) {
            g();
        }
    }

    public final void g() {
        boolean z = RecyclerView.k2;
        RecyclerView recyclerView = this.f11521a;
        if (!z || !recyclerView.t || !recyclerView.s) {
            recyclerView.A = true;
            recyclerView.requestLayout();
        } else {
            q0 q0Var = recyclerView.f11354i;
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            recyclerView.postOnAnimation(q0Var);
        }
    }
}

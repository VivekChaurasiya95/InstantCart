package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t0 f11380a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11384f;

    public static void a(w1 w1Var) {
        int i2 = w1Var.f11585j;
        if (!w1Var.x() && (i2 & 4) == 0) {
            w1Var.o();
        }
    }

    public boolean b(w1 w1Var, List list) {
        return !((z1) this).f11608g || w1Var.x();
    }

    public final void c(w1 w1Var) {
        t0 t0Var = this.f11380a;
        if (t0Var != null) {
            RecyclerView recyclerView = t0Var.f11563a;
            boolean z = true;
            w1Var.K(true);
            View view = w1Var.f11577a;
            if (w1Var.f11583h != null && w1Var.f11584i == null) {
                w1Var.f11583h = null;
            }
            w1Var.f11584i = null;
            if (w1Var.M()) {
                return;
            }
            l1 l1Var = recyclerView.f11348c;
            recyclerView.z0();
            androidx.work.impl.model.z zVar = recyclerView.f11351f;
            f fVar = (f) zVar.f12685c;
            t0 t0Var2 = (t0) zVar.b;
            int iIndexOfChild = t0Var2.f11563a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                zVar.V(view);
            } else if (fVar.d(iIndexOfChild)) {
                fVar.f(iIndexOfChild);
                zVar.V(view);
                t0Var2.a(iIndexOfChild);
            } else {
                z = false;
            }
            if (z) {
                w1 w1VarS = RecyclerView.S(view);
                l1Var.m(w1VarS);
                l1Var.j(w1VarS);
            }
            recyclerView.A0(!z);
            if (z || !w1Var.B()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    public final void d() {
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            androidx.activity.a.z(arrayList.get(0));
            throw null;
        }
    }

    public abstract void e(w1 w1Var);

    public abstract void f();

    public abstract boolean g();

    public abstract void h();
}

package androidx.recyclerview.widget;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f11568a = new w0();
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView$Adapter$StateRestorationPolicy f11569c = RecyclerView$Adapter$StateRestorationPolicy.ALLOW;

    public final w1 d(int i2, ViewGroup viewGroup) {
        try {
            androidx.core.os.l.a("RV CreateView");
            w1 w1VarP = p(i2, viewGroup);
            if (w1VarP.f11577a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            w1VarP.f11581f = i2;
            androidx.core.os.l.b();
            return w1VarP;
        } catch (Throwable th) {
            androidx.core.os.l.b();
            throw th;
        }
    }

    public abstract int e();

    public long f(int i2) {
        return -1L;
    }

    public int g(int i2) {
        return 0;
    }

    public final void h() {
        this.f11568a.b();
    }

    public final void i(int i2) {
        this.f11568a.d(i2, 1, null);
    }

    public final void j(int i2, int i3) {
        this.f11568a.d(i2, i3, null);
    }

    public final void k(int i2, int i3) {
        this.f11568a.e(i2, i3);
    }

    public final void l(int i2, int i3) {
        this.f11568a.f(i2, i3);
    }

    public void m(RecyclerView recyclerView) {
    }

    public abstract void n(w1 w1Var, int i2);

    public void o(w1 w1Var, int i2, List list) {
        n(w1Var, i2);
    }

    public abstract w1 p(int i2, ViewGroup viewGroup);

    public void q(RecyclerView recyclerView) {
    }

    public boolean r(w1 w1Var) {
        return false;
    }

    public void s(w1 w1Var) {
    }

    public void t(w1 w1Var) {
    }

    public void u(w1 w1Var) {
    }

    public final void v(x0 x0Var) {
        this.f11568a.registerObserver(x0Var);
    }
}

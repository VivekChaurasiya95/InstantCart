package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 extends androidx.core.view.j1 implements Runnable, androidx.core.view.x, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y2 f3563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.core.view.k2 f3566f;

    public f1(y2 y2Var) {
        super(!y2Var.s ? 1 : 0, 0);
        this.f3563c = y2Var;
    }

    @Override // androidx.core.view.j1
    public final void e(androidx.core.view.s1 s1Var) {
        this.f3564d = false;
        this.f3565e = false;
        androidx.core.view.k2 k2Var = this.f3566f;
        if (s1Var.f9993a.b() > 0 && k2Var != null) {
            androidx.core.view.h2 h2Var = k2Var.f9964a;
            y2 y2Var = this.f3563c;
            y2Var.r.f(c.h(h2Var.g(8)));
            y2Var.q.f(c.h(h2Var.g(8)));
            y2.b(y2Var, k2Var);
        }
        this.f3566f = null;
    }

    @Override // androidx.core.view.j1
    public final void f(androidx.core.view.s1 s1Var) {
        this.f3564d = true;
        this.f3565e = true;
    }

    @Override // androidx.core.view.j1
    public final androidx.core.view.k2 g(androidx.core.view.k2 k2Var, List list) {
        y2 y2Var = this.f3563c;
        y2.b(y2Var, k2Var);
        return y2Var.s ? androidx.core.view.k2.b : k2Var;
    }

    @Override // androidx.core.view.x
    public final androidx.core.view.k2 h(View view, androidx.core.view.k2 k2Var) {
        this.f3566f = k2Var;
        y2 y2Var = this.f3563c;
        u2 u2Var = y2Var.q;
        androidx.core.view.h2 h2Var = k2Var.f9964a;
        u2Var.f(c.h(h2Var.g(8)));
        if (this.f3564d) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f3565e) {
            y2Var.r.f(c.h(h2Var.g(8)));
            y2.b(y2Var, k2Var);
        }
        return y2Var.s ? androidx.core.view.k2.b : k2Var;
    }

    @Override // androidx.core.view.j1
    public final androidx.compose.foundation.text.input.internal.n i(androidx.core.view.s1 s1Var, androidx.compose.foundation.text.input.internal.n nVar) {
        this.f3564d = false;
        return nVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3564d) {
            this.f3564d = false;
            this.f3565e = false;
            androidx.core.view.k2 k2Var = this.f3566f;
            if (k2Var != null) {
                y2 y2Var = this.f3563c;
                y2Var.r.f(c.h(k2Var.f9964a.g(8)));
                y2.b(y2Var, k2Var);
                this.f3566f = null;
            }
        }
    }
}

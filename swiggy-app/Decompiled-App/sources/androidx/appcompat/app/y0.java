package androidx.appcompat.app;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.appcompat.view.menu.n f338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.airbnb.lottie.network.f f339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z0 f341g;

    public y0(z0 z0Var, Context context, com.airbnb.lottie.network.f fVar) {
        this.f341g = z0Var;
        this.f337c = context;
        this.f339e = fVar;
        androidx.appcompat.view.menu.n nVar = new androidx.appcompat.view.menu.n(context);
        nVar.f487l = 1;
        this.f338d = nVar;
        nVar.f480e = this;
    }

    @Override // androidx.appcompat.view.b
    public final void a() {
        z0 z0Var = this.f341g;
        if (z0Var.f349i != this) {
            return;
        }
        if (z0Var.p) {
            z0Var.f350j = this;
            z0Var.f351k = this.f339e;
        } else {
            this.f339e.g(this);
        }
        this.f339e = null;
        z0Var.r(false);
        ActionBarContextView actionBarContextView = z0Var.f346f;
        if (actionBarContextView.f538k == null) {
            actionBarContextView.e();
        }
        z0Var.f343c.setHideOnContentScrollEnabled(z0Var.u);
        z0Var.f349i = null;
    }

    @Override // androidx.appcompat.view.b
    public final View b() {
        WeakReference weakReference = this.f340f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public final androidx.appcompat.view.menu.n c() {
        return this.f338d;
    }

    @Override // androidx.appcompat.view.b
    public final MenuInflater d() {
        return new androidx.appcompat.view.j(this.f337c);
    }

    @Override // androidx.appcompat.view.b
    public final CharSequence e() {
        return this.f341g.f346f.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public final CharSequence f() {
        return this.f341g.f346f.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public final void g() {
        if (this.f341g.f349i != this) {
            return;
        }
        androidx.appcompat.view.menu.n nVar = this.f338d;
        nVar.z();
        try {
            this.f339e.o(this, nVar);
        } finally {
            nVar.y();
        }
    }

    @Override // androidx.appcompat.view.b
    public final boolean h() {
        return this.f341g.f346f.s;
    }

    @Override // androidx.appcompat.view.b
    public final void i(View view) {
        this.f341g.f346f.setCustomView(view);
        this.f340f = new WeakReference(view);
    }

    @Override // androidx.appcompat.view.b
    public final void j(int i2) {
        k(this.f341g.f342a.getResources().getString(i2));
    }

    @Override // androidx.appcompat.view.b
    public final void k(CharSequence charSequence) {
        this.f341g.f346f.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.menu.l
    public final boolean l(androidx.appcompat.view.menu.n nVar, MenuItem menuItem) {
        com.airbnb.lottie.network.f fVar = this.f339e;
        if (fVar != null) {
            return ((androidx.appcompat.view.a) fVar.b).k(this, menuItem);
        }
        return false;
    }

    @Override // androidx.appcompat.view.b
    public final void m(int i2) {
        o(this.f341g.f342a.getResources().getString(i2));
    }

    @Override // androidx.appcompat.view.menu.l
    public final void n(androidx.appcompat.view.menu.n nVar) {
        if (this.f339e == null) {
            return;
        }
        g();
        androidx.appcompat.widget.m mVar = this.f341g.f346f.f531d;
        if (mVar != null) {
            mVar.l();
        }
    }

    @Override // androidx.appcompat.view.b
    public final void o(CharSequence charSequence) {
        this.f341g.f346f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public final void p(boolean z) {
        this.b = z;
        this.f341g.f346f.setTitleOptional(z);
    }
}

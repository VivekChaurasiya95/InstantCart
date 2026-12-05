package androidx.appcompat.view;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends b implements androidx.appcompat.view.menu.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ActionBarContextView f362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.network.f f363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.appcompat.view.menu.n f366h;

    public e(Context context, ActionBarContextView actionBarContextView, com.airbnb.lottie.network.f fVar) {
        this.f361c = context;
        this.f362d = actionBarContextView;
        this.f363e = fVar;
        androidx.appcompat.view.menu.n nVar = new androidx.appcompat.view.menu.n(actionBarContextView.getContext());
        nVar.f487l = 1;
        this.f366h = nVar;
        nVar.f480e = this;
    }

    @Override // androidx.appcompat.view.b
    public final void a() {
        if (this.f365g) {
            return;
        }
        this.f365g = true;
        this.f363e.g(this);
    }

    @Override // androidx.appcompat.view.b
    public final View b() {
        WeakReference weakReference = this.f364f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public final androidx.appcompat.view.menu.n c() {
        return this.f366h;
    }

    @Override // androidx.appcompat.view.b
    public final MenuInflater d() {
        return new j(this.f362d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public final CharSequence e() {
        return this.f362d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public final CharSequence f() {
        return this.f362d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public final void g() {
        this.f363e.o(this, this.f366h);
    }

    @Override // androidx.appcompat.view.b
    public final boolean h() {
        return this.f362d.s;
    }

    @Override // androidx.appcompat.view.b
    public final void i(View view) {
        this.f362d.setCustomView(view);
        this.f364f = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public final void j(int i2) {
        k(this.f361c.getString(i2));
    }

    @Override // androidx.appcompat.view.b
    public final void k(CharSequence charSequence) {
        this.f362d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.menu.l
    public final boolean l(androidx.appcompat.view.menu.n nVar, MenuItem menuItem) {
        return ((a) this.f363e.b).k(this, menuItem);
    }

    @Override // androidx.appcompat.view.b
    public final void m(int i2) {
        o(this.f361c.getString(i2));
    }

    @Override // androidx.appcompat.view.menu.l
    public final void n(androidx.appcompat.view.menu.n nVar) {
        g();
        androidx.appcompat.widget.m mVar = this.f362d.f531d;
        if (mVar != null) {
            mVar.l();
        }
    }

    @Override // androidx.appcompat.view.b
    public final void o(CharSequence charSequence) {
        this.f362d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public final void p(boolean z) {
        this.b = z;
        this.f362d.setTitleOptional(z);
    }
}

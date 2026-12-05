package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 extends n implements SubMenu {
    public final p A;
    public final n z;

    public f0(Context context, n nVar, p pVar) {
        super(context);
        this.z = nVar;
        this.A = pVar;
    }

    @Override // androidx.appcompat.view.menu.n
    public final boolean e(p pVar) {
        return this.z.e(pVar);
    }

    @Override // androidx.appcompat.view.menu.n
    public final boolean f(n nVar, MenuItem menuItem) {
        return super.f(nVar, menuItem) || this.z.f(nVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.n
    public final boolean g(p pVar) {
        return this.z.g(pVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // androidx.appcompat.view.menu.n
    public final String k() {
        p pVar = this.A;
        int i2 = pVar != null ? pVar.f491a : 0;
        if (i2 == 0) {
            return null;
        }
        return androidx.camera.camera2.internal.l.i(i2, "android:menu:actionviewstates:");
    }

    @Override // androidx.appcompat.view.menu.n
    public final n l() {
        return this.z.l();
    }

    @Override // androidx.appcompat.view.menu.n
    public final boolean n() {
        return this.z.n();
    }

    @Override // androidx.appcompat.view.menu.n
    public final boolean o() {
        return this.z.o();
    }

    @Override // androidx.appcompat.view.menu.n
    public final boolean p() {
        return this.z.p();
    }

    @Override // androidx.appcompat.view.menu.n, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        w(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        w(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        w(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.n, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // androidx.appcompat.view.menu.n
    public final void v(l lVar) {
        throw null;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i2) {
        this.A.setIcon(i2);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i2) {
        w(0, null, i2, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i2) {
        w(i2, null, 0, null, null);
        return this;
    }
}

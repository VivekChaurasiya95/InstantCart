package androidx.appcompat.view.menu;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements MenuItem.OnActionExpandListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f505a;
    public final /* synthetic */ u b;

    public s(u uVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = uVar;
        this.f505a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f505a.onMenuItemActionCollapse(this.b.e(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f505a.onMenuItemActionExpand(this.b.e(menuItem));
    }
}

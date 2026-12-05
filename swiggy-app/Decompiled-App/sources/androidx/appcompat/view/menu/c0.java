package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.app.j0;
import androidx.collection.z0;

/* JADX INFO: loaded from: classes3.dex */
public class c0 extends j0 implements Menu {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f434c;

    public c0(Context context, n nVar) {
        super(context);
        if (nVar != null) {
            this.f434c = nVar;
        } else {
            com.google.gson.internal.c.t("Wrapped Object can not be null.");
            throw null;
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return e(this.f434c.a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i2, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f434c.addIntentOptions(i2, i3, i4, componentName, intentArr, intent, i5, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i6 = 0; i6 < length; i6++) {
                menuItemArr[i6] = e(menuItemArr2[i6]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f434c.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        z0 z0Var = (z0) this.b;
        if (z0Var != null) {
            z0Var.clear();
        }
        this.f434c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f434c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i2) {
        return e(this.f434c.findItem(i2));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i2) {
        return e(this.f434c.getItem(i2));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f434c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i2, KeyEvent keyEvent) {
        return this.f434c.isShortcutKey(i2, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i2, int i3) {
        return this.f434c.performIdentifierAction(i2, i3);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i2, KeyEvent keyEvent, int i3) {
        return this.f434c.performShortcut(i2, keyEvent, i3);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i2) {
        if (((z0) this.b) != null) {
            int i3 = 0;
            while (true) {
                z0 z0Var = (z0) this.b;
                if (i3 >= z0Var.f2218c) {
                    break;
                }
                if (((androidx.core.internal.view.a) z0Var.f(i3)).getGroupId() == i2) {
                    ((z0) this.b).i(i3);
                    i3--;
                }
                i3++;
            }
        }
        this.f434c.removeGroup(i2);
    }

    @Override // android.view.Menu
    public final void removeItem(int i2) {
        if (((z0) this.b) != null) {
            int i3 = 0;
            while (true) {
                z0 z0Var = (z0) this.b;
                if (i3 >= z0Var.f2218c) {
                    break;
                }
                if (((androidx.core.internal.view.a) z0Var.f(i3)).getItemId() == i2) {
                    ((z0) this.b).i(i3);
                    break;
                }
                i3++;
            }
        }
        this.f434c.removeItem(i2);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i2, boolean z, boolean z2) {
        this.f434c.setGroupCheckable(i2, z, z2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i2, boolean z) {
        this.f434c.setGroupEnabled(i2, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i2, boolean z) {
        this.f434c.setGroupVisible(i2, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f434c.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f434c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2) {
        return this.f434c.addSubMenu(i2);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        return this.f434c.addSubMenu(i2, i3, i4, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2, int i3, int i4, int i5) {
        return this.f434c.addSubMenu(i2, i3, i4, i5);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2) {
        return e(this.f434c.add(i2));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2, int i3, int i4, CharSequence charSequence) {
        return e(this.f434c.a(i2, i3, i4, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2, int i3, int i4, int i5) {
        return e(this.f434c.add(i2, i3, i4, i5));
    }
}

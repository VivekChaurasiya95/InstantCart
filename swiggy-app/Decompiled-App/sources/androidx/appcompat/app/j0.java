package androidx.appcompat.app;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f268a;
    public Object b;

    public j0(Context context) {
        this.f268a = context;
    }

    public void c() {
        i0 i0Var = (i0) this.f268a;
        if (i0Var != null) {
            try {
                ((n0) this.b).f286k.unregisterReceiver(i0Var);
            } catch (IllegalArgumentException unused) {
            }
            this.f268a = null;
        }
    }

    public abstract IntentFilter d();

    public MenuItem e(MenuItem menuItem) {
        if (!(menuItem instanceof androidx.core.internal.view.a)) {
            return menuItem;
        }
        androidx.core.internal.view.a aVar = (androidx.core.internal.view.a) menuItem;
        if (((androidx.collection.z0) this.b) == null) {
            this.b = new androidx.collection.z0(0);
        }
        MenuItem menuItem2 = (MenuItem) ((androidx.collection.z0) this.b).get(aVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        androidx.appcompat.view.menu.u uVar = new androidx.appcompat.view.menu.u((Context) this.f268a, aVar);
        ((androidx.collection.z0) this.b).put(aVar, uVar);
        return uVar;
    }

    public abstract void f();

    public void g() {
        c();
        IntentFilter intentFilterD = d();
        if (intentFilterD.countActions() == 0) {
            return;
        }
        if (((i0) this.f268a) == null) {
            this.f268a = new i0(this, 0);
        }
        ((n0) this.b).f286k.registerReceiver((i0) this.f268a, intentFilterD);
    }

    public j0(n0 n0Var) {
        this.b = n0Var;
    }
}

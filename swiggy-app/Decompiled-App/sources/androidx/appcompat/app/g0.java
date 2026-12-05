package androidx.appcompat.app;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.WindowCallbackWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends WindowCallbackWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.airbnb.lottie.network.d f246a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f249e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(n0 n0Var, Window.Callback callback) {
        super(callback);
        this.f249e = n0Var;
    }

    public final void b(Window.Callback callback) {
        try {
            this.b = true;
            callback.onContentChanged();
        } finally {
            this.b = false;
        }
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.f247c) {
            return a().dispatchKeyEvent(keyEvent);
        }
        return this.f249e.v(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            n0 n0Var = this.f249e;
            n0Var.A();
            a aVar = n0Var.o;
            if (aVar == null || !aVar.i(keyCode, keyEvent)) {
                m0 m0Var = n0Var.M;
                if (m0Var == null || !n0Var.F(m0Var, keyEvent.getKeyCode(), keyEvent)) {
                    if (n0Var.M == null) {
                        m0 m0VarZ = n0Var.z(0);
                        n0Var.G(m0VarZ, keyEvent);
                        boolean zF = n0Var.F(m0VarZ, keyEvent.getKeyCode(), keyEvent);
                        m0VarZ.f281k = false;
                        if (zF) {
                        }
                    }
                    return false;
                }
                m0 m0Var2 = n0Var.M;
                if (m0Var2 != null) {
                    m0Var2.f282l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final void onContentChanged() {
        if (this.b) {
            a().onContentChanged();
        }
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0 || (menu instanceof androidx.appcompat.view.menu.n)) {
            return super.onCreatePanelMenu(i2, menu);
        }
        return false;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final View onCreatePanelView(int i2) {
        View viewU;
        com.airbnb.lottie.network.d dVar = this.f246a;
        return (dVar == null || (viewU = dVar.u(i2)) == null) ? super.onCreatePanelView(i2) : viewU;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean onMenuOpened(int i2, Menu menu) {
        super.onMenuOpened(i2, menu);
        if (i2 == 108) {
            n0 n0Var = this.f249e;
            n0Var.A();
            a aVar = n0Var.o;
            if (aVar != null) {
                aVar.c(true);
            }
        }
        return true;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final void onPanelClosed(int i2, Menu menu) {
        if (this.f248d) {
            a().onPanelClosed(i2, menu);
            return;
        }
        super.onPanelClosed(i2, menu);
        n0 n0Var = this.f249e;
        if (i2 == 108) {
            n0Var.A();
            a aVar = n0Var.o;
            if (aVar != null) {
                aVar.c(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            m0 m0VarZ = n0Var.z(i2);
            if (m0VarZ.f283m) {
                n0Var.t(m0VarZ, false);
            }
        }
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean onPreparePanel(int i2, View view, Menu menu) {
        androidx.appcompat.view.menu.n nVar = menu instanceof androidx.appcompat.view.menu.n ? (androidx.appcompat.view.menu.n) menu : null;
        if (i2 == 0 && nVar == null) {
            return false;
        }
        if (nVar != null) {
            nVar.x(true);
        }
        com.airbnb.lottie.network.d dVar = this.f246a;
        if (dVar != null) {
            dVar.v(i2);
        }
        boolean zOnPreparePanel = super.onPreparePanel(i2, view, menu);
        if (nVar != null) {
            nVar.x(false);
        }
        return zOnPreparePanel;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i2) {
        androidx.appcompat.view.menu.n nVar = this.f249e.z(0).f278h;
        if (nVar != null) {
            super.onProvideKeyboardShortcuts(list, nVar, i2);
        } else {
            super.onProvideKeyboardShortcuts(list, menu, i2);
        }
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i2) {
        if (i2 != 0) {
            return super.onWindowStartingActionMode(callback, i2);
        }
        n0 n0Var = this.f249e;
        androidx.appcompat.view.f fVar = new androidx.appcompat.view.f(n0Var.f286k, callback);
        androidx.appcompat.view.b bVarM = n0Var.m(fVar);
        if (bVarM != null) {
            return fVar.F(bVarM);
        }
        return null;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}

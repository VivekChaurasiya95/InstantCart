package androidx.appcompat.app;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d3;
import androidx.appcompat.widget.y2;
import in.swiggy.android.mvvm.home.e1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d3 f319a;
    public final Window.Callback b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f324g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f325h = new y(this, 1);

    public u0(Toolbar toolbar, CharSequence charSequence, g0 g0Var) {
        i.c cVar = new i.c(this, 1);
        d3 d3Var = new d3(toolbar, false);
        this.f319a = d3Var;
        g0Var.getClass();
        this.b = g0Var;
        d3Var.f668k = g0Var;
        toolbar.setOnMenuItemClickListener(cVar);
        if (!d3Var.f664g) {
            d3Var.f665h = charSequence;
            if ((d3Var.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (d3Var.f664g) {
                    androidx.core.view.x0.p(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.f320c = new com.airbnb.lottie.network.d(this, 2);
    }

    @Override // androidx.appcompat.app.a
    public final boolean a() {
        androidx.appcompat.widget.m mVar;
        ActionMenuView actionMenuView = this.f319a.f659a.f614a;
        return (actionMenuView == null || (mVar = actionMenuView.t) == null || !mVar.j()) ? false : true;
    }

    @Override // androidx.appcompat.app.a
    public final boolean b() {
        androidx.appcompat.view.menu.p pVar;
        y2 y2Var = this.f319a.f659a.M;
        if (y2Var == null || (pVar = y2Var.b) == null) {
            return false;
        }
        if (y2Var == null) {
            pVar = null;
        }
        if (pVar == null) {
            return true;
        }
        pVar.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final void c(boolean z) {
        if (z == this.f323f) {
            return;
        }
        this.f323f = z;
        ArrayList arrayList = this.f324g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        defpackage.e.c();
    }

    @Override // androidx.appcompat.app.a
    public final int d() {
        return this.f319a.b;
    }

    @Override // androidx.appcompat.app.a
    public final Context e() {
        return this.f319a.f659a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public final boolean f() {
        d3 d3Var = this.f319a;
        Toolbar toolbar = d3Var.f659a;
        y yVar = this.f325h;
        toolbar.removeCallbacks(yVar);
        Toolbar toolbar2 = d3Var.f659a;
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        toolbar2.postOnAnimation(yVar);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final void h() {
        this.f319a.f659a.removeCallbacks(this.f325h);
    }

    @Override // androidx.appcompat.app.a
    public final boolean i(int i2, KeyEvent keyEvent) {
        Menu menuR = r();
        if (menuR == null) {
            return false;
        }
        menuR.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuR.performShortcut(i2, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final boolean k() {
        return this.f319a.f659a.v();
    }

    @Override // androidx.appcompat.app.a
    public final void l(boolean z) {
    }

    @Override // androidx.appcompat.app.a
    public final void m() {
        d3 d3Var = this.f319a;
        d3Var.a(d3Var.b & (-9));
    }

    @Override // androidx.appcompat.app.a
    public final void n(boolean z) {
    }

    @Override // androidx.appcompat.app.a
    public final void o(String str) {
        d3 d3Var = this.f319a;
        d3Var.f664g = true;
        Toolbar toolbar = d3Var.f659a;
        d3Var.f665h = str;
        if ((d3Var.b & 8) != 0) {
            toolbar.setTitle(str);
            if (d3Var.f664g) {
                androidx.core.view.x0.p(toolbar.getRootView(), str);
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public final void p(CharSequence charSequence) {
        d3 d3Var = this.f319a;
        if (d3Var.f664g) {
            return;
        }
        Toolbar toolbar = d3Var.f659a;
        d3Var.f665h = charSequence;
        if ((d3Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (d3Var.f664g) {
                androidx.core.view.x0.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final Menu r() {
        boolean z = this.f322e;
        d3 d3Var = this.f319a;
        if (!z) {
            t0 t0Var = new t0(this);
            e1 e1Var = new e1(this);
            Toolbar toolbar = d3Var.f659a;
            toolbar.N = t0Var;
            toolbar.O = e1Var;
            ActionMenuView actionMenuView = toolbar.f614a;
            if (actionMenuView != null) {
                actionMenuView.u = t0Var;
                actionMenuView.v = e1Var;
            }
            this.f322e = true;
        }
        return d3Var.f659a.getMenu();
    }

    @Override // androidx.appcompat.app.a
    public final void g() {
    }
}

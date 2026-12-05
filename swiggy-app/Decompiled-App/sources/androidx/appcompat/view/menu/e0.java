package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.i2;
import androidx.appcompat.widget.r1;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends v implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public static final int u = androidx.appcompat.g.abc_popup_menu_item_layout;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i2 f442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f447m;
    public y n;
    public ViewTreeObserver o;
    public boolean p;
    public boolean q;
    public int r;
    public int s = 0;
    public boolean t;

    public e0(Context context, n nVar, View view, int i2, boolean z) {
        int i3 = 1;
        this.f443i = new d(this, i3);
        this.f444j = new e(this, i3);
        this.b = context;
        this.f437c = nVar;
        this.f439e = z;
        this.f438d = new k(nVar, LayoutInflater.from(context), z, u);
        this.f441g = i2;
        Resources resources = context.getResources();
        this.f440f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(androidx.appcompat.d.abc_config_prefDialogWidth));
        this.f446l = view;
        this.f442h = new i2(context, null, i2, 0);
        nVar.c(this, context);
    }

    @Override // androidx.appcompat.view.menu.d0
    public final boolean a() {
        return !this.p && this.f442h.y.isShowing();
    }

    @Override // androidx.appcompat.view.menu.z
    public final void b(n nVar, boolean z) {
        if (nVar != this.f437c) {
            return;
        }
        dismiss();
        y yVar = this.n;
        if (yVar != null) {
            yVar.b(nVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.z
    public final void c(y yVar) {
        this.n = yVar;
    }

    @Override // androidx.appcompat.view.menu.d0
    public final void dismiss() {
        if (a()) {
            this.f442h.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.z
    public final void e() {
        this.q = false;
        k kVar = this.f438d;
        if (kVar != null) {
            kVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean f(f0 f0Var) {
        boolean z;
        if (f0Var.hasVisibleItems()) {
            x xVar = new x(this.b, f0Var, this.f447m, this.f439e, this.f441g, 0);
            y yVar = this.n;
            xVar.f517h = yVar;
            v vVar = xVar.f518i;
            if (vVar != null) {
                vVar.c(yVar);
            }
            int size = f0Var.f481f.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = f0Var.getItem(i2);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i2++;
            }
            xVar.f516g = z;
            v vVar2 = xVar.f518i;
            if (vVar2 != null) {
                vVar2.n(z);
            }
            xVar.f519j = this.f445k;
            this.f445k = null;
            this.f437c.d(false);
            i2 i2Var = this.f442h;
            int width = i2Var.f651f;
            int iK = i2Var.k();
            if ((Gravity.getAbsoluteGravity(this.s, this.f446l.getLayoutDirection()) & 7) == 5) {
                width += this.f446l.getWidth();
            }
            if (!xVar.b()) {
                if (xVar.f514e != null) {
                    xVar.d(width, iK, true, true);
                }
            }
            y yVar2 = this.n;
            if (yVar2 != null) {
                yVar2.u(f0Var);
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.z
    public final boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void j(n nVar) {
    }

    @Override // androidx.appcompat.view.menu.v
    public final void l(View view) {
        this.f446l = view;
    }

    @Override // androidx.appcompat.view.menu.d0
    public final void m() {
        View view;
        if (a()) {
            return;
        }
        if (this.p || (view = this.f446l) == null) {
            defpackage.e.f("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.f447m = view;
        i2 i2Var = this.f442h;
        androidx.appcompat.widget.b0 b0Var = i2Var.y;
        androidx.appcompat.widget.b0 b0Var2 = i2Var.y;
        b0Var.setOnDismissListener(this);
        i2Var.p = this;
        i2Var.x = true;
        b0Var2.setFocusable(true);
        View view2 = this.f447m;
        boolean z = this.o == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.o = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f443i);
        }
        view2.addOnAttachStateChangeListener(this.f444j);
        i2Var.o = view2;
        i2Var.f657l = this.s;
        boolean z2 = this.q;
        Context context = this.b;
        k kVar = this.f438d;
        if (!z2) {
            this.r = v.k(kVar, context, this.f440f);
            this.q = true;
        }
        i2Var.r(this.r);
        b0Var2.setInputMethodMode(2);
        Rect rect = this.f509a;
        i2Var.w = rect != null ? new Rect(rect) : null;
        i2Var.m();
        r1 r1Var = i2Var.f648c;
        r1Var.setOnKeyListener(this);
        if (this.t) {
            n nVar = this.f437c;
            if (nVar.f488m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(androidx.appcompat.g.abc_popup_menu_header_item_layout, (ViewGroup) r1Var, false);
                TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                if (textView != null) {
                    textView.setText(nVar.f488m);
                }
                frameLayout.setEnabled(false);
                r1Var.addHeaderView(frameLayout, null, false);
            }
        }
        i2Var.l(kVar);
        i2Var.m();
    }

    @Override // androidx.appcompat.view.menu.v
    public final void n(boolean z) {
        this.f438d.f473c = z;
    }

    @Override // androidx.appcompat.view.menu.d0
    public final r1 o() {
        return this.f442h.f648c;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.p = true;
        this.f437c.d(true);
        ViewTreeObserver viewTreeObserver = this.o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.o = this.f447m.getViewTreeObserver();
            }
            this.o.removeGlobalOnLayoutListener(this.f443i);
            this.o = null;
        }
        this.f447m.removeOnAttachStateChangeListener(this.f444j);
        PopupWindow.OnDismissListener onDismissListener = this.f445k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void p(int i2) {
        this.s = i2;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void q(int i2) {
        this.f442h.f651f = i2;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f445k = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void s(boolean z) {
        this.t = z;
    }

    @Override // androidx.appcompat.view.menu.v
    public final void t(int i2) {
        this.f442h.h(i2);
    }
}

package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes3.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f511a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f514e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y f517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v f518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PopupWindow.OnDismissListener f519j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f515f = 8388611;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w f520k = new w(this);

    public x(Context context, n nVar, View view, boolean z, int i2, int i3) {
        this.f511a = context;
        this.b = nVar;
        this.f514e = view;
        this.f512c = z;
        this.f513d = i2;
    }

    public final v a() {
        v e0Var;
        if (this.f518i == null) {
            Context context = this.f511a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(androidx.appcompat.d.abc_cascading_menus_min_smallest_width)) {
                e0Var = new h(context, this.f514e, this.f513d, this.f512c);
            } else {
                e0Var = new e0(this.f511a, this.b, this.f514e, this.f513d, this.f512c);
            }
            e0Var.j(this.b);
            e0Var.r(this.f520k);
            e0Var.l(this.f514e);
            e0Var.c(this.f517h);
            e0Var.n(this.f516g);
            e0Var.p(this.f515f);
            this.f518i = e0Var;
        }
        return this.f518i;
    }

    public final boolean b() {
        v vVar = this.f518i;
        return vVar != null && vVar.a();
    }

    public void c() {
        this.f518i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f519j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i2, int i3, boolean z, boolean z2) {
        v vVarA = a();
        vVarA.s(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f515f, this.f514e.getLayoutDirection()) & 7) == 5) {
                i2 -= this.f514e.getWidth();
            }
            vVarA.q(i2);
            vVarA.t(i3);
            int i4 = (int) ((this.f511a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            vVarA.f509a = new Rect(i2 - i4, i3 - i4, i2 + i4, i3 + i4);
        }
        vVarA.m();
    }
}

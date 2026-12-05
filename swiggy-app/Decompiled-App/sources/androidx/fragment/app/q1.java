package androidx.fragment.app;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class q1 {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10775g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f10777i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10778j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f10779k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10780l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f10781m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10770a = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10776h = true;
    public boolean p = false;

    public final void b(p1 p1Var) {
        this.f10770a.add(p1Var);
        p1Var.f10762d = this.b;
        p1Var.f10763e = this.f10771c;
        p1Var.f10764f = this.f10772d;
        p1Var.f10765g = this.f10773e;
    }

    public final void c(View view, String str) {
        v1 v1Var = r1.f10784a;
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        String strF = androidx.core.view.o0.f(view);
        if (strF == null) {
            com.google.gson.internal.c.t("Unique transitionNames are required for all sharedElements");
            return;
        }
        if (this.n == null) {
            this.n = new ArrayList();
            this.o = new ArrayList();
        } else if (this.o.contains(str)) {
            com.google.gson.internal.c.t(defpackage.w.D("A shared element with the target name '", str, "' has already been added to the transaction."));
            return;
        } else if (this.n.contains(strF)) {
            com.google.gson.internal.c.t(defpackage.w.D("A shared element with the source name '", strF, "' has already been added to the transaction."));
            return;
        }
        this.n.add(strF);
        this.o.add(str);
    }

    public final void d(String str) {
        if (!this.f10776h) {
            defpackage.e.f("This FragmentTransaction is not allowed to be added to the back stack.");
        } else {
            this.f10775g = true;
            this.f10777i = str;
        }
    }

    public abstract void e();

    public abstract void f();

    public abstract void g(int i2, Fragment fragment, String str, int i3);

    public abstract a h(Fragment fragment);

    public abstract a i(Fragment fragment);

    public final void j(int i2, Fragment fragment, String str) {
        if (i2 != 0) {
            g(i2, fragment, str, 2);
        } else {
            com.google.gson.internal.c.t("Must use non-zero containerViewId");
        }
    }

    public final void k(int i2, int i3, int i4, int i5) {
        this.b = i2;
        this.f10771c = i3;
        this.f10772d = i4;
        this.f10773e = i5;
    }

    public abstract a l(Fragment fragment, Lifecycle.State state);

    public abstract a m(Fragment fragment);

    public abstract a n(Fragment fragment);
}

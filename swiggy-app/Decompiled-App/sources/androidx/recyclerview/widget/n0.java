package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11519a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f11520c;

    public n0(d1 d1Var) {
        this.f11519a = Integer.MIN_VALUE;
        this.f11520c = new Rect();
        this.b = d1Var;
    }

    public static n0 b(d1 d1Var, int i2) {
        if (i2 == 0) {
            return new m0(d1Var, 0);
        }
        int i3 = 1;
        if (i2 == 1) {
            return new m0(d1Var, i3);
        }
        com.google.gson.internal.c.t("invalid orientation");
        return null;
    }

    public abstract void a(androidx.sqlite.a aVar);

    public abstract void c(androidx.sqlite.a aVar);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f11519a) {
            return 0;
        }
        return n() - this.f11519a;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i2);

    public abstract void s(androidx.sqlite.a aVar);

    public abstract void t(androidx.sqlite.a aVar);

    public abstract void u(androidx.sqlite.a aVar);

    public abstract void v(androidx.sqlite.a aVar);

    public abstract androidx.room.v w(androidx.sqlite.a aVar);

    public n0(int i2, String str, String str2) {
        this.f11519a = i2;
        this.b = str;
        this.f11520c = str2;
    }
}

package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k2 {
    public static final k2 b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f9964a;

    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            b = g2.s;
        } else if (i2 >= 30) {
            b = e2.r;
        } else {
            b = h2.b;
        }
    }

    public k2(k2 k2Var) {
        if (k2Var == null) {
            this.f9964a = new h2(this);
            return;
        }
        h2 h2Var = k2Var.f9964a;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34 && (h2Var instanceof g2)) {
            this.f9964a = new g2(this, (g2) h2Var);
        } else if (i2 >= 31 && (h2Var instanceof f2)) {
            this.f9964a = new f2(this, (f2) h2Var);
        } else if (i2 >= 30 && (h2Var instanceof e2)) {
            this.f9964a = new e2(this, (e2) h2Var);
        } else if (i2 >= 29 && (h2Var instanceof c2)) {
            this.f9964a = new c2(this, (c2) h2Var);
        } else if (i2 >= 28 && (h2Var instanceof b2)) {
            this.f9964a = new b2(this, (b2) h2Var);
        } else if (h2Var instanceof a2) {
            this.f9964a = new a2(this, (a2) h2Var);
        } else if (h2Var instanceof z1) {
            this.f9964a = new z1(this, (z1) h2Var);
        } else {
            this.f9964a = new h2(this);
        }
        h2Var.e(this);
    }

    public static androidx.core.graphics.c e(androidx.core.graphics.c cVar, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, cVar.f9751a - i2);
        int iMax2 = Math.max(0, cVar.b - i3);
        int iMax3 = Math.max(0, cVar.f9752c - i4);
        int iMax4 = Math.max(0, cVar.f9753d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? cVar : androidx.core.graphics.c.c(iMax, iMax2, iMax3, iMax4);
    }

    public static k2 h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        k2 k2Var = new k2(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = x0.f10008a;
            k2 k2VarA = p0.a(view);
            h2 h2Var = k2Var.f9964a;
            h2Var.t(k2VarA);
            h2Var.d(view.getRootView());
            h2Var.v(view.getWindowSystemUiVisibility());
        }
        return k2Var;
    }

    public final int a() {
        return this.f9964a.l().f9753d;
    }

    public final int b() {
        return this.f9964a.l().f9751a;
    }

    public final int c() {
        return this.f9964a.l().f9752c;
    }

    public final int d() {
        return this.f9964a.l().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k2) {
            return Objects.equals(this.f9964a, ((k2) obj).f9964a);
        }
        return false;
    }

    public final k2 f(int i2, int i3, int i4, int i5) {
        y1 u1Var;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            u1Var = new x1(this);
        } else if (i6 >= 31) {
            u1Var = new w1(this);
        } else if (i6 >= 30) {
            u1Var = new v1(this);
        } else {
            u1Var = i6 >= 29 ? new u1(this) : new t1(this);
        }
        u1Var.g(androidx.core.graphics.c.c(i2, i3, i4, i5));
        return u1Var.b();
    }

    public final WindowInsets g() {
        h2 h2Var = this.f9964a;
        if (h2Var instanceof z1) {
            return ((z1) h2Var).f10023c;
        }
        return null;
    }

    public final int hashCode() {
        h2 h2Var = this.f9964a;
        if (h2Var == null) {
            return 0;
        }
        return h2Var.hashCode();
    }

    public k2(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            this.f9964a = new g2(this, windowInsets);
            return;
        }
        if (i2 >= 31) {
            this.f9964a = new f2(this, windowInsets);
            return;
        }
        if (i2 >= 30) {
            this.f9964a = new e2(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.f9964a = new c2(this, windowInsets);
        } else if (i2 >= 28) {
            this.f9964a = new b2(this, windowInsets);
        } else {
            this.f9964a = new a2(this, windowInsets);
        }
    }
}

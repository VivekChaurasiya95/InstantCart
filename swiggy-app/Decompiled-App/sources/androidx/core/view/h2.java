package androidx.core.view;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class h2 {
    public static final k2 b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k2 f9916a;

    static {
        y1 u1Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            u1Var = new x1();
        } else if (i2 >= 31) {
            u1Var = new w1();
        } else if (i2 >= 30) {
            u1Var = new v1();
        } else {
            u1Var = i2 >= 29 ? new u1() : new t1();
        }
        b = u1Var.b().f9964a.a().f9964a.b().f9964a.c();
    }

    public h2(k2 k2Var) {
        this.f9916a = k2Var;
    }

    public k2 a() {
        return this.f9916a;
    }

    public k2 b() {
        return this.f9916a;
    }

    public k2 c() {
        return this.f9916a;
    }

    public void d(View view) {
    }

    public void e(k2 k2Var) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return p() == h2Var.p() && o() == h2Var.o() && Objects.equals(l(), h2Var.l()) && Objects.equals(j(), h2Var.j()) && Objects.equals(f(), h2Var.f());
    }

    public k f() {
        return null;
    }

    public androidx.core.graphics.c g(int i2) {
        return androidx.core.graphics.c.f9750e;
    }

    public androidx.core.graphics.c h(int i2) {
        if ((i2 & 8) == 0) {
            return androidx.core.graphics.c.f9750e;
        }
        com.google.gson.internal.c.t("Unable to query the maximum insets for IME");
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
    }

    public androidx.core.graphics.c i() {
        return l();
    }

    public androidx.core.graphics.c j() {
        return androidx.core.graphics.c.f9750e;
    }

    public androidx.core.graphics.c k() {
        return l();
    }

    public androidx.core.graphics.c l() {
        return androidx.core.graphics.c.f9750e;
    }

    public androidx.core.graphics.c m() {
        return l();
    }

    public k2 n(int i2, int i3, int i4, int i5) {
        return b;
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        return false;
    }

    public boolean q(int i2) {
        return true;
    }

    public void r(androidx.core.graphics.c[] cVarArr) {
    }

    public void s(androidx.core.graphics.c cVar) {
    }

    public void t(k2 k2Var) {
    }

    public void u(androidx.core.graphics.c cVar) {
    }

    public void v(int i2) {
    }
}

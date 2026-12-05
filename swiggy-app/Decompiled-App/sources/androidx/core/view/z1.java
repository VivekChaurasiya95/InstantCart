package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class z1 extends h2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f10018i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Method f10019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Class f10020k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f10021l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Field f10022m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f10023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.core.graphics.c[] f10024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.core.graphics.c f10025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k2 f10026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.core.graphics.c f10027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10028h;

    public z1(k2 k2Var, z1 z1Var) {
        this(k2Var, new WindowInsets(z1Var.f10023c));
    }

    @SuppressLint({"PrivateApi"})
    private static void B() {
        try {
            f10019j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f10020k = cls;
            f10021l = cls.getDeclaredField("mVisibleInsets");
            f10022m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f10021l.setAccessible(true);
            f10022m.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        f10018i = true;
    }

    public static boolean C(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    @SuppressLint({"WrongConstant"})
    private androidx.core.graphics.c w(int i2, boolean z) {
        androidx.core.graphics.c cVarA = androidx.core.graphics.c.f9750e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                cVarA = androidx.core.graphics.c.a(cVarA, x(i3, z));
            }
        }
        return cVarA;
    }

    private androidx.core.graphics.c y() {
        k2 k2Var = this.f10026f;
        return k2Var != null ? k2Var.f9964a.j() : androidx.core.graphics.c.f9750e;
    }

    private androidx.core.graphics.c z(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            kotlinx.io.a.y("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!f10018i) {
            B();
        }
        Method method = f10019j;
        if (method != null && f10020k != null && f10021l != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f10021l.get(f10022m.get(objInvoke));
                if (rect != null) {
                    return androidx.core.graphics.c.c(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
        }
        return null;
    }

    public boolean A(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !x(i2, false).equals(androidx.core.graphics.c.f9750e);
    }

    @Override // androidx.core.view.h2
    public void d(View view) {
        androidx.core.graphics.c cVarZ = z(view);
        if (cVarZ == null) {
            cVarZ = androidx.core.graphics.c.f9750e;
        }
        s(cVarZ);
    }

    @Override // androidx.core.view.h2
    public void e(k2 k2Var) {
        k2Var.f9964a.t(this.f10026f);
        androidx.core.graphics.c cVar = this.f10027g;
        h2 h2Var = k2Var.f9964a;
        h2Var.s(cVar);
        h2Var.v(this.f10028h);
    }

    @Override // androidx.core.view.h2
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return Objects.equals(this.f10027g, z1Var.f10027g) && C(this.f10028h, z1Var.f10028h);
    }

    @Override // androidx.core.view.h2
    public androidx.core.graphics.c g(int i2) {
        return w(i2, false);
    }

    @Override // androidx.core.view.h2
    public androidx.core.graphics.c h(int i2) {
        return w(i2, true);
    }

    @Override // androidx.core.view.h2
    public final androidx.core.graphics.c l() {
        if (this.f10025e == null) {
            WindowInsets windowInsets = this.f10023c;
            this.f10025e = androidx.core.graphics.c.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f10025e;
    }

    @Override // androidx.core.view.h2
    public k2 n(int i2, int i3, int i4, int i5) {
        y1 u1Var;
        k2 k2VarH = k2.h(null, this.f10023c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            u1Var = new x1(k2VarH);
        } else if (i6 >= 31) {
            u1Var = new w1(k2VarH);
        } else if (i6 >= 30) {
            u1Var = new v1(k2VarH);
        } else {
            u1Var = i6 >= 29 ? new u1(k2VarH) : new t1(k2VarH);
        }
        u1Var.g(k2.e(l(), i2, i3, i4, i5));
        u1Var.e(k2.e(j(), i2, i3, i4, i5));
        return u1Var.b();
    }

    @Override // androidx.core.view.h2
    public boolean p() {
        return this.f10023c.isRound();
    }

    @Override // androidx.core.view.h2
    @SuppressLint({"WrongConstant"})
    public boolean q(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !A(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.view.h2
    public void r(androidx.core.graphics.c[] cVarArr) {
        this.f10024d = cVarArr;
    }

    @Override // androidx.core.view.h2
    public void s(androidx.core.graphics.c cVar) {
        this.f10027g = cVar;
    }

    @Override // androidx.core.view.h2
    public void t(k2 k2Var) {
        this.f10026f = k2Var;
    }

    @Override // androidx.core.view.h2
    public void v(int i2) {
        this.f10028h = i2;
    }

    public androidx.core.graphics.c x(int i2, boolean z) {
        androidx.core.graphics.c cVarJ;
        int i3;
        androidx.core.graphics.c cVar = androidx.core.graphics.c.f9750e;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    androidx.core.graphics.c[] cVarArr = this.f10024d;
                    cVarJ = cVarArr != null ? cVarArr[com.facebook.appevents.j.A(8)] : null;
                    if (cVarJ != null) {
                        return cVarJ;
                    }
                    androidx.core.graphics.c cVarL = l();
                    androidx.core.graphics.c cVarY = y();
                    int i4 = cVarL.f9753d;
                    if (i4 > cVarY.f9753d) {
                        return androidx.core.graphics.c.c(0, 0, 0, i4);
                    }
                    androidx.core.graphics.c cVar2 = this.f10027g;
                    if (cVar2 != null && !cVar2.equals(cVar) && (i3 = this.f10027g.f9753d) > cVarY.f9753d) {
                        return androidx.core.graphics.c.c(0, 0, 0, i3);
                    }
                } else {
                    if (i2 == 16) {
                        return k();
                    }
                    if (i2 == 32) {
                        return i();
                    }
                    if (i2 == 64) {
                        return m();
                    }
                    if (i2 == 128) {
                        k2 k2Var = this.f10026f;
                        k kVarF = k2Var != null ? k2Var.f9964a.f() : f();
                        if (kVarF != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            return androidx.core.graphics.c.c(i5 >= 28 ? in.swiggy.android.utils.c0.h(kVarF.f9955a) : 0, i5 >= 28 ? in.swiggy.android.utils.c0.j(kVarF.f9955a) : 0, i5 >= 28 ? in.swiggy.android.utils.c0.i(kVarF.f9955a) : 0, i5 >= 28 ? in.swiggy.android.utils.c0.g(kVarF.f9955a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    androidx.core.graphics.c cVarY2 = y();
                    androidx.core.graphics.c cVarJ2 = j();
                    return androidx.core.graphics.c.c(Math.max(cVarY2.f9751a, cVarJ2.f9751a), 0, Math.max(cVarY2.f9752c, cVarJ2.f9752c), Math.max(cVarY2.f9753d, cVarJ2.f9753d));
                }
                if ((this.f10028h & 2) == 0) {
                    androidx.core.graphics.c cVarL2 = l();
                    k2 k2Var2 = this.f10026f;
                    cVarJ = k2Var2 != null ? k2Var2.f9964a.j() : null;
                    int iMin = cVarL2.f9753d;
                    if (cVarJ != null) {
                        iMin = Math.min(iMin, cVarJ.f9753d);
                    }
                    return androidx.core.graphics.c.c(cVarL2.f9751a, 0, cVarL2.f9752c, iMin);
                }
            }
        } else {
            if (z) {
                return androidx.core.graphics.c.c(0, Math.max(y().b, l().b), 0, 0);
            }
            if ((this.f10028h & 4) == 0) {
                return androidx.core.graphics.c.c(0, l().b, 0, 0);
            }
        }
        return cVar;
    }

    public z1(k2 k2Var, WindowInsets windowInsets) {
        super(k2Var);
        this.f10025e = null;
        this.f10023c = windowInsets;
    }
}

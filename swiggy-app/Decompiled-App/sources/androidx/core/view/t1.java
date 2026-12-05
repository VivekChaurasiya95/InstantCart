package androidx.core.view;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 extends y1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f9994e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f9995f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f9996g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f9997h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowInsets f9998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.core.graphics.c f9999d;

    public t1() {
        this.f9998c = i();
    }

    private static WindowInsets i() {
        if (!f9995f) {
            try {
                f9994e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
            }
            f9995f = true;
        }
        Field field = f9994e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
            }
        }
        if (!f9997h) {
            try {
                f9996g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
            }
            f9997h = true;
        }
        Constructor constructor = f9996g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
            }
        }
        return null;
    }

    @Override // androidx.core.view.y1
    public k2 b() {
        a();
        k2 k2VarH = k2.h(null, this.f9998c);
        androidx.core.graphics.c[] cVarArr = this.b;
        h2 h2Var = k2VarH.f9964a;
        h2Var.r(cVarArr);
        h2Var.u(this.f9999d);
        return k2VarH;
    }

    @Override // androidx.core.view.y1
    public void e(androidx.core.graphics.c cVar) {
        this.f9999d = cVar;
    }

    @Override // androidx.core.view.y1
    public void g(androidx.core.graphics.c cVar) {
        WindowInsets windowInsets = this.f9998c;
        if (windowInsets != null) {
            this.f9998c = windowInsets.replaceSystemWindowInsets(cVar.f9751a, cVar.b, cVar.f9752c, cVar.f9753d);
        }
    }

    public t1(k2 k2Var) {
        super(k2Var);
        this.f9998c = k2Var.g();
    }
}

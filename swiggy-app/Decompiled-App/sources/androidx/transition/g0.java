package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.u0;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class g0 extends com.google.common.util.concurrent.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f12096h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f12097i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f12098j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f12099k = true;

    public void H(View view, int i2, int i3, int i4, int i5) {
        if (f12098j) {
            try {
                androidx.camera.camera2.internal.compat.a.p(view, i2, i3, i4, i5);
            } catch (NoSuchMethodError unused) {
                f12098j = false;
            }
        }
    }

    public void I(View view, int i2) {
        if (Build.VERSION.SDK_INT != 28) {
            if (f12099k) {
                try {
                    u0.k(view, i2);
                    return;
                } catch (NoSuchMethodError unused) {
                    f12099k = false;
                    return;
                }
            }
            return;
        }
        if (!com.google.common.util.concurrent.c.f23141f) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                com.google.common.util.concurrent.c.f23140e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            com.google.common.util.concurrent.c.f23141f = true;
        }
        Field field = com.google.common.util.concurrent.c.f23140e;
        if (field != null) {
            try {
                com.google.common.util.concurrent.c.f23140e.setInt(view, (field.getInt(view) & (-13)) | i2);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    public void J(View view, Matrix matrix) {
        if (f12096h) {
            try {
                androidx.camera.camera2.internal.compat.a.w(view, matrix);
            } catch (NoSuchMethodError unused) {
                f12096h = false;
            }
        }
    }

    public void K(ViewGroup viewGroup, Matrix matrix) {
        if (f12097i) {
            try {
                androidx.camera.camera2.internal.compat.a.x(viewGroup, matrix);
            } catch (NoSuchMethodError unused) {
                f12097i = false;
            }
        }
    }
}

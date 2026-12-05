package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9215f;

    @Override // androidx.constraintlayout.motion.utils.l
    public final void c(View view, float f2) {
        Method method;
        if (view instanceof MotionLayout) {
            ((MotionLayout) view).setProgress(a(f2));
            return;
        }
        if (this.f9215f) {
            return;
        }
        try {
            method = view.getClass().getMethod("setProgress", Float.TYPE);
        } catch (NoSuchMethodException unused) {
            this.f9215f = true;
            method = null;
        }
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(a(f2)));
            } catch (IllegalAccessException e2) {
                Log.e("ViewSpline", "unable to setProgress", e2);
            } catch (InvocationTargetException e3) {
                Log.e("ViewSpline", "unable to setProgress", e3);
            }
        }
    }
}

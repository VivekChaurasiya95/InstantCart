package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9224k;

    @Override // androidx.constraintlayout.motion.utils.q
    public final boolean d(float f2, long j2, View view, androidx.constraintlayout.core.motion.utils.e eVar) {
        Method method;
        if (view instanceof MotionLayout) {
            ((MotionLayout) view).setProgress(b(f2, j2, view, eVar));
        } else {
            if (this.f9224k) {
                return false;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f9224k = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(b(f2, j2, view, eVar)));
                } catch (IllegalAccessException e2) {
                    Log.e("ViewTimeCycle", "unable to setProgress", e2);
                } catch (InvocationTargetException e3) {
                    Log.e("ViewTimeCycle", "unable to setProgress", e3);
                }
            }
        }
        return this.f9231h;
    }
}

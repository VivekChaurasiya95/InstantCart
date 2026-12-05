package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static w f839c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k2 f840a;

    public static synchronized w a() {
        try {
            if (f839c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f839c;
    }

    public static synchronized PorterDuffColorFilter c(int i2, PorterDuff.Mode mode) {
        return k2.f(i2, mode);
    }

    public static synchronized void d() {
        if (f839c == null) {
            w wVar = new w();
            f839c = wVar;
            wVar.f840a = k2.c();
            k2 k2Var = f839c.f840a;
            v vVar = new v();
            synchronized (k2Var) {
                k2Var.f734e = vVar;
            }
        }
    }

    public static void e(Drawable drawable, u2 u2Var, int[] iArr) {
        PorterDuff.Mode mode = k2.f728f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = u2Var.b;
        if (!z && !u2Var.f831a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterF = null;
        ColorStateList colorStateList = z ? (ColorStateList) u2Var.f832c : null;
        PorterDuff.Mode mode2 = u2Var.f831a ? (PorterDuff.Mode) u2Var.f833d : k2.f728f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterF = k2.f(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterF);
    }

    public final synchronized Drawable b(Context context, int i2) {
        return this.f840a.d(context, i2);
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f799a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u2 f801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u2 f802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u2 f803f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f800c = -1;
    public final w b = w.a();

    public s(View view) {
        this.f799a = view;
    }

    public final void a() {
        View view = this.f799a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f801d != null) {
                if (this.f803f == null) {
                    this.f803f = new u2();
                }
                u2 u2Var = this.f803f;
                u2Var.f832c = null;
                u2Var.b = false;
                u2Var.f833d = null;
                u2Var.f831a = false;
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                ColorStateList colorStateListC = androidx.core.view.o0.c(view);
                if (colorStateListC != null) {
                    u2Var.b = true;
                    u2Var.f832c = colorStateListC;
                }
                PorterDuff.Mode modeD = androidx.core.view.o0.d(view);
                if (modeD != null) {
                    u2Var.f831a = true;
                    u2Var.f833d = modeD;
                }
                if (u2Var.b || u2Var.f831a) {
                    w.e(background, u2Var, view.getDrawableState());
                    return;
                }
            }
            u2 u2Var2 = this.f802e;
            if (u2Var2 != null) {
                w.e(background, u2Var2, view.getDrawableState());
                return;
            }
            u2 u2Var3 = this.f801d;
            if (u2Var3 != null) {
                w.e(background, u2Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        u2 u2Var = this.f802e;
        if (u2Var != null) {
            return (ColorStateList) u2Var.f832c;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        u2 u2Var = this.f802e;
        if (u2Var != null) {
            return (PorterDuff.Mode) u2Var.f833d;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i2) {
        ColorStateList colorStateListG;
        View view = this.f799a;
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(view.getContext(), attributeSet, androidx.appcompat.j.ViewBackgroundHelper, i2);
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        View view2 = this.f799a;
        androidx.core.view.x0.n(view2, view2.getContext(), androidx.appcompat.j.ViewBackgroundHelper, attributeSet, (TypedArray) zVarJ.f12685c, i2);
        try {
            if (typedArray.hasValue(androidx.appcompat.j.ViewBackgroundHelper_android_background)) {
                this.f800c = typedArray.getResourceId(androidx.appcompat.j.ViewBackgroundHelper_android_background, -1);
                w wVar = this.b;
                Context context = view.getContext();
                int i3 = this.f800c;
                synchronized (wVar) {
                    colorStateListG = wVar.f840a.g(context, i3);
                }
                if (colorStateListG != null) {
                    g(colorStateListG);
                }
            }
            if (typedArray.hasValue(androidx.appcompat.j.ViewBackgroundHelper_backgroundTint)) {
                androidx.core.view.o0.i(view, zVarJ.o(androidx.appcompat.j.ViewBackgroundHelper_backgroundTint));
            }
            if (typedArray.hasValue(androidx.appcompat.j.ViewBackgroundHelper_backgroundTintMode)) {
                androidx.core.view.o0.j(view, l1.c(typedArray.getInt(androidx.appcompat.j.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
            zVarJ.K();
        } catch (Throwable th) {
            zVarJ.K();
            throw th;
        }
    }

    public final void e() {
        this.f800c = -1;
        g(null);
        a();
    }

    public final void f(int i2) {
        ColorStateList colorStateListG;
        this.f800c = i2;
        w wVar = this.b;
        if (wVar != null) {
            Context context = this.f799a.getContext();
            synchronized (wVar) {
                colorStateListG = wVar.f840a.g(context, i2);
            }
        } else {
            colorStateListG = null;
        }
        g(colorStateListG);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f801d == null) {
                this.f801d = new u2();
            }
            u2 u2Var = this.f801d;
            u2Var.f832c = colorStateList;
            u2Var.b = true;
        } else {
            this.f801d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f802e == null) {
            this.f802e = new u2();
        }
        u2 u2Var = this.f802e;
        u2Var.f832c = colorStateList;
        u2Var.b = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f802e == null) {
            this.f802e = new u2();
        }
        u2 u2Var = this.f802e;
        u2Var.f833d = mode;
        u2Var.f831a = true;
        a();
    }
}

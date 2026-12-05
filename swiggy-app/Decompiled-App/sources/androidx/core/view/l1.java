package androidx.core.view;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f9966a;
    public k2 b;

    public l1(View view, j1 j1Var) {
        k2 k2VarB;
        this.f9966a = j1Var;
        WeakHashMap weakHashMap = x0.f10008a;
        k2 k2VarA = p0.a(view);
        if (k2VarA != null) {
            int i2 = Build.VERSION.SDK_INT;
            k2VarB = (i2 >= 34 ? new x1(k2VarA) : i2 >= 31 ? new w1(k2VarA) : i2 >= 30 ? new v1(k2VarA) : i2 >= 29 ? new u1(k2VarA) : new t1(k2VarA)).b();
        } else {
            k2VarB = null;
        }
        this.b = k2VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.b = k2.h(view, windowInsets);
            return m1.j(view, windowInsets);
        }
        k2 k2VarH = k2.h(view, windowInsets);
        h2 h2Var = k2VarH.f9964a;
        if (this.b == null) {
            WeakHashMap weakHashMap = x0.f10008a;
            this.b = p0.a(view);
        }
        if (this.b == null) {
            this.b = k2VarH;
            return m1.j(view, windowInsets);
        }
        j1 j1VarK = m1.k(view);
        if (j1VarK != null && Objects.equals((k2) j1VarK.b, k2VarH)) {
            return m1.j(view, windowInsets);
        }
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        k2 k2Var = this.b;
        int i2 = 1;
        while (i2 <= 512) {
            androidx.core.graphics.c cVarG = h2Var.g(i2);
            androidx.core.graphics.c cVarG2 = k2Var.f9964a.g(i2);
            int i3 = cVarG.f9751a;
            int i4 = cVarG.f9753d;
            int i5 = cVarG.f9752c;
            int i6 = cVarG.b;
            int i7 = cVarG2.f9751a;
            int i8 = cVarG2.f9753d;
            int i9 = cVarG2.f9752c;
            int i10 = cVarG2.b;
            boolean z = i3 > i7 || i6 > i10 || i5 > i9 || i4 > i8;
            if (z != (i3 < i7 || i6 < i10 || i5 < i9 || i4 < i8)) {
                if (z) {
                    iArr[0] = iArr[0] | i2;
                } else {
                    iArr2[0] = iArr2[0] | i2;
                }
            }
            i2 <<= 1;
            iArr = iArr;
        }
        int i11 = iArr[0];
        int i12 = iArr2[0];
        int i13 = i11 | i12;
        if (i13 == 0) {
            this.b = k2VarH;
            return m1.j(view, windowInsets);
        }
        k2 k2Var2 = this.b;
        if ((i11 & 8) != 0) {
            interpolator = m1.f9969e;
        } else if ((i12 & 8) != 0) {
            interpolator = m1.f9970f;
        } else if ((i11 & 519) != 0) {
            interpolator = m1.f9971g;
        } else {
            interpolator = (i12 & 519) != 0 ? m1.f9972h : null;
        }
        s1 s1Var = new s1(i13, interpolator, (i13 & 8) != 0 ? 160L : 250L);
        s1Var.f9993a.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ValueAnimator duration = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f).setDuration(s1Var.f9993a.b());
        androidx.core.graphics.c cVarG3 = h2Var.g(i13);
        androidx.core.graphics.c cVarG4 = k2Var2.f9964a.g(i13);
        int iMin = Math.min(cVarG3.f9751a, cVarG4.f9751a);
        int i14 = cVarG3.b;
        int i15 = cVarG4.b;
        int iMin2 = Math.min(i14, i15);
        int i16 = cVarG3.f9752c;
        int i17 = cVarG4.f9752c;
        int iMin3 = Math.min(i16, i17);
        int i18 = cVarG3.f9753d;
        int i19 = cVarG4.f9753d;
        androidx.compose.foundation.text.input.internal.n nVar = new androidx.compose.foundation.text.input.internal.n(androidx.core.graphics.c.c(iMin, iMin2, iMin3, Math.min(i18, i19)), androidx.core.graphics.c.c(Math.max(cVarG3.f9751a, cVarG4.f9751a), Math.max(i14, i15), Math.max(i16, i17), Math.max(i18, i19)));
        m1.g(view, s1Var, k2VarH, false);
        duration.addUpdateListener(new k1(s1Var, k2VarH, k2Var2, i13, view));
        duration.addListener(new e1(1, s1Var, view));
        z.a(view, new androidx.appcompat.view.menu.f(view, s1Var, nVar, duration, false, 1));
        this.b = k2VarH;
        return m1.j(view, windowInsets);
    }
}

package androidx.core.view;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f9960a;
    public final /* synthetic */ k2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k2 f9961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f9963e;

    public k1(s1 s1Var, k2 k2Var, k2 k2Var2, int i2, View view) {
        this.f9960a = s1Var;
        this.b = k2Var;
        this.f9961c = k2Var2;
        this.f9962d = i2;
        this.f9963e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        y1 u1Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        s1 s1Var = this.f9960a;
        r1 r1Var = s1Var.f9993a;
        r1Var.e(animatedFraction);
        float fC = r1Var.c();
        PathInterpolator pathInterpolator = m1.f9969e;
        int i2 = Build.VERSION.SDK_INT;
        k2 k2Var = this.b;
        if (i2 >= 34) {
            u1Var = new x1(k2Var);
        } else if (i2 >= 31) {
            u1Var = new w1(k2Var);
        } else if (i2 >= 30) {
            u1Var = new v1(k2Var);
        } else {
            u1Var = i2 >= 29 ? new u1(k2Var) : new t1(k2Var);
        }
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            int i4 = this.f9962d & i3;
            h2 h2Var = k2Var.f9964a;
            if (i4 == 0) {
                u1Var.c(i3, h2Var.g(i3));
            } else {
                androidx.core.graphics.c cVarG = h2Var.g(i3);
                androidx.core.graphics.c cVarG2 = this.f9961c.f9964a.g(i3);
                float f2 = 1.0f - fC;
                u1Var.c(i3, k2.e(cVarG, (int) (((double) ((cVarG.f9751a - cVarG2.f9751a) * f2)) + 0.5d), (int) (((double) ((cVarG.b - cVarG2.b) * f2)) + 0.5d), (int) (((double) ((cVarG.f9752c - cVarG2.f9752c) * f2)) + 0.5d), (int) (((double) ((cVarG.f9753d - cVarG2.f9753d) * f2)) + 0.5d)));
            }
        }
        m1.h(this.f9963e, u1Var.b(), Collections.singletonList(s1Var));
    }
}

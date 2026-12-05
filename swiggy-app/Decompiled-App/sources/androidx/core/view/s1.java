package androidx.core.view;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r1 f9993a;

    public s1(int i2, Interpolator interpolator, long j2) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f9993a = new q1(n1.a(i2, interpolator, j2));
        } else {
            this.f9993a = new m1(i2, interpolator, j2);
        }
    }
}

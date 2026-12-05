package androidx.core.view;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9990a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Interpolator f9991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9992d;

    public r1(int i2, Interpolator interpolator, long j2) {
        this.f9990a = i2;
        this.f9991c = interpolator;
        this.f9992d = j2;
    }

    public float a() {
        return 1.0f;
    }

    public long b() {
        return this.f9992d;
    }

    public float c() {
        float f2 = this.b;
        Interpolator interpolator = this.f9991c;
        return interpolator != null ? interpolator.getInterpolation(f2) : f2;
    }

    public int d() {
        return this.f9990a;
    }

    public void e(float f2) {
        this.b = f2;
    }
}

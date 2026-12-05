package com.google.android.material.animation;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f21835a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f21836c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21837d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21838e = 1;
    public long b = 150;

    public f(long j2) {
        this.f21835a = j2;
    }

    public final void a(ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay(this.f21835a);
        objectAnimator.setDuration(this.b);
        objectAnimator.setInterpolator(b());
        objectAnimator.setRepeatCount(this.f21837d);
        objectAnimator.setRepeatMode(this.f21838e);
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f21836c;
        return timeInterpolator != null ? timeInterpolator : a.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f21835a == fVar.f21835a && this.b == fVar.b && this.f21837d == fVar.f21837d && this.f21838e == fVar.f21838e) {
            return b().getClass().equals(fVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f21835a;
        long j3 = this.b;
        return ((((b().getClass().hashCode() + (((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31)) * 31) + this.f21837d) * 31) + this.f21838e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n");
        sb.append(f.class.getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" delay: ");
        sb.append(this.f21835a);
        sb.append(" duration: ");
        sb.append(this.b);
        sb.append(" interpolator: ");
        sb.append(b().getClass());
        sb.append(" repeatCount: ");
        sb.append(this.f21837d);
        sb.append(" repeatMode: ");
        return l.r(sb, this.f21838e, "}\n");
    }
}

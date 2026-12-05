package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.apputils.scenes.ScenesState;

/* JADX INFO: loaded from: classes6.dex */
public final class q2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScenesState f57360a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57362d;

    public q2(ScenesState scenesState, boolean z, boolean z2, int i2) {
        scenesState.getClass();
        this.f57360a = scenesState;
        this.b = z;
        this.f57361c = z2;
        this.f57362d = i2;
    }

    public final boolean a() {
        return this.f57361c;
    }

    public final ScenesState b() {
        return this.f57360a;
    }

    public final int c() {
        return this.f57362d;
    }

    public final boolean d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q2)) {
            return false;
        }
        q2 q2Var = (q2) obj;
        return this.f57360a == q2Var.f57360a && this.b == q2Var.b && this.f57361c == q2Var.f57361c && this.f57362d == q2Var.f57362d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57362d) + defpackage.w.c(defpackage.w.c(this.f57360a.hashCode() * 31, 31, this.b), 31, this.f57361c);
    }

    public final String toString() {
        return "SearchHeaderAnimation(progress=" + this.f57360a + ", isAtTop=" + this.b + ", forceRestoreHeader=" + this.f57361c + ", scrollOffset=" + this.f57362d + ")";
    }
}

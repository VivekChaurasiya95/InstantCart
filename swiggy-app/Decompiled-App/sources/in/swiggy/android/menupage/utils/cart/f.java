package in.swiggy.android.menupage.utils.cart;

import defpackage.w;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f56757a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f56758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f56759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f56760e;

    public f(boolean z, long j2, long j3, boolean z2, Set set) {
        set.getClass();
        this.f56757a = z;
        this.b = j2;
        this.f56758c = j3;
        this.f56759d = z2;
        this.f56760e = set;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.f56758c;
    }

    public final boolean c() {
        return this.f56759d;
    }

    public final Set d() {
        return this.f56760e;
    }

    public final boolean e() {
        return this.f56757a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f56757a == fVar.f56757a && this.b == fVar.b && this.f56758c == fVar.f56758c && this.f56759d == fVar.f56759d && Intrinsics.e(this.f56760e, fVar.f56760e);
    }

    public final int hashCode() {
        return this.f56760e.hashCode() + w.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(Boolean.hashCode(this.f56757a) * 31, 31, this.b), 31, this.f56758c), 31, this.f56759d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CartPrefetchWpConfig(wpEnabled=");
        sb.append(this.f56757a);
        sb.append(", cacheTtlMs=");
        sb.append(this.b);
        androidx.camera.camera2.internal.l.C(this.f56758c, ", debounceMs=", ", networkGatingEnabled=", sb);
        sb.append(this.f56759d);
        sb.append(", networkGatingSpeeds=");
        sb.append(this.f56760e);
        sb.append(")");
        return sb.toString();
    }
}

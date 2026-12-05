package in.swiggy.android.compose.search.result.overlays;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37035a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37036c;

    public f0(String str, int i2, boolean z) {
        str.getClass();
        this.f37035a = str;
        this.b = i2;
        this.f37036c = z;
    }

    public static f0 a(f0 f0Var, boolean z) {
        String str = f0Var.f37035a;
        int i2 = f0Var.b;
        f0Var.getClass();
        str.getClass();
        return new f0(str, i2, z);
    }

    public final boolean b() {
        return this.f37036c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.e(this.f37035a, f0Var.f37035a) && this.b == f0Var.b && this.f37036c == f0Var.f37036c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37036c) + androidx.camera.camera2.internal.l.b(this.b, this.f37035a.hashCode() * 31, 31);
    }

    public final String toString() {
        return defpackage.w.q(androidx.activity.a.r(this.b, "SearchFeedbackAcknowledgement(message=", this.f37035a, ", tickIcon=", ", isVisible="), this.f37036c, ")");
    }
}

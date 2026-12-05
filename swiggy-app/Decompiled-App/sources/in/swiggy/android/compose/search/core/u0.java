package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36147a;
    public final String b;

    public u0(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f36147a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.e(this.f36147a, u0Var.f36147a) && Intrinsics.e(this.b, u0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36147a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("OpenFeedbackLink(link=", this.f36147a, ", launchId=", this.b, ")");
    }
}

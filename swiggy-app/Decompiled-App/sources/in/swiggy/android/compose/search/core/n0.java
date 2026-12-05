package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36123a;
    public final String b;

    public n0(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f36123a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.f36123a, n0Var.f36123a) && Intrinsics.e(this.b, n0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36123a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("VoiceRecognized(query=", this.f36123a, ", trackingId=", this.b, ")");
    }
}

package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.b0 f36090a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h0 f36092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f36094f;

    public e0(in.swiggy.android.compose.search.result.b0 b0Var, int i2, int i3, in.swiggy.android.widget.compose.kit.h0 h0Var, int i4, boolean z) {
        b0Var.getClass();
        this.f36090a = b0Var;
        this.b = i2;
        this.f36091c = i3;
        this.f36092d = h0Var;
        this.f36093e = i4;
        this.f36094f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f36090a, e0Var.f36090a) && this.b == e0Var.b && this.f36091c == e0Var.f36091c && Intrinsics.e(this.f36092d, e0Var.f36092d) && this.f36093e == e0Var.f36093e && this.f36094f == e0Var.f36094f;
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f36091c, androidx.camera.camera2.internal.l.b(this.b, this.f36090a.hashCode() * 31, 31), 31);
        in.swiggy.android.widget.compose.kit.h0 h0Var = this.f36092d;
        return Boolean.hashCode(this.f36094f) + androidx.camera.camera2.internal.l.b(this.f36093e, (iB + (h0Var == null ? 0 : h0Var.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "ResultScrolled(request=" + this.f36090a + ", index=" + this.b + ", offset=" + this.f36091c + ", lastVisibleSlot=" + this.f36092d + ", lastCompletelyVisibleIndex=" + this.f36093e + ", facetsVisible=" + this.f36094f + ")";
    }
}

package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35354a;
    public final Integer b;

    public p0(String str, Integer num) {
        str.getClass();
        this.f35354a = str;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Intrinsics.e(this.f35354a, p0Var.f35354a) && this.b.equals(p0Var.b);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + androidx.camera.camera2.internal.l.c(com.swiggy.gandalf.widgets.v2.h.d(this.b, this.f35354a.hashCode() * 31, 31), 31, 3000L);
    }

    public final String toString() {
        return "CollectionSnackbarUiState(title=" + this.f35354a + ", iconResId=" + this.b + ", durationMillis=3000, anchorAbovePartialCart=true)";
    }
}

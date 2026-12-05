package in.swiggy.android.track.v4.navigation;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f66888a;
    public final boolean b;

    public m0(WeakReference weakReference, boolean z) {
        weakReference.getClass();
        this.f66888a = weakReference;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.e(this.f66888a, m0Var.f66888a) && this.b == m0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f66888a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowOrderInfoTooltip(view=" + this.f66888a + ", doesHaveMoreContentAtBottom=" + this.b + ")";
    }
}

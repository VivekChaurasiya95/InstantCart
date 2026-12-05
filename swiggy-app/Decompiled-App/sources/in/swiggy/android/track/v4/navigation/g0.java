package in.swiggy.android.track.v4.navigation;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f66867a;

    public g0(WeakReference weakReference) {
        weakReference.getClass();
        this.f66867a = weakReference;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && Intrinsics.e(this.f66867a, ((g0) obj).f66867a);
    }

    public final int hashCode() {
        return this.f66867a.hashCode();
    }

    public final String toString() {
        return "ShowDeCxFTUETooltip(view=" + this.f66867a + ")";
    }
}

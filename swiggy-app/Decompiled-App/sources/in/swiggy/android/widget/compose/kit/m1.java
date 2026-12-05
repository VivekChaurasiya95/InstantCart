package in.swiggy.android.widget.compose.kit;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f69936a;

    public m1(Set set) {
        set.getClass();
        this.f69936a = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m1) && Intrinsics.e(this.f69936a, ((m1) obj).f69936a);
    }

    public final int hashCode() {
        return this.f69936a.hashCode();
    }

    public final String toString() {
        return "MenuFilterSelectionSync(selectedFilterIds=" + this.f69936a + ")";
    }
}

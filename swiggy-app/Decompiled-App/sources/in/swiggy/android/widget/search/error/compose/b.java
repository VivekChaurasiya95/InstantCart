package in.swiggy.android.widget.search.error.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78120a;
    public final int b;

    public b(String str, int i2) {
        str.getClass();
        this.f78120a = str;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f78120a, bVar.f78120a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f78120a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.b, "SearchErrorPrimaryCta(label=", this.f78120a, ", backgroundColor=", ")");
    }
}

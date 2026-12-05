package in.swiggy.android.widget.rating.item.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76575a;
    public final int b;

    public b(String str, int i2) {
        str.getClass();
        this.f76575a = str;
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
        return Intrinsics.e(this.f76575a, bVar.f76575a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f76575a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.b, "RatingSelected(itemId=", this.f76575a, ", rating=", ")");
    }
}

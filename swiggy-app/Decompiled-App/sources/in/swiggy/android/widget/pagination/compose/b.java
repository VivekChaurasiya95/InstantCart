package in.swiggy.android.widget.pagination.compose;

import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76079d;

    public b(String str, int i2) {
        this.f76078c = str;
        this.f76079d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f76078c, bVar.f76078c) && this.f76079d == bVar.f76079d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f76079d) + (this.f76078c.hashCode() * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76078c;
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.f76079d, "ListingDividerUiItem(id=", this.f76078c, ", heightDp=", ")");
    }
}

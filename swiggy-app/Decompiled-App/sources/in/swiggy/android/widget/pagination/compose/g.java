package in.swiggy.android.widget.pagination.compose;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends c2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76086e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76084c = "paging_terminal_footer";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76087f = "background_secondary";

    public g(int i2, String str) {
        this.f76085d = i2;
        this.f76086e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f76084c, gVar.f76084c) && this.f76085d == gVar.f76085d && Intrinsics.e(this.f76086e, gVar.f76086e) && Intrinsics.e(this.f76087f, gVar.f76087f);
    }

    public final int hashCode() {
        int iB = l.b(this.f76085d, this.f76084c.hashCode() * 31, 31);
        String str = this.f76086e;
        return this.f76087f.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76084c;
    }

    public final String toString() {
        return l.w(androidx.activity.a.r(this.f76085d, "PaginationTerminalFooterUiItem(id=", this.f76084c, ", image=", ", imageUrl="), this.f76086e, ", backgroundColor=", this.f76087f, ")");
    }
}

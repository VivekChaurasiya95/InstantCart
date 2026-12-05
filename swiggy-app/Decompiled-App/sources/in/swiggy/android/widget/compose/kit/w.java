package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.geometry.c f69978a;
    public final androidx.compose.ui.geometry.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.geometry.c f69979c;

    public w(androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2, androidx.compose.ui.geometry.c cVar3) {
        this.f69978a = cVar;
        this.b = cVar2;
        this.f69979c = cVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f69978a.equals(wVar.f69978a) && Intrinsics.e(this.b, wVar.b) && Intrinsics.e(this.f69979c, wVar.f69979c);
    }

    public final int hashCode() {
        int iHashCode = this.f69978a.hashCode() * 31;
        androidx.compose.ui.geometry.c cVar = this.b;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        androidx.compose.ui.geometry.c cVar2 = this.f69979c;
        return iHashCode2 + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ItemAnchorBounds(primary=" + this.f69978a + ", secondary=" + this.b + ", wholeCard=" + this.f69979c + ")";
    }
}

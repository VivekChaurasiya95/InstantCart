package in.swiggy.android.widget.menu.reorder.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75774a;
    public final in.swiggy.android.widget.compose.kit.c b;

    public h(String str, in.swiggy.android.widget.compose.kit.c cVar) {
        str.getClass();
        this.f75774a = str;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f75774a, hVar.f75774a) && Intrinsics.e(this.b, hVar.b);
    }

    @Override // in.swiggy.android.widget.menu.reorder.compose.i
    public final String getItemId() {
        return this.f75774a;
    }

    public final int hashCode() {
        int iHashCode = this.f75774a.hashCode() * 31;
        in.swiggy.android.widget.compose.kit.c cVar = this.b;
        return iHashCode + (cVar == null ? 0 : cVar.hashCode());
    }

    public final String toString() {
        return "ValueSaverTooltipAnchorChanged(itemId=" + this.f75774a + ", bounds=" + this.b + ")";
    }
}

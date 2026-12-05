package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71630a;
    public final float b;

    public j(String str, float f2) {
        this.f71630a = str;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f71630a, jVar.f71630a) && Float.compare(this.b, jVar.b) == 0;
    }

    public final int hashCode() {
        String str = this.f71630a;
        return Float.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "GridBorderUiModel(colorHex=" + this.f71630a + ", widthDp=" + this.b + ")";
    }
}

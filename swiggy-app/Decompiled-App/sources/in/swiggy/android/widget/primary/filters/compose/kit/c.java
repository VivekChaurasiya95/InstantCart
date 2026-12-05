package in.swiggy.android.widget.primary.filters.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76368a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f76369c;

    public c(float f2, String str, k kVar) {
        this.f76368a = f2;
        this.b = str;
        this.f76369c = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f76368a, cVar.f76368a) == 0 && Intrinsics.e(this.b, cVar.b) && this.f76369c.equals(cVar.f76369c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f76368a) * 31;
        String str = this.b;
        return this.f76369c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "PrimaryFilterSeparatorUiModel(heightDp=" + this.f76368a + ", color=" + this.b + ", padding=" + this.f76369c + ")";
    }
}

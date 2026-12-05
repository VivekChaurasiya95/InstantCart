package in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78308a;
    public final boolean b;

    public b(String str, boolean z) {
        str.getClass();
        this.f78308a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f78308a, bVar.f78308a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f78308a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("SuggestionTooltipV2TextSegment(text=", this.f78308a, ", emphasized=", this.b, ")");
    }
}

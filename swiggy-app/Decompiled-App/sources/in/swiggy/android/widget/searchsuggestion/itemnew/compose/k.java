package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78216a;
    public final boolean b;

    public k(String str, boolean z) {
        str.getClass();
        this.f78216a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f78216a, kVar.f78216a) && this.b == kVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f78216a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("SearchSuggestionItemNewTitleSegment(text=", this.f78216a, ", emphasized=", this.b, ")");
    }
}

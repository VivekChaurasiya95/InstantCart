package in.swiggy.android.widget.searchsuggestion.showall.v2.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78291a;
    public final boolean b;

    public b(String str, boolean z) {
        str.getClass();
        this.f78291a = str;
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
        return Intrinsics.e(this.f78291a, bVar.f78291a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f78291a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("ShowAllSuggestionV2TitleSegment(text=", this.f78291a, ", emphasized=", this.b, ")");
    }
}

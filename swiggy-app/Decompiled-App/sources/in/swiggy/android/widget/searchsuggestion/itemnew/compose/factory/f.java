package in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory;

import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextStyleV2 f78204a;
    public final boolean b;

    public f(TextStyleV2 textStyleV2, boolean z) {
        textStyleV2.getClass();
        this.f78204a = textStyleV2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f78204a == fVar.f78204a && this.b == fVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f78204a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchSuggestionItemNewTypography(textStyle=" + this.f78204a + ", allCaps=" + this.b + ")";
    }
}

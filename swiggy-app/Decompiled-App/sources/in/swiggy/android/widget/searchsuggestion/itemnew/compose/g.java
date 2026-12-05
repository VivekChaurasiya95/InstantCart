package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78205a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78207d;

    public g(float f2, float f3, float f4, float f5) {
        this.f78205a = f2;
        this.b = f3;
        this.f78206c = f4;
        this.f78207d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f78205a, gVar.f78205a) == 0 && Float.compare(this.b, gVar.b) == 0 && Float.compare(this.f78206c, gVar.f78206c) == 0 && Float.compare(this.f78207d, gVar.f78207d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f78207d) + a1.c(this.f78206c, a1.c(this.b, Float.hashCode(this.f78205a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("SearchSuggestionItemNewPhysicalPadding(leftDp=", this.f78205a, ", topDp=", this.b, ", rightDp="), this.f78206c, ", bottomDp=", this.f78207d, ")");
    }
}

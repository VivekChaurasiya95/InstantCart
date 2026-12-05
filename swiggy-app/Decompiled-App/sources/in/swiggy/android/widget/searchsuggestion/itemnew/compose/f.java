package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78187a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f78188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f78189d;

    public f(int i2, int i3, String str, String str2) {
        this.f78187a = str;
        this.b = str2;
        this.f78188c = i2;
        this.f78189d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f78187a.equals(fVar.f78187a) && this.b.equals(fVar.b) && this.f78188c == fVar.f78188c && this.f78189d == fVar.f78189d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f78189d) + androidx.camera.camera2.internal.l.b(this.f78188c, w.b(this.f78187a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f78188c, this.f78189d, ", gradientStartColorRes=", ")", w.w("SearchSuggestionItemNewOffer(text=", this.f78187a, ", oneExclusiveText=", this.b, ", iconRes="));
    }
}

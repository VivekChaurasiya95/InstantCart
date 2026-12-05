package in.swiggy.dls.do_component_kit.categoryChipsWidget.model;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82488a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f82489c;

    public a(String str, float f2, float f3) {
        this.f82488a = str;
        this.b = f2;
        this.f82489c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f82488a.equals(aVar.f82488a) && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.f82489c, aVar.f82489c) == 0;
    }

    public final int hashCode() {
        return Integer.hashCode(13) + a1.c(this.f82489c, a1.c(this.b, this.f82488a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f82489c, ", verticalSpacing=13)", com.google.android.gms.internal.ads.a.j("PilCategoryItem(label=", this.f82488a, ", horizontalOffset=", this.b, ", rotation="));
    }
}

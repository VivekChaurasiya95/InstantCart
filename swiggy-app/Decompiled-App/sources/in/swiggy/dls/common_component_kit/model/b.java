package in.swiggy.dls.common_component_kit.model;

import in.swiggy.android.dls.cardcontainer.CardThemeColor;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardThemeColor f79611a;
    public final float b;

    public b(CardThemeColor cardThemeColor, float f2) {
        cardThemeColor.getClass();
        this.f79611a = cardThemeColor;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f79611a == bVar.f79611a && Float.compare(this.b, bVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.f79611a.hashCode() * 31);
    }

    public final String toString() {
        return "BorderStyle(color=" + this.f79611a + ", width=" + this.b + ")";
    }
}

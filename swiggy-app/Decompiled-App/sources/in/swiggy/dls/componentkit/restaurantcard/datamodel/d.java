package in.swiggy.dls.componentkit.restaurantcard.datamodel;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81771a;
    public final TextColor b;

    public d(String str, TextColor textColor) {
        textColor.getClass();
        this.f81771a = str;
        this.b = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f81771a.equals(dVar.f81771a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81771a.hashCode() * 31);
    }

    public final String toString() {
        return "FreeDelInfo(freeDelText=" + this.f81771a + ", freeDelTextColor=" + this.b + ")";
    }
}

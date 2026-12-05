package in.swiggy.android.menupage.bindingadapters;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f56196a;
    public final int b;

    public d(float f2, int i2) {
        this.f56196a = f2;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f56196a, dVar.f56196a) == 0 && this.b == dVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Float.hashCode(this.f56196a) * 31);
    }

    public final String toString() {
        return "MenuFabRevealState(translationY=" + this.f56196a + ", targetWidthDimen=" + this.b + ")";
    }
}

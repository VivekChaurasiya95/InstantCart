package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f73180a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f73181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f73182d;

    public g(h hVar, float f2, float f3, k kVar) {
        this.f73180a = hVar;
        this.b = f2;
        this.f73181c = f3;
        this.f73182d = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f73180a.equals(gVar.f73180a) && Float.compare(this.b, gVar.b) == 0 && Float.compare(this.f73181c, gVar.f73181c) == 0 && this.f73182d.equals(gVar.f73182d);
    }

    public final int hashCode() {
        return this.f73182d.hashCode() + a1.c(this.f73181c, a1.c(this.b, this.f73180a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "HorizontalMenuItemImageBadgeUiModel(image=" + this.f73180a + ", widthDp=" + this.b + ", heightDp=" + this.f73181c + ", padding=" + this.f73182d + ")";
    }
}

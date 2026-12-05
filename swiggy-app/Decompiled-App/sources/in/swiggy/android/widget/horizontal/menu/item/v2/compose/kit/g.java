package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f73312a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f73313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f73314d;

    public g(h hVar, float f2, float f3, k kVar) {
        this.f73312a = hVar;
        this.b = f2;
        this.f73313c = f3;
        this.f73314d = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f73312a.equals(gVar.f73312a) && Float.compare(this.b, gVar.b) == 0 && Float.compare(this.f73313c, gVar.f73313c) == 0 && this.f73314d.equals(gVar.f73314d);
    }

    public final int hashCode() {
        return this.f73314d.hashCode() + a1.c(this.f73313c, a1.c(this.b, this.f73312a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "HorizontalMenuItemV2ImageBadgeUiModel(image=" + this.f73312a + ", widthDp=" + this.b + ", heightDp=" + this.f73313c + ", padding=" + this.f73314d + ")";
    }
}

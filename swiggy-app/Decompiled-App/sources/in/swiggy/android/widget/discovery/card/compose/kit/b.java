package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70411a;
    public final int b;

    public b(int i2, int i3) {
        this.f70411a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f70411a == bVar.f70411a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f70411a) * 31);
    }

    public final String toString() {
        return w.l("CardTap(cardIndex=", ", videoIndex=", this.f70411a, this.b, ")");
    }
}

package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70412a;
    public final int b;

    public c(int i2, int i3) {
        this.f70412a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f70412a == cVar.f70412a && this.b == cVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f70412a) * 31);
    }

    public final String toString() {
        return w.l("FooterTap(cardIndex=", ", videoIndex=", this.f70412a, this.b, ")");
    }
}

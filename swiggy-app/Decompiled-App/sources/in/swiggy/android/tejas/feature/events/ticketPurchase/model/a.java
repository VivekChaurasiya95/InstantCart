package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import defpackage.w;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final int height;
    private final int width;

    public a(int i2, int i3) {
        this.width = i2;
        this.height = i3;
    }

    public final int a() {
        return this.height;
    }

    public final int b() {
        return this.width;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.width == aVar.width && this.height == aVar.height;
    }

    public final int hashCode() {
        return Integer.hashCode(this.height) + (Integer.hashCode(this.width) * 31);
    }

    public final String toString() {
        return w.l("ImageStyle(width=", ", height=", this.width, this.height, ")");
    }
}

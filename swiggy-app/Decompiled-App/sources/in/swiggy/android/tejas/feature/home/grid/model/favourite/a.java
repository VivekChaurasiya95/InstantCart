package in.swiggy.android.tejas.feature.home.grid.model.favourite;

import defpackage.w;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final int position;
    private final int relativePosition;

    public a(int i2, int i3) {
        this.position = i2;
        this.relativePosition = i3;
    }

    public final int a() {
        return this.position;
    }

    public final int b() {
        return this.relativePosition;
    }

    public final a c(int i2) {
        return new a(this.position + i2, this.relativePosition + i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.position == aVar.position && this.relativePosition == aVar.relativePosition;
    }

    public final int hashCode() {
        return Integer.hashCode(this.relativePosition) + (Integer.hashCode(this.position) * 31);
    }

    public final String toString() {
        return w.l("RestaurantPosition(position=", ", relativePosition=", this.position, this.relativePosition, ")");
    }
}

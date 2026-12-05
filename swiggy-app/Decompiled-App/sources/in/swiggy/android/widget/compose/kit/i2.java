package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class i2 extends in.swiggy.android.widget.griddishfirst.view.di.a {
    public final float b;

    public i2(float f2) {
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i2) && Float.compare(this.b, ((i2) obj).b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.j("RelativeToItemWidth(ratio=", this.b, ")");
    }
}

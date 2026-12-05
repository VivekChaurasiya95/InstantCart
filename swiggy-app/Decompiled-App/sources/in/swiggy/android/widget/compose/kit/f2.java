package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class f2 extends in.swiggy.android.widget.griddishfirst.view.di.a {
    public final float b;

    public f2(float f2) {
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f2) && Float.compare(this.b, ((f2) obj).b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.j("RelativeToContainerWidth(ratio=", this.b, ")");
    }
}

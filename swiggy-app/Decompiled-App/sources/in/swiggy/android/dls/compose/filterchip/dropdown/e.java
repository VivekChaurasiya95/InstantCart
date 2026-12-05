package in.swiggy.android.dls.compose.filterchip.dropdown;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.widget.instamart.item.kit.marker.c {
    public final f b;

    public e(f fVar) {
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.b.equals(((e) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "WithoutCta(radioGroup=" + this.b + ")";
    }
}

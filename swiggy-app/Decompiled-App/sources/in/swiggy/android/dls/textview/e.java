package in.swiggy.android.dls.textview;

/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.m {
    public final TextStyleV2 q;

    public e(TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        this.q = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.q == ((e) obj).q;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "V2(style=" + this.q + ")";
    }
}

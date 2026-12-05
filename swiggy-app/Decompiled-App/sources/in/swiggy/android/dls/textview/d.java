package in.swiggy.android.dls.textview;

/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.m {
    public final TextStyle q;

    public d(TextStyle textStyle) {
        textStyle.getClass();
        this.q = textStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.q == ((d) obj).q;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "V1(style=" + this.q + ")";
    }
}

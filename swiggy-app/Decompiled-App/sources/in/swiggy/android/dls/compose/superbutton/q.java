package in.swiggy.android.dls.compose.superbutton;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends in.swiggy.android.instamart_widgets.di.a {
    public final t b;

    public q(t tVar) {
        this.b = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && this.b.equals(((q) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Left(iconType=" + this.b + ")";
    }
}

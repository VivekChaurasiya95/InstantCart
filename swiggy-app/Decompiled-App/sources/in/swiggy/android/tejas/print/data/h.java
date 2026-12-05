package in.swiggy.android.tejas.print.data;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends f {
    private final boolean isEnabled;

    public h(boolean z) {
        super(0);
        this.isEnabled = z;
    }

    public final boolean a() {
        return this.isEnabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.isEnabled == ((h) obj).isEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isEnabled);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ToggleConfig(isEnabled=", ")", this.isEnabled);
    }
}

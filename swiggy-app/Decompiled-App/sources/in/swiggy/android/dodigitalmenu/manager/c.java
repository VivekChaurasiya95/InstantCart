package in.swiggy.android.dodigitalmenu.manager;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d {
    public final boolean b;

    public c(boolean z) {
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.b == ((c) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ToggleMenu(isOpen=", ")", this.b);
    }
}

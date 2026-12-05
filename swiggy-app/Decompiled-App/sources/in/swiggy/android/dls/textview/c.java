package in.swiggy.android.dls.textview;

/* JADX INFO: loaded from: classes.dex */
public final class c extends com.bumptech.glide.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f45208k;

    public c(TextColor textColor) {
        textColor.getClass();
        this.f45208k = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f45208k == ((c) obj).f45208k;
    }

    public final int hashCode() {
        return this.f45208k.hashCode();
    }

    public final String toString() {
        return "Solid(color=" + this.f45208k + ")";
    }
}

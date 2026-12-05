package in.swiggy.android.widget.label.compose;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f74561a;

    public a(TextColor textColor) {
        textColor.getClass();
        this.f74561a = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f74561a == ((a) obj).f74561a;
    }

    public final int hashCode() {
        return this.f74561a.hashCode();
    }

    public final String toString() {
        return "Dls(value=" + this.f74561a + ")";
    }
}

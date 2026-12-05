package in.swiggy.android.dls.titleBar.state;

import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextStyleV2 f45319a;

    public s(TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        this.f45319a = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f45319a == ((s) obj).f45319a;
    }

    public final int hashCode() {
        return this.f45319a.hashCode();
    }

    public final String toString() {
        return "V2(style=" + this.f45319a + ")";
    }
}

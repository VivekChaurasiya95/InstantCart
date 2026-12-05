package in.swiggy.dls.im.componentkit.models;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f84213a;

    public b(TextColor textColor) {
        textColor.getClass();
        this.f84213a = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f84213a == ((b) obj).f84213a;
    }

    public final int hashCode() {
        return this.f84213a.hashCode();
    }

    public final String toString() {
        return "DlsTextColor(color=" + this.f84213a + ")";
    }
}

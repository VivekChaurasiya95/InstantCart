package in.swiggy.android.instamart_widgets_kit.pdp.content;

import in.swiggy.android.dls.span.e;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f55046a;

    public c(e eVar) {
        this.f55046a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f55046a == ((c) obj).f55046a;
    }

    public final int hashCode() {
        return this.f55046a.hashCode();
    }

    public final String toString() {
        return "TextContent(spanBuilder=" + this.f55046a + ")";
    }
}

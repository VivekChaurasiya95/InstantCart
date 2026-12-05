package in.swiggy.android.dls.filterchip.dropdown;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends com.facebook.appevents.codeless.i {
    public final i b;

    public h(i iVar) {
        this.b = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.b.equals(((h) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "WithoutCta(radioGroup=" + this.b + ")";
    }
}

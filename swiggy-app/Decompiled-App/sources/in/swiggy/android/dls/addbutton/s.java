package in.swiggy.android.dls.addbutton;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f43983c;

    public s(w wVar) {
        super(in.swiggy.android.dls.h.add_button_v2_semi_large_width, in.swiggy.android.dls.h.add_button_v2_semi_large_height);
        this.f43983c = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f43983c.equals(((s) obj).f43983c);
    }

    public final int hashCode() {
        return this.f43983c.hashCode();
    }

    public final String toString() {
        return "SemiLarge(animateTo=" + this.f43983c + ")";
    }
}

package in.swiggy.android.dls.addbutton;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f43986c;

    public v(w wVar) {
        super(in.swiggy.android.dls.h.add_button_v2_x_small_width, in.swiggy.android.dls.h.add_button_v2_x_small_height);
        this.f43986c = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && this.f43986c.equals(((v) obj).f43986c);
    }

    public final int hashCode() {
        return this.f43986c.hashCode();
    }

    public final String toString() {
        return "XSmall(animateTo=" + this.f43986c + ")";
    }
}

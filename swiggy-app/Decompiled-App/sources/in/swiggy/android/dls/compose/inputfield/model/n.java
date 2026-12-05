package in.swiggy.android.dls.compose.inputfield.model;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends com.facebook.appevents.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f44414c;

    public n(a aVar) {
        this.f44414c = aVar;
    }

    public final a b0() {
        return this.f44414c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f44414c.equals(((n) obj).f44414c);
    }

    public final int hashCode() {
        return this.f44414c.hashCode();
    }

    public final String toString() {
        return "ContentField(dataModel=" + this.f44414c + ")";
    }
}

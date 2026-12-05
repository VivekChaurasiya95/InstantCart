package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class l0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.v4.data.toolbarwidget.model.b f66885a;

    public l0(in.swiggy.android.track.v4.data.toolbarwidget.model.b bVar) {
        this.f66885a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && this.f66885a.equals(((l0) obj).f66885a);
    }

    public final int hashCode() {
        return this.f66885a.hashCode();
    }

    public final String toString() {
        return "ShowMoreOptions(hamburgerMenu=" + this.f66885a + ")";
    }
}

package in.swiggy.android.clusterwidget.datamodel;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends in.swiggy.android.widget.rxcards.viewmodels.rig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f31143a;

    public a(in.swiggy.android.dls.imageloading.e eVar) {
        this.f31143a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f31143a.equals(((a) obj).f31143a);
    }

    public final int hashCode() {
        return this.f31143a.hashCode();
    }

    public final String toString() {
        return "Image(imageData=" + this.f31143a + ")";
    }
}

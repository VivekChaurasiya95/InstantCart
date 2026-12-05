package in.swiggy.android.dls.textview;

/* JADX INFO: loaded from: classes6.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextGradient f45225a;

    public u(TextGradient textGradient) {
        textGradient.getClass();
        this.f45225a = textGradient;
    }

    public final TextGradient a() {
        return this.f45225a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && this.f45225a == ((u) obj).f45225a && Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + (this.f45225a.hashCode() * 31);
    }

    public final String toString() {
        return "TextGradientDataModel(gradient=" + this.f45225a + ", angle=0.0)";
    }
}

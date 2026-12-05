package in.swiggy.dls.componentkit.basecrouton.models;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 extends n0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m0) && Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final String toString() {
        return "RatingBar(initialRating=0.0)";
    }
}

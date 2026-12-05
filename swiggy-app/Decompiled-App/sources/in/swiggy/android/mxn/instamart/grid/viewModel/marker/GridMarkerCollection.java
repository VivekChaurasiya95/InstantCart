package in.swiggy.android.mxn.instamart.grid.viewModel.marker;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/mxn/instamart/grid/viewModel/marker/GridMarkerCollection;", "Ljava/io/Serializable;", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridMarkerCollection implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f59829a;
    public final AnalyticsData b;

    public GridMarkerCollection(AnalyticsData analyticsData, List list) {
        list.getClass();
        this.f59829a = list;
        this.b = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GridMarkerCollection)) {
            return false;
        }
        GridMarkerCollection gridMarkerCollection = (GridMarkerCollection) obj;
        return Intrinsics.e(this.f59829a, gridMarkerCollection.f59829a) && Intrinsics.e(this.b, gridMarkerCollection.b);
    }

    public final int hashCode() {
        int iHashCode = this.f59829a.hashCode() * 31;
        AnalyticsData analyticsData = this.b;
        return iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final String toString() {
        return "GridMarkerCollection(data=" + this.f59829a + ", analyticsData=" + this.b + ")";
    }
}

package in.swiggy.android.tejas.feature.listing.marker.transformer;

import com.swiggy.im.v1.Marker;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.marker.model.MarkerInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {
    public static MarkerInfo a(Marker marker) {
        marker.getClass();
        if (marker.equals(new Marker(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        return new MarkerInfo(marker.getSelected_icon(), marker.getUnselected_icon(), marker.getText(), marker.getSubtext(), marker.getDescription());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((Marker) obj);
    }
}

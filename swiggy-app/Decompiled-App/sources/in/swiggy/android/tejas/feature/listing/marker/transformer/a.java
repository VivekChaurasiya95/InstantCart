package in.swiggy.android.tejas.feature.listing.marker.transformer;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.im.v1.Marker;
import com.swiggy.im.v1.MarkerCard;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.marker.model.MarkerInfo;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final b markerInfoTransformer;

    public a(b bVar, in.swiggy.android.tejas.feature.home.transformers.multicreative.a aVar) {
        this.markerInfoTransformer = bVar;
        this.itemStyleTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MarkerCard markerCard = (MarkerCard) obj;
        markerCard.getClass();
        ArrayList arrayList = new ArrayList();
        for (Marker marker : markerCard.getMarkers()) {
            this.markerInfoTransformer.getClass();
            MarkerInfo markerInfoA = b.a(marker);
            if (markerInfoA != null) {
                arrayList.add(markerInfoA);
            }
        }
        c cVar = this.itemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle item_style = markerCard.getItem_style();
        if (item_style == null) {
            item_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.feature.listing.marker.model.a(arrayList, (ItemStyle) cVar.transform(item_style));
    }
}

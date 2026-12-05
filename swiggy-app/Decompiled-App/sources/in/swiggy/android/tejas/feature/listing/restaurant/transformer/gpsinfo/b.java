package in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo;

import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DeeplinkData;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Cta cta = (Cta) obj;
        cta.getClass();
        if (cta.equals(new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null))) {
            return null;
        }
        DeeplinkData deeplinkData = new DeeplinkData(cta.getLink());
        deeplinkData.c(cta.getType());
        return deeplinkData;
    }
}

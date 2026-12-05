package in.swiggy.android.tejas.oldapi.network.google;

import android.location.Address;
import android.location.Geocoder;
import androidx.appcompat.widget.a1;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private static final String TAG = "a";

    public static in.swiggy.android.tejas.feature.google.googlereversegeocode.model.a a(Geocoder geocoder, double d2, double d3) throws IOException {
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.a aVar = new in.swiggy.android.tejas.feature.google.googlereversegeocode.model.a();
        List<Address> fromLocation = geocoder.getFromLocation(d2, d3, 4);
        aVar.d(new ArrayList(4));
        if (fromLocation != null && !fromLocation.isEmpty()) {
            Iterator<Address> it = fromLocation.iterator();
            while (it.hasNext()) {
                aVar.getAddressList().add(new GeocodedAddress(it.next()));
            }
        }
        if (!aVar.c()) {
            String str = TAG;
            StringBuilder sbP = a1.p("Geo code address list not existent for lat:", " and long:", d2);
            sbP.append(d3);
            w.e(str, sbP.toString());
        }
        return aVar;
    }
}

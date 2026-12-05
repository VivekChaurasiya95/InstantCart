package in.swiggy.android.tejas.feature.swiggygoogle.googlePlacesSdk;

import android.content.Context;
import android.location.Geocoder;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    private final Context mContext;

    public a(Context context) {
        context.getClass();
        this.mContext = context;
    }

    public final GeocodedAddress a(double d2, double d3) throws IOException {
        List addressLines;
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.a aVarA = in.swiggy.android.tejas.oldapi.network.google.a.a(new Geocoder(this.mContext, Locale.getDefault()), d2, d3);
        if (!aVarA.c() || (addressLines = aVarA.b().getAddressLines()) == null || addressLines.isEmpty()) {
            return null;
        }
        return aVarA.b();
    }
}

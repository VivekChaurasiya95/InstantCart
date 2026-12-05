package in.swiggy.android.tejas.commons.oldapi.utils;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final String EO = "EO";

    @NotNull
    public static final String FREEBIE_TAG = "Freebie";

    @NotNull
    public static final String FREEBIE_TYPE_OPTIN = "optIn";

    @NotNull
    public static final String MAGIC_ITEMS_TAG = "magicItems";

    @NotNull
    public static final String NORMAL_OFFER = "Normal_Offer";

    @NotNull
    public static final String SUPER_TAG = "SUPER";

    @NotNull
    public static final a INSTANCE = new a();

    @NotNull
    public static final LatLng FAILURE_DEFAULT_LOCATION = new LatLng(19.80437d, 71.190817d);

    @NotNull
    public static final LatLngBounds BOUNDS_INDIA = new LatLngBounds(new LatLng(23.63936d, 68.14712d), new LatLng(28.20453d, 97.34466d));

    private a() {
    }
}

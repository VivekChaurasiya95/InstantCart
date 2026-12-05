package in.swiggy.address.searchLocation.ui.utils;

import android.location.Location;
import androidx.camera.camera2.internal.l;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.address.b;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.foodcartcommons.services.c;
import in.swiggy.koordinates.core.e;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f28861a = a0.j("android/static-assets/images/address/circle_empty_search_v2.png", "android/static-assets/images/address/circle_offline_v3.png", "android/static-assets/images/address/circle_add_address_v2.png", "android/static-assets/images/address/circle_logged_out_v2.png");

    public static int a(ThemeType themeType) {
        if (themeType == ThemeType.INSTAMART_LIGHT) {
            return b.add_new_address_icon_im;
        }
        if (themeType == ThemeType.TOING) {
            return b.add_new_address_icon_toing;
        }
        return c.F(themeType) ? b.ic_dineout_add_address : b.add_new_address_icon;
    }

    public static float b(ItemBackground itemBackground) {
        itemBackground.getClass();
        return itemBackground == ItemBackground.BOTTOM_ROUNDED ? 20.0f : 16.0f;
    }

    public static String c(Location location, e eVar) {
        if (location == null || eVar == null) {
            return null;
        }
        Location location2 = new Location("");
        location2.setLatitude(eVar.f85061a);
        location2.setLongitude(eVar.b);
        int iDistanceTo = (int) location.distanceTo(location2);
        if (iDistanceTo <= 0 || iDistanceTo > 999000) {
            return null;
        }
        if (iDistanceTo < 1000) {
            return iDistanceTo + " m";
        }
        BigDecimal scale = new BigDecimal(String.valueOf(((double) iDistanceTo) / 1000.0d)).setScale(2, RoundingMode.DOWN);
        int iIntValue = scale.intValue();
        if (iIntValue < 100 && !Intrinsics.e(scale.remainder(BigDecimal.ONE), BigDecimal.ZERO)) {
            return l.o(new DecimalFormat("0.#").format(scale), " km");
        }
        return iIntValue + " km";
    }

    public static int d(ThemeType themeType) {
        if (themeType == ThemeType.INSTAMART_LIGHT) {
            return b.map_gps_location_icon_variant_im;
        }
        return themeType == ThemeType.TOING ? b.map_gps_location_icon_variant_toing : b.map_gps_location_icon_variant;
    }

    public static int e(ThemeType themeType) {
        return c.F(themeType) ? b.toggle_icon_dineout : b.toggle_icon;
    }

    public static float f(ItemBackground itemBackground) {
        itemBackground.getClass();
        return itemBackground == ItemBackground.TOP_ROUNDED ? 16.0f : 12.0f;
    }
}

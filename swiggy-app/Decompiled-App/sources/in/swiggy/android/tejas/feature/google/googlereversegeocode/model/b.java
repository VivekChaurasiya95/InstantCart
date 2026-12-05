package in.swiggy.android.tejas.feature.google.googlereversegeocode.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 -2\u00020\u0001:\u0001.B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R$\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012R$\u0010 \u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u0018\u0010#\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u000eR\u0018\u0010$\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u000eR\u0018\u0010%\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u000eR\u0018\u0010&\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u000eR\u0018\u0010'\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u000eR\u0018\u0010(\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u000eR\u0018\u0010)\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u000eR\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/b;", "", "<init>", "()V", "", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/c;", "addressComponents", "Ljava/util/List;", "getAddressComponents", "()Ljava/util/List;", "setAddressComponents", "(Ljava/util/List;)V", "", "formattedAddress", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "q", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/e;", "geometry", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/e;", "f", "()Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/e;", "r", "(Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/e;)V", "placeId", "i", "t", EntityTileTextContainer.AREA, "b", "o", "roofTopArea", "j", "setRoofTopArea", b.LOCALITY, b.CITY, "subLocality1", "subLocality2", "premise", "establishment", "route", "", "initialised", "Z", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    @NotNull
    public static final String CITY = "city";

    @NotNull
    public static final String LOCALITY = "locality";

    @NotNull
    public static final String NEIGHBOR = "neighborhood";

    @NotNull
    public static final String SUB_LOC_1 = "sublocality_level_1";

    @NotNull
    public static final String SUB_LOC_2 = "sublocality_level_2";

    @NotNull
    public static final String SUB_LOC_3 = "sublocality_level_3";

    @SerializedName("address_components")
    private List<c> addressComponents;
    private String area;
    private String city;
    private String establishment;

    @SerializedName("formatted_address")
    private String formattedAddress;

    @SerializedName("geometry")
    private e geometry;
    private boolean initialised;
    private String locality;

    @SerializedName("place_id")
    private String placeId;
    private String premise;
    private String roofTopArea;
    private String route;
    private String subLocality1;
    private String subLocality2;

    public b(ArrayList arrayList, String str, e eVar, String str2) {
        new ArrayList();
        this.area = "";
        this.roofTopArea = "";
        this.locality = "";
        this.city = "";
        this.subLocality1 = "";
        this.subLocality2 = "";
        this.premise = "";
        this.establishment = "";
        this.route = "";
        this.addressComponents = arrayList;
        this.formattedAddress = str;
        this.geometry = eVar;
        this.placeId = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    public final String c() {
        n();
        return this.city;
    }

    public final String d() {
        n();
        if (com.bumptech.glide.d.e0(this.establishment)) {
            return this.establishment;
        }
        if (com.bumptech.glide.d.e0(this.premise)) {
            return this.premise;
        }
        if (com.bumptech.glide.d.e0(this.subLocality2)) {
            return this.subLocality2;
        }
        if (com.bumptech.glide.d.e0(this.subLocality1)) {
            return this.subLocality1;
        }
        return com.bumptech.glide.d.e0(this.route) ? this.route : "";
    }

    public final String e() {
        return this.formattedAddress;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final e getGeometry() {
        return this.geometry;
    }

    public final double g() {
        g location;
        e eVar = this.geometry;
        return (eVar == null || (location = eVar.getLocation()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : location.getLatitude();
    }

    public final double h() {
        g location;
        e eVar = this.geometry;
        return (eVar == null || (location = eVar.getLocation()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : location.getLongitude();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getRoofTopArea() {
        return this.roofTopArea;
    }

    public final String k() {
        n();
        String str = this.locality;
        boolean zE0 = com.bumptech.glide.d.e0(this.establishment);
        String str2 = this.premise;
        if (!zE0) {
            boolean zE1 = com.bumptech.glide.d.e0(str2);
            String str3 = this.subLocality2;
            if (!zE1) {
                boolean zE2 = com.bumptech.glide.d.e0(str3);
                String str4 = this.subLocality1;
                if (zE2) {
                    if (com.bumptech.glide.d.e0(str4)) {
                        return this.subLocality1;
                    }
                    if (com.bumptech.glide.d.e0(this.route)) {
                        return this.route;
                    }
                } else if (com.bumptech.glide.d.e0(str4)) {
                    return com.bumptech.glide.d.e0(this.route) ? this.route : this.locality;
                }
            } else {
                if (com.bumptech.glide.d.e0(str3)) {
                    return this.subLocality2;
                }
                if (com.bumptech.glide.d.e0(this.subLocality1)) {
                    return this.subLocality1;
                }
                if (com.bumptech.glide.d.e0(this.route)) {
                    return this.route;
                }
            }
        } else {
            if (com.bumptech.glide.d.e0(str2)) {
                return this.premise;
            }
            if (com.bumptech.glide.d.e0(this.subLocality2)) {
                return this.subLocality2;
            }
            if (com.bumptech.glide.d.e0(this.subLocality1)) {
                return this.subLocality1;
            }
            if (com.bumptech.glide.d.e0(this.route)) {
                return this.route;
            }
        }
        return str;
    }

    public final String l() {
        n();
        String str = this.city;
        boolean zE0 = com.bumptech.glide.d.e0(this.subLocality2);
        String str2 = this.subLocality1;
        if (zE0) {
            if (com.bumptech.glide.d.e0(str2)) {
                return this.subLocality1;
            }
            return com.bumptech.glide.d.e0(this.route) ? this.route : str;
        }
        boolean zE1 = com.bumptech.glide.d.e0(str2);
        String str3 = this.route;
        if (zE1) {
            return com.bumptech.glide.d.e0(str3) ? this.route : this.locality;
        }
        return com.bumptech.glide.d.e0(str3) ? this.locality : this.city;
    }

    public final String m() {
        n();
        if (com.bumptech.glide.d.e0(d())) {
            return d();
        }
        if (com.bumptech.glide.d.e0(k())) {
            return k();
        }
        return com.bumptech.glide.d.e0(l()) ? l() : "";
    }

    public final void n() {
        String str;
        String str2;
        if (this.initialised) {
            return;
        }
        this.initialised = true;
        List<c> list = this.addressComponents;
        if (list != null) {
            for (c cVar : list) {
                List listC = cVar.getTypes();
                if (listC != null) {
                    if (listC.contains(CITY)) {
                        this.city = cVar.getShortName();
                    } else if (listC.contains(LOCALITY) && ((str = this.city) == null || str.length() == 0)) {
                        this.city = cVar.getShortName();
                    }
                    if (listC.contains(SUB_LOC_1)) {
                        this.locality = cVar.getShortName();
                        this.subLocality1 = cVar.getShortName();
                    }
                    if (listC.contains(SUB_LOC_2)) {
                        if (com.bumptech.glide.d.a0(this.locality)) {
                            this.locality = cVar.getShortName();
                        }
                        this.subLocality2 = cVar.getShortName();
                    }
                    if (listC.contains(SUB_LOC_3) && com.bumptech.glide.d.a0(this.subLocality2)) {
                        if (com.bumptech.glide.d.a0(this.locality)) {
                            this.locality = cVar.getShortName();
                        }
                        this.subLocality2 = cVar.getShortName();
                    }
                    if (listC.contains(NEIGHBOR)) {
                        this.locality = cVar.getShortName();
                    } else if (listC.contains("route")) {
                        this.route = cVar.getShortName();
                    }
                    if (listC.contains("establishment")) {
                        this.establishment = cVar.getShortName();
                    }
                    if (listC.contains("premise")) {
                        this.premise = cVar.getLongName();
                    }
                    if (listC.contains("street_number") && cVar.getShortName() != null && (str2 = this.formattedAddress) != null) {
                        this.formattedAddress = x.t(str2, cVar.getShortName() + ", ", "", false);
                    }
                }
            }
        }
    }

    public final void o(String str) {
        this.area = str;
    }

    public final void p(String str) {
        n();
        this.city = str;
    }

    public final void q(String str) {
        this.formattedAddress = str;
    }

    public final void r(e eVar) {
        this.geometry = eVar;
    }

    public final void s(String str) {
        n();
        this.locality = str;
    }

    public final void t(String str) {
        this.placeId = str;
    }

    public final String toString() {
        n();
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    public final void u(String str) {
        n();
        this.subLocality1 = str;
    }

    public b() {
        this.addressComponents = new ArrayList();
        this.area = "";
        this.roofTopArea = "";
        this.locality = "";
        this.city = "";
        this.subLocality1 = "";
        this.subLocality2 = "";
        this.premise = "";
        this.establishment = "";
        this.route = "";
    }
}

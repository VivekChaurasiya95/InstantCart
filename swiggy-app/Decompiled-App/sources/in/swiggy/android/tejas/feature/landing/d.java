package in.swiggy.android.tejas.feature.landing;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.tejas.utils.h;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ILandingResultAPI {

    @Deprecated
    @NotNull
    public static final String COMMON_HEADERS_KEY = "commonHeaders";

    @NotNull
    private static final c Companion = new c(0);

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final ILandingAPI landingAPI;

    public d(ILandingAPI iLandingAPI, in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.landingAPI = iLandingAPI;
        this.appBuildDetails = aVar;
    }

    @Override // in.swiggy.android.tejas.feature.landing.ILandingResultAPI
    public final Object getCollectionV3(String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        ILandingAPI iLandingAPI = this.landingAPI;
        return zG ? iLandingAPI.getCollectionV3(str, str2, str3, str4, obj, dVar) : iLandingAPI.getCollectionV3Json(str, str2, str3, str4, obj, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.landing.ILandingResultAPI
    public final Object getFavorites(String str, String str2, Object obj, kotlin.coroutines.d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        ILandingAPI iLandingAPI = this.landingAPI;
        return zG ? iLandingAPI.getFavorites(str, str2, obj, dVar) : iLandingAPI.getFavoritesJson(str, str2, obj, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.landing.ILandingResultAPI
    public final Object getFeatureCollection(String str, double d2, double d3, Integer num, String str2, Object obj, String str3, String str4, Map map, Boolean bool, in.swiggy.android.tejas.feature.common.a aVar, kotlin.coroutines.d dVar) {
        String name;
        Map mapC;
        String strT;
        List<String> listPathSegments;
        MapBuilder mapBuilder = new MapBuilder();
        try {
            h hVar = h.INSTANCE;
            String str5 = str4 == null ? "" : str4;
            if (x.x(str5, "swiggy://", false)) {
                strT = x.t(str5, "swiggy://", "https://www.swiggy.com/", false);
            } else if (x.x(str5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = x.t(str5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (x.x(str5, "toing://", false)) {
                strT = x.t(str5, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = x.x(str5, "instamart://", false) ? x.t(str5, "instamart://", "https://www.swiggy.com/", false) : str5;
            }
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
            if (x.x(str5, "swiggy://", false) || x.x(str5, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str5, "instamart://", false) || x.x(str5, "swiggydiners://", false) || x.x(str5, "toing://", false)) {
                try {
                    int length = str5.length();
                    int iQ = StringsKt.Q(str5, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && str5.charAt(iQ + 1) == '/' && str5.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = str5.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            }
                            i4++;
                        }
                        str5.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrl != null) {
                httpUrl.getHost();
            }
            if (httpUrl != null) {
                httpUrl.query();
            }
            if (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null) {
                a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrl != null) {
                httpUrl.encodedPath();
            }
            hVar.getClass();
            mapC = h.a(httpUrl);
        } catch (Exception e2) {
            if (d.class.isAnonymousClass()) {
                name = d.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = d.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            mapC = p0.c();
        }
        mapBuilder.putAll(mapC);
        mapBuilder.putAll(map);
        if (aVar != null) {
            mapBuilder.put(COMMON_HEADERS_KEY, aVar.a());
        }
        MapBuilder mapBuilderB = mapBuilder.b();
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        ILandingAPI iLandingAPI = this.landingAPI;
        if (zG) {
            return obj != null ? iLandingAPI.getFeatureCollectionWithRequestBody(str, d2, d3, num, str2, obj, mapBuilderB, bool, dVar) : iLandingAPI.getFeatureCollection(str, d2, d3, num, str2, str3, mapBuilderB, bool, dVar);
        }
        return obj != null ? iLandingAPI.getFeatureCollectionJSONWithRequestBody(str, d2, d3, num, str2, obj, mapBuilderB, bool, dVar) : iLandingAPI.getFeatureCollectionJSON(str, d2, d3, num, str2, str3, mapBuilderB, bool, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.landing.ILandingResultAPI
    public final Object getFoodReelsData(String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        ILandingAPI iLandingAPI = this.landingAPI;
        return zG ? iLandingAPI.getFoodReelsData(str, str2, str3, str4, obj, dVar) : iLandingAPI.getFoodReelsDataJson(str, str2, str3, str4, obj, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.landing.ILandingResultAPI
    public final Object getHiddenRestaurants(String str, String str2, Object obj, kotlin.coroutines.d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        ILandingAPI iLandingAPI = this.landingAPI;
        return zG ? iLandingAPI.getHiddenRestos(str, str2, obj, dVar) : iLandingAPI.getHiddenRestoJson(str, str2, obj, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.landing.ILandingResultAPI
    public final Object getIrctcData(String str, String str2, Object obj, kotlin.coroutines.d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        ILandingAPI iLandingAPI = this.landingAPI;
        return zG ? iLandingAPI.getIrctcData(str, str2, obj, dVar) : iLandingAPI.getIrctcDataJson(str, str2, obj, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.landing.ILandingResultAPI
    public final Object getItemCollectionV1(String str, String str2, String str3, String str4, String str5, String str6, kotlin.coroutines.d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        ILandingAPI iLandingAPI = this.landingAPI;
        return zG ? iLandingAPI.getItemCollectionV1(str, str2, str3, str4, str5, str6, dVar) : iLandingAPI.getItemCollectionV1Json(str, str2, str3, str4, str5, str6, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.landing.ILandingResultAPI
    public final Object getItemCollectionV2(String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        ILandingAPI iLandingAPI = this.landingAPI;
        return zG ? iLandingAPI.getItemCollectionV2(str, str2, str3, str4, obj, dVar) : iLandingAPI.getItemCollectionV2Json(str, str2, str3, str4, obj, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.landing.ILandingResultAPI
    public final Object getMealCollection(String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        ILandingAPI iLandingAPI = this.landingAPI;
        return zG ? iLandingAPI.getMealCollection(str, str2, str3, str4, obj, dVar) : iLandingAPI.getMealCollectionJson(str, str2, str3, str4, obj, dVar);
    }
}

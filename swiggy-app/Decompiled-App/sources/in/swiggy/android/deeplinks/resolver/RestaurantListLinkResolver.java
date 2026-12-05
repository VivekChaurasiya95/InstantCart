package in.swiggy.android.deeplinks.resolver;

import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.deeplinks.resolver.interfaces.IRestaurantListLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0016\u0010\u0014¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/deeplinks/resolver/RestaurantListLinkResolver;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IRestaurantListLinkResolver;", "<init>", "()V", "Lin/swiggy/android/commons/utils/g0;", "uri", "", "isHandledByOtherResolver", "(Lin/swiggy/android/commons/utils/g0;)Z", "isSeoSearchWebUrl", "isSeoDishCuisineWebUrl", "", "", "pathSegments", "isCityPath", "(Ljava/util/List;)Z", "isRestaurantListLink", "isSeoRestaurantBrandWebUrl", "deepLinkString", "resolve", "(Ljava/lang/String;)Z", "input", "endsWithRestAndRestaurantID", "Companion", "in/swiggy/android/deeplinks/resolver/s", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantListLinkResolver implements IRestaurantListLinkResolver {
    public static final int $stable = 0;

    @NotNull
    private static final String CITY_PATH_SEGMENT = "city";

    @NotNull
    private static final String CUISINE_RESTAURANTS_SUFFIX = "-cuisine-restaurants";

    @NotNull
    public static final s Companion = new s();

    @NotNull
    private static final String DISH_RESTAURANTS_SUFFIX = "-dish-restaurants";

    @NotNull
    public static final String ENDS_WITH_HYPEN_REST_NUMBER_REGEX = "-rest\\d+$";

    @NotNull
    private static final String ORDER_ONLINE_PATH_SEGMENT = "order-online";

    @NotNull
    private static final String ORDER_ONLINE_SUFFIX = "-order-online";

    private final boolean isCityPath(List<String> pathSegments) {
        String str = (String) CollectionsKt.firstOrNull(pathSegments);
        return str != null && str.equalsIgnoreCase("city");
    }

    private final boolean isHandledByOtherResolver(g0 uri) {
        return isSeoSearchWebUrl(uri) || isSeoDishCuisineWebUrl(uri) || isSeoRestaurantBrandWebUrl(uri);
    }

    private final boolean isRestaurantListLink(g0 uri) {
        ArrayList arrayList = uri.f31973d;
        String str = uri.f31972c;
        return Intrinsics.e(str, "restaurantList") || Intrinsics.e(uri.f31974e, "/restaurants") || (Intrinsics.e(str, "www.swiggy.com") && arrayList.contains("city") && !arrayList.contains("instamart"));
    }

    private final boolean isSeoDishCuisineWebUrl(g0 uri) {
        ArrayList arrayList = uri.f31973d;
        if (!isCityPath(arrayList) || arrayList.size() != 3) {
            return false;
        }
        String str = (String) CollectionsKt.c0(arrayList);
        return kotlin.text.x.p(str, DISH_RESTAURANTS_SUFFIX, true) || kotlin.text.x.p(str, CUISINE_RESTAURANTS_SUFFIX, true);
    }

    private final boolean isSeoRestaurantBrandWebUrl(g0 uri) {
        if (!Intrinsics.e(uri.f31972c, "www.swiggy.com")) {
            return false;
        }
        ArrayList arrayList = uri.f31973d;
        if (arrayList.size() < 3 || !isCityPath(arrayList) || arrayList.get(1).length() == 0) {
            return false;
        }
        String str = (String) CollectionsKt.c0(arrayList);
        return (!com.google.android.gms.ads.y.M(str) || str.equalsIgnoreCase(ORDER_ONLINE_PATH_SEGMENT) || kotlin.text.x.p(str, ORDER_ONLINE_SUFFIX, true)) ? false : true;
    }

    private final boolean isSeoSearchWebUrl(g0 uri) {
        ArrayList arrayList = uri.f31973d;
        if (!isCityPath(arrayList) || arrayList.size() < 3) {
            return false;
        }
        String str = (String) CollectionsKt.c0(arrayList);
        return kotlin.text.x.q(str, ORDER_ONLINE_PATH_SEGMENT, true) || kotlin.text.x.p(str, ORDER_ONLINE_SUFFIX, true);
    }

    public final boolean endsWithRestAndRestaurantID(String input) {
        if (input == null || input.length() == 0) {
            return false;
        }
        return new Regex(ENDS_WITH_HYPEN_REST_NUMBER_REGEX).a(input);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkResolver
    public boolean resolve(String deepLinkString) {
        if (deepLinkString == null) {
            return false;
        }
        g0 g0Var = new g0(deepLinkString);
        if (endsWithRestAndRestaurantID(g0Var.f31974e) || isHandledByOtherResolver(g0Var)) {
            return false;
        }
        return isRestaurantListLink(g0Var);
    }
}

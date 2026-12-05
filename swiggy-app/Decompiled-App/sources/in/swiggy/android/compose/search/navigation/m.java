package in.swiggy.android.compose.search.navigation;

import android.net.Uri;
import in.swiggy.android.compose.screen.host.SearchRoute;
import java.util.Locale;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f36400a = kotlin.collections.x.U(new String[]{"search", "explore"});

    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    public static String a(String str, SearchRoute searchRoute) {
        Object failure;
        String scheme;
        String lowerCase;
        String str2;
        String queryParameter;
        searchRoute.getClass();
        String str3 = searchRoute.b;
        if (str == null || StringsKt.T(str)) {
            return str;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Uri.parse(str);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        if (uri == null || (scheme = uri.getScheme()) == null || !scheme.equalsIgnoreCase("swiggy")) {
            return str;
        }
        Set set = f36400a;
        String host = uri.getHost();
        if (host != null) {
            lowerCase = host.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (!CollectionsKt.N(set, lowerCase)) {
            return str;
        }
        String queryParameter2 = uri.getQueryParameter("screenSource");
        if (queryParameter2 != null) {
            str2 = StringsKt.T(queryParameter2) ? null : queryParameter2;
            if (str2 == null) {
                if (StringsKt.T(str3)) {
                    str2 = "food";
                } else {
                    str2 = str3;
                }
            }
        } else if (StringsKt.T(str3)) {
            str2 = "food";
        } else {
            str2 = str3;
        }
        boolean z = str2.equalsIgnoreCase("food") && ((queryParameter = uri.getQueryParameter("marketplace")) == null || StringsKt.T(queryParameter));
        String queryParameter3 = uri.getQueryParameter("screenSource");
        if (queryParameter3 != null && (!StringsKt.T(queryParameter3)) && uri.getQueryParameter("is_pre_search_xp_enabled") != null && !z) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String queryParameter4 = uri.getQueryParameter("screenSource");
        if (queryParameter4 == null || StringsKt.T(queryParameter4)) {
            if (StringsKt.T(str3)) {
                str3 = "food";
            }
            builderBuildUpon.appendQueryParameter("screenSource", str3);
        }
        if (uri.getQueryParameter("is_pre_search_xp_enabled") == null) {
            builderBuildUpon.appendQueryParameter("is_pre_search_xp_enabled", String.valueOf(searchRoute.f34588e));
        }
        if (z) {
            builderBuildUpon.appendQueryParameter("marketplace", "{\"marketplaceId\":\"SWIGGY\",\"businessLineId\":\"FOOD\"}");
        }
        return builderBuildUpon.build().toString();
    }
}

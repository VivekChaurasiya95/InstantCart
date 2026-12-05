package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.deeplinks.resolver.MovieBeamQRScanLinkResolver;
import in.swiggy.android.moviebeam.context.MovieBeamLoginContextManager$State;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.p0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/deeplinks/processor/MovieBeamQRScanLinkProcessor;", "Lin/swiggy/android/deeplinks/processor/HomeTabBaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/MovieBeamQRScanLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "movieBeamQRScanLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/MovieBeamQRScanLinkResolver;)V", "Landroid/net/Uri;", "uri", "", "", "getQueryParametersWithoutNullOrEmptyValues", "(Landroid/net/Uri;)Ljava/util/Map;", "Landroid/content/Intent;", "intent", "foodDeeplink", "createFoodPageIntent", "(Landroid/content/Intent;Ljava/lang/String;)Landroid/content/Intent;", "queryParams", "buildFoodPageDeeplink", "(Ljava/util/Map;)Ljava/lang/String;", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroid/os/Bundle;", "getIntentForHomeActivity", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)Landroid/os/Bundle;", "Companion", "in/swiggy/android/deeplinks/processor/w", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MovieBeamQRScanLinkProcessor extends HomeTabBaseLinkProcessor<MovieBeamQRScanLinkResolver> {

    @NotNull
    private static final String FOOD_PAGE_DEEPLINK = "swiggy://restaurantList";

    @NotNull
    private static final String IS_RELOAD_QUERY_PARAM = "is_reload";

    @NotNull
    private static final String TAG = "MovieBeamQRScanLinkProcessor";

    @NotNull
    public static final w Companion = new w();
    public static final int $stable = HomeTabBaseLinkProcessor.$stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovieBeamQRScanLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull MovieBeamQRScanLinkResolver movieBeamQRScanLinkResolver) {
        super(swiggyApplication, movieBeamQRScanLinkResolver);
        swiggyApplication.getClass();
        movieBeamQRScanLinkResolver.getClass();
    }

    private final String buildFoodPageDeeplink(Map<String, String> queryParams) {
        Uri.Builder builderBuildUpon = Uri.parse(FOOD_PAGE_DEEPLINK).buildUpon();
        String str = queryParams.get("hotelId");
        if (str != null && str.length() != 0) {
            builderBuildUpon.appendQueryParameter(IS_RELOAD_QUERY_PARAM, "true");
            builderBuildUpon.appendQueryParameter("movieBeamQRSource", "true");
        }
        for (Map.Entry<String, String> entry : queryParams.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        string.getClass();
        return string;
    }

    private final Intent createFoodPageIntent(Intent intent, String foodDeeplink) {
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(Uri.parse(foodDeeplink));
        intent2.putExtra("landingActivity", "restaurantList");
        intent2.putExtra("deeplink", foodDeeplink);
        return intent2;
    }

    private final Map<String, String> getQueryParametersWithoutNullOrEmptyValues(Uri uri) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null) {
            return p0.c();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null && queryParameter.length() != 0) {
                linkedHashMap.put(str, queryParameter);
            }
        }
        return linkedHashMap;
    }

    @Override // in.swiggy.android.deeplinks.processor.HomeTabBaseLinkProcessor
    @NotNull
    public Bundle getIntentForHomeActivity(@NotNull Intent intent, @NotNull AppCompatActivity activity) {
        intent.getClass();
        activity.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("landingActivity", "restaurantList");
        Uri data = intent.getData();
        bundle.putString("deeplink", data != null ? data.toString() : null);
        return bundle;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String dataString = intent.getDataString();
            if (dataString == null) {
                dataString = "";
            }
            Map<String, String> queryParametersWithoutNullOrEmptyValues = getQueryParametersWithoutNullOrEmptyValues(Uri.parse(dataString));
            String str = queryParametersWithoutNullOrEmptyValues.get("hotelId");
            if (str == null || str.length() == 0) {
                return createFoodPageIntent(intent, buildFoodPageDeeplink(queryParametersWithoutNullOrEmptyValues));
            }
            MovieBeamLoginContextManager$State movieBeamLoginContextManager$State = in.swiggy.android.moviebeam.context.b.f57473a;
            String str2 = queryParametersWithoutNullOrEmptyValues.get("hotelId");
            String str3 = str2 != null ? str2 : "";
            String str4 = queryParametersWithoutNullOrEmptyValues.get("roomNumber");
            String str5 = null;
            if (str4 != null) {
                if (str4.length() == 0) {
                    str4 = null;
                }
                str5 = str4;
            }
            in.swiggy.android.moviebeam.context.b.j(str3, str5);
            return createFoodPageIntent(intent, buildFoodPageDeeplink(queryParametersWithoutNullOrEmptyValues));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l(TAG, e2);
            return createFoodPageIntent(intent, buildFoodPageDeeplink(linkedHashMap));
        }
    }
}

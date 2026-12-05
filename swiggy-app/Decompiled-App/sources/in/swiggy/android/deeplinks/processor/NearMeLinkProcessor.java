package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.INearMeLinkResolver;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001a¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/deeplinks/processor/NearMeLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/INearMeLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "nearMeLinkResolver", "Ljava/util/Optional;", "Lin/swiggy/android/commonapp/navigator/k;", "searchLaunchIntentProvider", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/INearMeLinkResolver;Ljava/util/Optional;)V", "", PaymentConstants.URL, "", "isSearchDeeplink", "(Ljava/lang/String;)Z", "isNearMeDeeplink", "path", "extractSearchQuery", "(Ljava/lang/String;)Ljava/lang/String;", "query", "buildSearchDeeplink", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Ljava/util/Optional;", "Companion", "in/swiggy/android/deeplinks/processor/x", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NearMeLinkProcessor extends BaseLinkProcessor<INearMeLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private static final String CUISINE_PATTERN = "-cuisine-";

    @NotNull
    public static final x Companion = new x();

    @NotNull
    private static final String DISH_PATTERN = "-dish-";

    @NotNull
    private static final String NEAR_ME_SUFFIX = "-near-me";

    @NotNull
    private static final String TAG = "NearMeLinkProcessor";

    @NotNull
    private final Optional<in.swiggy.android.commonapp.navigator.k> searchLaunchIntentProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearMeLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull INearMeLinkResolver iNearMeLinkResolver, @NotNull Optional<in.swiggy.android.commonapp.navigator.k> optional) {
        super(swiggyApplication, iNearMeLinkResolver);
        swiggyApplication.getClass();
        iNearMeLinkResolver.getClass();
        optional.getClass();
        this.searchLaunchIntentProvider = optional;
    }

    private final String buildSearchDeeplink(String query) {
        return defpackage.w.D("swiggy://explore?query=", query, "&submitAction=DEEPLINK");
    }

    private final String extractSearchQuery(String path) {
        String lowerCase = path.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (StringsKt.K(lowerCase, DISH_PATTERN, false)) {
            String strM0 = StringsKt.m0(path, DISH_PATTERN, "");
            return StringsKt.u0(kotlin.text.x.t(StringsKt.l0(strM0, RemoteSettings.FORWARD_SLASH_STRING, strM0), "-", " ", false)).toString();
        }
        if (!StringsKt.K(lowerCase, CUISINE_PATTERN, false)) {
            return "";
        }
        String strM1 = StringsKt.m0(path, CUISINE_PATTERN, "");
        return StringsKt.u0(kotlin.text.x.t(StringsKt.l0(strM1, RemoteSettings.FORWARD_SLASH_STRING, strM1), "-", " ", false)).toString();
    }

    private final boolean isNearMeDeeplink(String url) {
        Uri uri = Uri.parse(url);
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        return kotlin.text.x.p(path, NEAR_ME_SUFFIX, false) && uri.getPathSegments().size() == 1;
    }

    private final boolean isSearchDeeplink(String url) {
        Uri uri = Uri.parse(url);
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        if (kotlin.text.x.p(path, NEAR_ME_SUFFIX, false)) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() == 1) {
                String str = pathSegments.get(0);
                str.getClass();
                if (StringsKt.K(str, DISH_PATTERN, true) || StringsKt.K(str, CUISINE_PATTERN, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        Double dF;
        Double dF2;
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        Uri uri = Uri.parse(dataString);
        String path = uri.getPath();
        String str = path != null ? path : "";
        try {
            if (isSearchDeeplink(dataString)) {
                String strExtractSearchQuery = extractSearchQuery(str);
                String strBuildSearchDeeplink = buildSearchDeeplink(strExtractSearchQuery);
                Bundle bundle = new Bundle();
                bundle.putString("landingActivity", "explore");
                bundle.putString("deeplink_uri", strBuildSearchDeeplink);
                bundle.putString("launchReferrer", dataString);
                bundle.putString("screenSource", "food");
                bundle.putString("marketplace", "{\n    \"marketplaceId\": \"SWIGGY\",\n    \"businessLineId\": \"FOOD\"\n}");
                bundle.putString("query", strExtractSearchQuery);
                bundle.putString("submitAction", "deeplink");
                in.swiggy.android.commonapp.navigator.l lVar = new in.swiggy.android.commonapp.navigator.l(bundle, intent.getAction(), Uri.parse(strBuildSearchDeeplink), 536870912, 16);
                lVar.c(((CommonAppApplication) getApplication()).m());
                return org.slf4j.helpers.g.q(getMApp(), lVar, (in.swiggy.android.commonapp.navigator.k) in.swiggy.android.instamart_widgets.di.b.R(this.searchLaunchIntentProvider));
            }
            if (!isNearMeDeeplink(dataString)) {
                Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
                intent2.setAction(intent.getAction());
                intent2.setData(intent.getData());
                return intent2;
            }
            Intent intent3 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
            intent3.setAction(intent.getAction());
            intent3.setData(intent.getData());
            intent3.putExtra("landingActivity", "restaurantList");
            String queryParameter = uri.getQueryParameter("lat");
            double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            intent3.putExtra("lat", (queryParameter == null || (dF2 = kotlin.text.w.f(queryParameter)) == null) ? 0.0d : dF2.doubleValue());
            String queryParameter2 = uri.getQueryParameter("lng");
            if (queryParameter2 != null && (dF = kotlin.text.w.f(queryParameter2)) != null) {
                dDoubleValue = dF.doubleValue();
            }
            intent3.putExtra("lng", dDoubleValue);
            intent3.putExtra("launchReferrer", dataString);
            intent3.putExtra("deeplink", dataString);
            return intent3;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l(TAG, e2);
            Intent intent4 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
            intent4.setAction(intent.getAction());
            intent4.setData(intent.getData());
            return intent4;
        }
    }
}

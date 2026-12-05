package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.widget.a1;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.ISeoSearchLinkResolver;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\"\u0011B/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 ¨\u0006#"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SeoSearchLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoSearchLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "seoSearchLinkResolver", "Lin/swiggy/android/deeplinks/utils/a;", "cityAddressMatcher", "Ljava/util/Optional;", "Lin/swiggy/android/commonapp/navigator/k;", "searchLaunchIntentProvider", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoSearchLinkResolver;Lin/swiggy/android/deeplinks/utils/a;Ljava/util/Optional;)V", "", "", "pathSegments", PaymentConstants.URL, "Lin/swiggy/android/deeplinks/processor/e0;", "resolveCityMismatchForSearch", "(Ljava/util/List;Ljava/lang/String;)Lin/swiggy/android/deeplinks/processor/e0;", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "searchQuery", "originalDeeplink", "Landroid/content/Intent;", "createCoordinatorIntent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "extractSearchQuery", "(Ljava/util/List;)Ljava/lang/String;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/deeplinks/utils/a;", "Ljava/util/Optional;", "Companion", "in/swiggy/android/deeplinks/processor/f0", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SeoSearchLinkProcessor extends BaseLinkProcessor<ISeoSearchLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private static final String CUISINE_ORDER_ONLINE_SUFFIX = "-cuisine-order-online";

    @NotNull
    public static final f0 Companion = new f0();

    @NotNull
    private static final String ORDER_ONLINE_SUFFIX = "-order-online";

    @NotNull
    private final in.swiggy.android.deeplinks.utils.a cityAddressMatcher;

    @NotNull
    private final Optional<in.swiggy.android.commonapp.navigator.k> searchLaunchIntentProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeoSearchLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ISeoSearchLinkResolver iSeoSearchLinkResolver, @NotNull in.swiggy.android.deeplinks.utils.a aVar, @NotNull Optional<in.swiggy.android.commonapp.navigator.k> optional) {
        super(swiggyApplication, iSeoSearchLinkResolver);
        swiggyApplication.getClass();
        iSeoSearchLinkResolver.getClass();
        aVar.getClass();
        optional.getClass();
        this.cityAddressMatcher = aVar;
        this.searchLaunchIntentProvider = optional;
    }

    private final Intent createCoordinatorIntent(String city, String searchQuery, String originalDeeplink) {
        int i2 = SeoDeeplinkCoordinatorActivity.t;
        return in.swiggy.android.commonapp.navigator.e.d(getMApp(), city, searchQuery, originalDeeplink);
    }

    private final String extractSearchQuery(List<String> pathSegments) {
        return pathSegments.size() < 3 ? "" : StringsKt.u0(kotlin.text.x.t(StringsKt.Z(StringsKt.Z((String) CollectionsKt.c0(pathSegments), CUISINE_ORDER_ONLINE_SUFFIX), ORDER_ONLINE_SUFFIX), "-", " ", false)).toString();
    }

    private final e0 resolveCityMismatchForSearch(List<String> pathSegments, String url) {
        if (!this.cityAddressMatcher.c()) {
            return new e0(null, false);
        }
        this.cityAddressMatcher.getClass();
        String strA = in.swiggy.android.deeplinks.utils.a.a(pathSegments);
        if (strA.length() == 0 || this.cityAddressMatcher.b(strA)) {
            return new e0(null, false);
        }
        return this.cityAddressMatcher.d(strA) == null ? new e0(createCoordinatorIntent(strA, extractSearchQuery(pathSegments), url), false) : new e0(null, true);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String strT;
        List<String> listPathSegments;
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        if (kotlin.text.x.x(dataString, "swiggy://", false)) {
            strT = kotlin.text.x.t(dataString, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = kotlin.text.x.t(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(dataString, "toing://", false)) {
            strT = kotlin.text.x.t(dataString, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = kotlin.text.x.x(dataString, "instamart://", false) ? kotlin.text.x.t(dataString, "instamart://", "https://www.swiggy.com/", false) : dataString;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(dataString, "swiggy://", false) || kotlin.text.x.x(dataString, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(dataString, "instamart://", false) || kotlin.text.x.x(dataString, "swiggydiners://", false) || kotlin.text.x.x(dataString, "toing://", false)) {
            try {
                int length = dataString.length();
                int iQ = StringsKt.Q(dataString, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && dataString.charAt(iQ + 1) == '/' && dataString.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = dataString.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i4++;
                    }
                    dataString.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null) {
            httpUrlV.getHost();
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        ArrayList arrayListL = (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) ? kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        e0 e0VarResolveCityMismatchForSearch = resolveCityMismatchForSearch(arrayListL, dataString);
        Intent intentB = e0VarResolveCityMismatchForSearch.b();
        if (intentB != null) {
            return intentB;
        }
        String strExtractSearchQuery = extractSearchQuery(arrayListL);
        Bundle bundleG = a1.g("landingActivity", "explore", "launchReferrer", dataString);
        bundleG.putString("screenSource", "food");
        bundleG.putString("query", strExtractSearchQuery);
        bundleG.putBoolean("is_seo_flow", true);
        if (e0VarResolveCityMismatchForSearch.a()) {
            bundleG.putBoolean("showIntentLocation", true);
        }
        in.swiggy.android.commonapp.navigator.l lVar = new in.swiggy.android.commonapp.navigator.l(bundleG, intent.getAction(), null, 603979776, 20);
        lVar.c(((CommonAppApplication) getApplication()).m());
        return org.slf4j.helpers.g.q(getMApp(), lVar, (in.swiggy.android.commonapp.navigator.k) in.swiggy.android.instamart_widgets.di.b.R(this.searchLaunchIntentProvider));
    }
}

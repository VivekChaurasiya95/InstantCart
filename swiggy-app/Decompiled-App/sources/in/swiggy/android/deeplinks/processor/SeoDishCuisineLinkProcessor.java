package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.ISeoDishCuisineLinkResolver;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!¨\u0006$"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SeoDishCuisineLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoDishCuisineLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "seoDishCuisineLinkResolver", "Lin/swiggy/android/deeplinks/utils/a;", "cityAddressMatcher", "Ljava/util/Optional;", "Lin/swiggy/android/commonapp/navigator/k;", "searchLaunchIntentProvider", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoDishCuisineLinkResolver;Lin/swiggy/android/deeplinks/utils/a;Ljava/util/Optional;)V", "", "", "pathSegments", "searchQuery", "originalDeeplink", "Landroid/content/Intent;", "intentForUnresolvedSeoCity", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "", "isCityMismatch", "(Ljava/util/List;)Z", "intent", "cityMismatch", "createSearchIntent", "(Landroid/content/Intent;Ljava/lang/String;Z)Landroid/content/Intent;", "extractSearchQuery", "(Ljava/util/List;)Ljava/lang/String;", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/deeplinks/utils/a;", "Ljava/util/Optional;", "Companion", "in/swiggy/android/deeplinks/processor/c0", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SeoDishCuisineLinkProcessor extends BaseLinkProcessor<ISeoDishCuisineLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final c0 Companion = new c0();

    @NotNull
    private static final Regex SEARCH_SUFFIX_REGEX = new Regex("-(?:dish|cuisine)-restaurants$", RegexOption.IGNORE_CASE);

    @NotNull
    private final in.swiggy.android.deeplinks.utils.a cityAddressMatcher;

    @NotNull
    private final Optional<in.swiggy.android.commonapp.navigator.k> searchLaunchIntentProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeoDishCuisineLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ISeoDishCuisineLinkResolver iSeoDishCuisineLinkResolver, @NotNull in.swiggy.android.deeplinks.utils.a aVar, @NotNull Optional<in.swiggy.android.commonapp.navigator.k> optional) {
        super(swiggyApplication, iSeoDishCuisineLinkResolver);
        swiggyApplication.getClass();
        iSeoDishCuisineLinkResolver.getClass();
        aVar.getClass();
        optional.getClass();
        this.cityAddressMatcher = aVar;
        this.searchLaunchIntentProvider = optional;
    }

    private final Intent createSearchIntent(Intent intent, String searchQuery, boolean cityMismatch) {
        Bundle bundleB = com.airbnb.lottie.compose.a.b("landingActivity", "explore");
        bundleB.putString("launchReferrer", intent.getDataString());
        bundleB.putString("screenSource", "food");
        bundleB.putString("query", searchQuery);
        bundleB.putBoolean("is_seo_flow", true);
        if (cityMismatch) {
            bundleB.putBoolean("showIntentLocation", true);
        }
        in.swiggy.android.commonapp.navigator.l lVar = new in.swiggy.android.commonapp.navigator.l(bundleB, intent.getAction(), null, 603979776, 20);
        lVar.c(((CommonAppApplication) getApplication()).m());
        return org.slf4j.helpers.g.q(getMApp(), lVar, (in.swiggy.android.commonapp.navigator.k) in.swiggy.android.instamart_widgets.di.b.R(this.searchLaunchIntentProvider));
    }

    private final String extractSearchQuery(List<String> pathSegments) {
        if (pathSegments.size() < 3) {
            return "";
        }
        return StringsKt.u0(kotlin.text.x.t(SEARCH_SUFFIX_REGEX.replace((CharSequence) CollectionsKt.c0(pathSegments), ""), "-", " ", false)).toString();
    }

    private final Intent intentForUnresolvedSeoCity(List<String> pathSegments, String searchQuery, String originalDeeplink) {
        if (!this.cityAddressMatcher.c()) {
            return null;
        }
        this.cityAddressMatcher.getClass();
        String strA = in.swiggy.android.deeplinks.utils.a.a(pathSegments);
        if (strA.length() == 0 || this.cityAddressMatcher.b(strA) || this.cityAddressMatcher.d(strA) != null) {
            return null;
        }
        int i2 = SeoDeeplinkCoordinatorActivity.t;
        return in.swiggy.android.commonapp.navigator.e.d(getMApp(), strA, searchQuery, originalDeeplink);
    }

    private final boolean isCityMismatch(List<String> pathSegments) {
        if (!this.cityAddressMatcher.c()) {
            return false;
        }
        this.cityAddressMatcher.getClass();
        String strA = in.swiggy.android.deeplinks.utils.a.a(pathSegments);
        return strA.length() > 0 && !this.cityAddressMatcher.b(strA);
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
        String strExtractSearchQuery = extractSearchQuery(arrayListL);
        boolean zIsCityMismatch = isCityMismatch(arrayListL);
        Intent intentIntentForUnresolvedSeoCity = intentForUnresolvedSeoCity(arrayListL, strExtractSearchQuery, dataString);
        return intentIntentForUnresolvedSeoCity != null ? intentIntentForUnresolvedSeoCity : createSearchIntent(intent, strExtractSearchQuery, zIsCityMismatch);
    }
}

package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.ISeoCityOrderOnlineLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SeoCityOrderOnlineLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoCityOrderOnlineLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "seoCityOrderOnlineLinkResolver", "Lin/swiggy/android/deeplinks/utils/a;", "cityAddressMatcher", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoCityOrderOnlineLinkResolver;Lin/swiggy/android/deeplinks/utils/a;)V", "", "", "pathSegments", "originalDeeplink", "Landroid/content/Intent;", "intentForUnresolvedSeoCity", "(Ljava/util/List;Ljava/lang/String;)Landroid/content/Intent;", "", "isCityMismatch", "(Ljava/util/List;)Z", "intent", "cityMismatch", "createFoodHomeIntent", "(Landroid/content/Intent;Z)Landroid/content/Intent;", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/deeplinks/utils/a;", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SeoCityOrderOnlineLinkProcessor extends BaseLinkProcessor<ISeoCityOrderOnlineLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final in.swiggy.android.deeplinks.utils.a cityAddressMatcher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeoCityOrderOnlineLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ISeoCityOrderOnlineLinkResolver iSeoCityOrderOnlineLinkResolver, @NotNull in.swiggy.android.deeplinks.utils.a aVar) {
        super(swiggyApplication, iSeoCityOrderOnlineLinkResolver);
        swiggyApplication.getClass();
        iSeoCityOrderOnlineLinkResolver.getClass();
        aVar.getClass();
        this.cityAddressMatcher = aVar;
    }

    private final Intent createFoodHomeIntent(Intent intent, boolean cityMismatch) {
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtra("landingActivity", "restaurantList");
        intent2.putExtra("launchReferrer", intent.getDataString());
        intent2.putExtra("deeplink", intent.getDataString());
        intent2.putExtra("is_seo_flow", true);
        if (cityMismatch) {
            intent2.putExtra("showIntentLocation", true);
        }
        return intent2;
    }

    private final Intent intentForUnresolvedSeoCity(List<String> pathSegments, String originalDeeplink) {
        if (!this.cityAddressMatcher.c()) {
            return null;
        }
        this.cityAddressMatcher.getClass();
        String strA = in.swiggy.android.deeplinks.utils.a.a(pathSegments);
        if (strA.length() == 0 || this.cityAddressMatcher.b(strA) || this.cityAddressMatcher.d(strA) != null) {
            return null;
        }
        int i2 = SeoDeeplinkCoordinatorActivity.t;
        return in.swiggy.android.commonapp.navigator.e.a(getMApp(), strA, originalDeeplink);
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
        boolean zIsCityMismatch = isCityMismatch(arrayListL);
        Intent intentIntentForUnresolvedSeoCity = intentForUnresolvedSeoCity(arrayListL, dataString);
        return intentIntentForUnresolvedSeoCity != null ? intentIntentForUnresolvedSeoCity : createFoodHomeIntent(intent, zIsCityMismatch);
    }
}

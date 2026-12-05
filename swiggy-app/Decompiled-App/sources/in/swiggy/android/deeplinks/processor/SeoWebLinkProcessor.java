package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.SeoWebLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.ISeoWebLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SeoWebLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISeoWebLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "Lin/swiggy/android/deeplinks/resolver/SeoWebLinkResolver;", "seoWebLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/SeoWebLinkResolver;)V", "Landroid/content/Intent;", "intent", "createFoodHomeIntent", "(Landroid/content/Intent;)Landroid/content/Intent;", Labels.HyperSdk.PROCESS, "Companion", "in/swiggy/android/deeplinks/processor/g0", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SeoWebLinkProcessor extends BaseLinkProcessor<ISeoWebLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final g0 Companion = new g0();

    @NotNull
    private static final String PATH_MY_ACCOUNT_PAYMENTS = "/my-account/payments";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeoWebLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull SeoWebLinkResolver seoWebLinkResolver) {
        super(swiggyApplication, seoWebLinkResolver);
        swiggyApplication.getClass();
        seoWebLinkResolver.getClass();
    }

    private final Intent createFoodHomeIntent(Intent intent) {
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtra("landingActivity", "restaurantList");
        intent2.putExtra("launchReferrer", intent.getDataString());
        return intent2;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String strT;
        List<String> listPathSegments;
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString != null) {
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
            if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
        }
        return createFoodHomeIntent(intent);
    }
}

package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.IUserPhoneConsentDeeplinkResolver;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lin/swiggy/android/deeplinks/processor/UserPhoneConsentDeeplinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IUserPhoneConsentDeeplinkResolver;", "myApp", "Lin/swiggy/android/SwiggyApplication;", "resolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IUserPhoneConsentDeeplinkResolver;)V", "getMyApp", "()Lin/swiggy/android/SwiggyApplication;", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserPhoneConsentDeeplinkProcessor extends BaseLinkProcessor<IUserPhoneConsentDeeplinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final SwiggyApplication myApp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPhoneConsentDeeplinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IUserPhoneConsentDeeplinkResolver iUserPhoneConsentDeeplinkResolver) {
        super(swiggyApplication, iUserPhoneConsentDeeplinkResolver);
        swiggyApplication.getClass();
        iUserPhoneConsentDeeplinkResolver.getClass();
        this.myApp = swiggyApplication;
    }

    @NotNull
    public final SwiggyApplication getMyApp() {
        return this.myApp;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String strT;
        List<String> listPathSegments;
        intent.getClass();
        String dataString = intent.getDataString();
        Intent intent2 = new Intent(this.myApp, (Class<?>) UserPhoneNumberConsentActivity.class);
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
            String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("source") : null;
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putString("source", strQueryParameter);
            intent2.putExtras(extras);
        }
        return intent2;
    }
}

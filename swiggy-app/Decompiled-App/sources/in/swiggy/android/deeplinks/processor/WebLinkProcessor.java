package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.URLUtil;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.interfaces.IWebLinkResolver;
import in.swiggy.android.feature.web.WebviewActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001:B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u0015J\u001f\u0010%\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010*R.\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u00104\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00107\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lin/swiggy/android/deeplinks/processor/WebLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IWebLinkResolver;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "webLinkResolver", "Lin/swiggy/android/analytics/interfaces/a;", "swiggyEventHandler", "Lin/swiggy/android/analytics/newrelic/b;", "newrelicPerformanceUtils", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IWebLinkResolver;Lin/swiggy/android/analytics/interfaces/a;Lin/swiggy/android/analytics/newrelic/b;)V", "Landroid/content/Intent;", "intent", "", "isExternal", "", "logNewrelicError", "(Landroid/content/Intent;Z)V", "homeIntent", "(Landroid/content/Intent;)Landroid/content/Intent;", "showNavBar", "webIntent", "(Landroid/content/Intent;Ljava/lang/Boolean;)Landroid/content/Intent;", "Landroid/net/Uri;", "data", "getLinkUri", "(Landroid/net/Uri;)Landroid/net/Uri;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", WebLinkProcessor.OBJECT_VALUE, "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", Labels.HyperSdk.PROCESS, "", "source", "processIntent", "(Landroid/content/Intent;Ljava/lang/String;)Landroid/content/Intent;", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/analytics/interfaces/a;", "Lin/swiggy/android/analytics/newrelic/b;", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", "setFeatureFlags", "(Ldagger/a;)V", "getFeatureFlags$annotations", "()V", "isTrackKeepOpenOnExternalLinkRedirection$delegate", "Lkotlin/Lazy;", "isTrackKeepOpenOnExternalLinkRedirection", "()Z", "Companion", "in/swiggy/android/deeplinks/processor/m0", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WebLinkProcessor extends BaseLinkProcessor<IWebLinkResolver> implements in.swiggy.android.deeplink.interfaces.d {
    public static final int $stable = 8;

    @NotNull
    public static final m0 Companion = new m0();

    @NotNull
    private static final String EVENT_NAME = "swiggy_external_deeplink_webview";

    @NotNull
    private static final String KEY_EXTERNAL_WEBVIEW_URL = "external_webview_url";

    @NotNull
    private static final String KEY_URL = "url";

    @NotNull
    private static final String OBJECT_VALUE = "renderTarget";
    public dagger.a featureFlags;

    /* JADX INFO: renamed from: isTrackKeepOpenOnExternalLinkRedirection$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isTrackKeepOpenOnExternalLinkRedirection;

    @NotNull
    private final in.swiggy.android.analytics.newrelic.b newrelicPerformanceUtils;

    @NotNull
    private final in.swiggy.android.analytics.interfaces.a swiggyEventHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IWebLinkResolver iWebLinkResolver, @NotNull in.swiggy.android.analytics.interfaces.a aVar, @NotNull in.swiggy.android.analytics.newrelic.b bVar) {
        super(commonAppApplication, iWebLinkResolver);
        commonAppApplication.getClass();
        iWebLinkResolver.getClass();
        aVar.getClass();
        bVar.getClass();
        this.swiggyEventHandler = aVar;
        this.newrelicPerformanceUtils = bVar;
        this.isTrackKeepOpenOnExternalLinkRedirection = LazyKt.lazy(new com.moengage.core.internal.data.reports.l(this, 26));
    }

    public static /* synthetic */ void getFeatureFlags$annotations() {
    }

    private final Uri getLinkUri(Uri data) {
        Uri uri;
        String queryParameter = data.getQueryParameter("webview_url");
        if (queryParameter == null || (uri = Uri.parse(queryParameter)) == null) {
            return null;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames2 = data.getQueryParameterNames();
        queryParameterNames2.getClass();
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : queryParameterNames2) {
            String str = (String) obj;
            if (!Intrinsics.e(str, "webview_url") && !queryParameterNames.contains(str)) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            String queryParameter2 = data.getQueryParameter(str2);
            if (queryParameter2 != null) {
                builderBuildUpon.appendQueryParameter(str2, queryParameter2);
            }
        }
        return builderBuildUpon.build();
    }

    private final Intent homeIntent(Intent intent) {
        Uri linkUri;
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.putExtra("landingActivity", Labels.Android.WEBVIEW);
        intent2.putExtra("launchReferrer", intent.getDataString());
        Uri data = intent.getData();
        String string = null;
        if (data != null && (linkUri = getLinkUri(data)) != null) {
            string = linkUri.toString();
        }
        intent2.putExtra("webview_url", string);
        intent2.putExtra("is_external", true);
        return intent2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTrackKeepOpenOnExternalLinkRedirection_delegate$lambda$0(WebLinkProcessor webLinkProcessor) {
        String value = ((IFeatureFlags) webLinkProcessor.getFeatureFlags().get()).getValue("track_keep_open_on_external_link_redirection");
        if (value == null) {
            value = "true";
        }
        return com.facebook.appevents.j.O(value, false);
    }

    private final void logNewrelicError(Intent intent, boolean isExternal) {
        int iR;
        Uri data = intent.getData();
        if (data != null) {
            Uri linkUri = getLinkUri(data);
            String string = linkUri != null ? linkUri.toString() : null;
            boolean zIsHttpUrl = URLUtil.isHttpUrl(string);
            boolean zIsHttpsUrl = URLUtil.isHttpsUrl(string);
            if (string != null) {
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = string.toLowerCase(locale);
                lowerCase.getClass();
                iR = StringsKt.R(lowerCase, "onelink", 0, false, 6);
            } else {
                iR = 0;
            }
            boolean z = iR > 0;
            boolean z2 = (zIsHttpUrl || zIsHttpsUrl) ? false : true;
            boolean z3 = (!isExternal && zIsHttpUrl) || z;
            if (z2 || z3) {
                in.swiggy.android.commons.utils.c.M(string, isExternal);
            }
        }
    }

    private final Intent webIntent(Intent intent, Boolean showNavBar) {
        String queryParameter;
        Intent intent2 = new Intent(getMApp(), (Class<?>) WebviewActivity.class);
        intent2.putExtra("WebviewActivity.callerName", CallerContext.OTHER.getContext());
        if (showNavBar != null) {
            intent2.putExtra(".showNavBar", showNavBar.booleanValue());
        }
        intent2.putExtra("landingActivity", Labels.Android.WEBVIEW);
        Uri data = intent.getData();
        if (data != null) {
            Uri linkUri = getLinkUri(data);
            intent2.putExtra("WebviewActivity.loadUrl", linkUri != null ? linkUri.toString() : null);
        }
        Uri data2 = intent.getData();
        intent2.putExtra(".isInAppBrowser", (data2 == null || (queryParameter = data2.getQueryParameter("is_in_app_browser")) == null) ? false : Boolean.parseBoolean(queryParameter));
        return intent2;
    }

    @NotNull
    public final dagger.a getFeatureFlags() {
        dagger.a aVar = this.featureFlags;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final boolean isTrackKeepOpenOnExternalLinkRedirection() {
        return ((Boolean) this.isTrackKeepOpenOnExternalLinkRedirection.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        return processIntent(intent, null);
    }

    @NotNull
    public final Intent processIntent(@NotNull Intent intent, String source) {
        Uri linkUri;
        String queryParameter;
        String queryParameter2;
        intent.getClass();
        Uri data = intent.getData();
        boolean z = (data == null || (queryParameter2 = data.getQueryParameter("is_external")) == null) ? false : Boolean.parseBoolean(queryParameter2);
        Uri data2 = intent.getData();
        String string = null;
        Boolean boolValueOf = (data2 == null || (queryParameter = data2.getQueryParameter("show_nav_bar")) == null) ? null : Boolean.valueOf(Boolean.parseBoolean(queryParameter));
        Uri data3 = intent.getData();
        if (data3 != null && (linkUri = getLinkUri(data3)) != null) {
            string = linkUri.toString();
        }
        logNewrelicError(intent, z);
        if (!z) {
            return webIntent(intent, boolValueOf);
        }
        if (!Intrinsics.e(source, "TrackOrderScreen") || !isTrackKeepOpenOnExternalLinkRedirection()) {
            return homeIntent(intent);
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(string));
        intent2.putExtra("is_external", true);
        intent2.putExtra("source_screen", source);
        return intent2;
    }

    @Override // in.swiggy.android.deeplink.interfaces.d
    @NotNull
    public Intent processWithSource(@NotNull String source, @NotNull Intent intent) {
        source.getClass();
        intent.getClass();
        Intent intentProcessIntent = processIntent(intent, source);
        intentProcessIntent.putExtra("source_screen", source);
        return intentProcessIntent;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        String string;
        String string2;
        String string3;
        childIntent.getClass();
        activity.getClass();
        boolean booleanExtra = childIntent.getBooleanExtra("is_external", false);
        if (activity instanceof DeepLinkActivity) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle extras = childIntent.getExtras();
            if (extras != null && (string3 = extras.getString("webview_url")) != null) {
                linkedHashMap.put(KEY_EXTERNAL_WEBVIEW_URL, string3);
            }
            Bundle extras2 = childIntent.getExtras();
            if (extras2 != null && (string2 = extras2.getString("WebviewActivity.loadUrl")) != null) {
                linkedHashMap.put("url", string2);
            }
            in.swiggy.android.analytics.interfaces.a aVar = this.swiggyEventHandler;
            aVar.p(aVar.v(9999, "DeepLinkActivity", EVENT_NAME, OBJECT_VALUE, linkedHashMap));
            this.newrelicPerformanceUtils.a(EVENT_NAME, linkedHashMap);
            super.renderTarget(childIntent, activity);
            return;
        }
        if (!Intrinsics.e(childIntent.getStringExtra("source_screen"), "TrackOrderScreen") || !booleanExtra || !isTrackKeepOpenOnExternalLinkRedirection()) {
            super.renderTarget(childIntent, activity);
            return;
        }
        if (activity.getPackageManager().resolveActivity(childIntent, 0) == null) {
            Uri data = childIntent.getData();
            string = data != null ? data.toString() : null;
            if (string == null) {
                super.renderTarget(childIntent, activity);
                return;
            }
            Intent intent = new Intent(getMApp(), (Class<?>) WebviewActivity.class);
            intent.putExtra("WebviewActivity.callerName", CallerContext.OTHER.getContext());
            intent.putExtra("WebviewActivity.loadUrl", string);
            super.renderTarget(intent, activity);
            return;
        }
        try {
            activity.startActivity(childIntent);
        } catch (Exception unused) {
            Uri data2 = childIntent.getData();
            string = data2 != null ? data2.toString() : null;
            if (string != null) {
                Intent intent2 = new Intent(getMApp(), (Class<?>) WebviewActivity.class);
                intent2.putExtra("WebviewActivity.callerName", CallerContext.OTHER.getContext());
                intent2.putExtra("WebviewActivity.loadUrl", string);
                super.renderTarget(intent2, activity);
            }
        }
    }

    public final void setFeatureFlags(@NotNull dagger.a aVar) {
        aVar.getClass();
        this.featureFlags = aVar;
    }
}

package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.IAppLinkResolver;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J.\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00132\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$¨\u0006%"}, d2 = {"Lin/swiggy/android/deeplinks/processor/AppLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IAppLinkResolver;", "Lin/swiggy/android/deeplink/f;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "appLinkResolver", "", "Lin/swiggy/android/deeplinks/processor/e;", "composeNavigationDelegates", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IAppLinkResolver;Ljava/util/Set;)V", "Landroid/content/Intent;", "intent", "Landroid/os/Bundle;", "getBundle", "(Landroid/content/Intent;)Landroid/os/Bundle;", "createComposeIntent", "(Landroid/content/Intent;)Landroid/content/Intent;", "T", "Lkotlin/Function1;", in.swiggy.android.tejas.oldapi.models.order.t.TYPE_BLOCK, "firstComposeResult", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", Labels.HyperSdk.PROCESS, "Lin/swiggy/android/deeplink/g;", "request", "Lin/swiggy/android/deeplink/e;", "getInPlaceDeepLinkRoute", "(Lin/swiggy/android/deeplink/g;)Lin/swiggy/android/deeplink/e;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "Ljava/util/Set;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppLinkProcessor extends BaseLinkProcessor<IAppLinkResolver> implements in.swiggy.android.deeplink.f {
    public static final int $stable = 8;

    @NotNull
    private final Set<e> composeNavigationDelegates;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IAppLinkResolver iAppLinkResolver, @NotNull Set<e> set) {
        super(commonAppApplication, iAppLinkResolver);
        commonAppApplication.getClass();
        iAppLinkResolver.getClass();
        set.getClass();
        this.composeNavigationDelegates = set;
    }

    private final Intent createComposeIntent(Intent intent) {
        String dataString = intent.getDataString();
        if (dataString == null) {
            return null;
        }
        in.swiggy.android.commons.utils.g0 g0Var = new in.swiggy.android.commons.utils.g0(dataString);
        if (!Intrinsics.e(g0Var.f31972c, CTAData.TYPE_FAVORITES)) {
            return null;
        }
        f fVar = new f(g0Var, dataString, null, true, false, intent.getAction(), intent.getData(), intent.getBooleanExtra("launched_from_deeplink_activity", false), null, 276);
        Iterator<T> it = this.composeNavigationDelegates.iterator();
        while (it.hasNext()) {
            Intent intentA = ((j0) ((e) it.next())).a(fVar);
            if (intentA != null) {
                return intentA;
            }
        }
        return null;
    }

    private final <T> T firstComposeResult(Function1<? super e, ? extends T> block) {
        Iterator<T> it = this.composeNavigationDelegates.iterator();
        while (it.hasNext()) {
            T t = (T) block.invoke((e) it.next());
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x0212  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Bundle getBundle(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        String dataString = intent.getDataString();
        if (dataString != null) {
            Uri uri = Uri.parse(dataString);
            String host = uri.getHost();
            List<String> pathSegments = uri.getPathSegments();
            extras.putString("launchReferrer", dataString);
            if (host != null) {
                switch (host.hashCode()) {
                    case -2119691832:
                        if (host.equals("swiggyMoneyV2")) {
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case -1285945623:
                        if (host.equals("swiggyMoneyKyc")) {
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case -1274492040:
                        if (host.equals("filter")) {
                            extras.putString("landingActivity", "filter");
                            Set<String> queryParameterNames = uri.getQueryParameterNames();
                            if (queryParameterNames.contains("CUISINES")) {
                                extras.putString("CUISINES", uri.getQueryParameter("CUISINES"));
                            }
                            if (queryParameterNames.contains("SHOW_RESTAURANTS_WITH")) {
                                extras.putString("SHOW_RESTAURANTS_WITH", uri.getQueryParameter("SHOW_RESTAURANTS_WITH"));
                            }
                            if (queryParameterNames.contains("sortBy")) {
                                extras.putString("sortBy", uri.getQueryParameter("sortBy"));
                            }
                        }
                        break;
                    case -1183699191:
                        if (host.equals("invite")) {
                            extras.putString("landingActivity", "new_referral");
                        }
                        break;
                    case -1019793001:
                        if (host.equals("offers")) {
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case -858742088:
                        if (host.equals("file_storage")) {
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case -513725238:
                        if (host.equals("paymentModes")) {
                            String queryParameter = uri.getQueryParameter("showInfoMessage");
                            if (queryParameter != null && queryParameter.length() != 0) {
                                extras.putString("showBottomSheet", uri.getQueryParameter("showInfoMessage"));
                            }
                            String queryParameter2 = uri.getQueryParameter("openInAppUpi");
                            if (queryParameter2 != null && queryParameter2.length() != 0) {
                                extras.putBoolean("openInAppUpi", com.facebook.appevents.j.O(uri.getQueryParameter("openInAppUpi"), false));
                            }
                            String queryParameter3 = uri.getQueryParameter("cx");
                            if (queryParameter3 != null && queryParameter3.length() != 0) {
                                extras.putString("triggeredFrom", uri.getQueryParameter("cx"));
                            }
                            String queryParameter4 = uri.getQueryParameter("closeAfterTxn");
                            if (queryParameter4 != null && queryParameter4.length() != 0) {
                                extras.putBoolean("closeAfterTxn", com.facebook.appevents.j.O(uri.getQueryParameter("closeAfterTxn"), false));
                            }
                            extras.putString("landingActivity", "paymentModes");
                        }
                        break;
                    case -309425751:
                        if (host.equals("profile")) {
                            extras.putString("swiggy_money_weburl", uri.getQueryParameter("swiggy_money_weburl"));
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case 110621003:
                        if (host.equals("track")) {
                            String queryParameter5 = uri.getQueryParameter("ordId");
                            if (pathSegments != null) {
                                if (!com.bumptech.glide.d.a0(queryParameter5)) {
                                    extras.putString("landingActivity", "track_with_id");
                                    extras.putString("ordId", queryParameter5);
                                } else if (pathSegments.size() > 0) {
                                    extras.putString("landingActivity", "track");
                                    String str = pathSegments.get(0);
                                    str.getClass();
                                    extras.putString("ordKey", StringsKt.u0(str).toString());
                                }
                            }
                        }
                        break;
                    case 156303701:
                        if (host.equals("toing_referral")) {
                            extras.putString("landingActivity", "toing_referral");
                        }
                        break;
                    case 586052842:
                        if (host.equals(CTAData.TYPE_FAVORITES)) {
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case 983597686:
                        if (host.equals("ratings")) {
                            extras.putString("landingActivity", "ratings");
                            extras.putString("order_id", uri.getQueryParameter("order_id"));
                        }
                        break;
                    case 1225185181:
                        if (host.equals("in-app-update")) {
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case 1382682413:
                        if (host.equals("payments")) {
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case 1434631203:
                        if (host.equals("settings")) {
                            extras.putString("landingActivity", "settings");
                        }
                        break;
                    case 1671642405:
                        if (host.equals(CTAData.TYPE_HIDDEN)) {
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case 1768899832:
                        if (host.equals("referrerLanding")) {
                            extras.putString("landingActivity", "referrerLanding");
                        }
                        break;
                    case 1946608069:
                        if (host.equals("super-landing")) {
                            extras.putString("landingActivity", host);
                        }
                        break;
                    case 1963382620:
                        if (host.equals("new_referral")) {
                            extras.putString("referral_code", uri.getQueryParameter("referral_code"));
                            extras.putString(FirebaseAnalytics.Param.CAMPAIGN_ID, uri.getQueryParameter(FirebaseAnalytics.Param.CAMPAIGN_ID));
                            extras.putString("landingActivity", "new_referral");
                        }
                        break;
                }
                return extras;
            }
        }
        return extras;
    }

    @Override // in.swiggy.android.deeplink.f
    public in.swiggy.android.deeplink.e getInPlaceDeepLinkRoute(@NotNull in.swiggy.android.deeplink.g request) {
        LandingCollectionRoute landingCollectionRouteB;
        request.getClass();
        in.swiggy.android.commons.utils.g0 g0Var = new in.swiggy.android.commons.utils.g0(request.a());
        if (Intrinsics.e(g0Var.f31972c, CTAData.TYPE_FAVORITES)) {
            f fVar = new f(g0Var, request.a(), null, true, false, null, null, false, request.b(), 244);
            Iterator<T> it = this.composeNavigationDelegates.iterator();
            while (it.hasNext()) {
                j0 j0Var = (j0) ((e) it.next());
                j0Var.getClass();
                if (kotlin.text.x.q(j0.d(fVar.g(), "flag_no_history"), "true", true) || (landingCollectionRouteB = j0Var.b(fVar)) == null) {
                    landingCollectionRouteB = null;
                } else {
                    in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                    com.swiggy.gandalf.widgets.v2.h.A("", "compose-collection");
                }
                if (landingCollectionRouteB != null) {
                    return landingCollectionRouteB;
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intentCreateComposeIntent = createComposeIntent(intent);
        if (intentCreateComposeIntent != null) {
            return intentCreateComposeIntent;
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(getBundle(intent));
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        String strT;
        List<String> listPathSegments;
        String host;
        childIntent.getClass();
        activity.getClass();
        String dataString = childIntent.getDataString();
        if ((activity instanceof LynxActivity) && dataString != null) {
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
            String strSubstring = "";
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
                            } else {
                                i4++;
                            }
                        }
                        strSubstring = dataString.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
                strSubstring = host;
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
            if (strSubstring.equals("profile")) {
                int i5 = AccountContainerActivity.C;
                in.swiggy.android.widget.instamart.grid.di.a.q(activity);
                return;
            }
        }
        super.renderTarget(childIntent, activity);
    }

    public AppLinkProcessor(CommonAppApplication commonAppApplication, IAppLinkResolver iAppLinkResolver, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(commonAppApplication, iAppLinkResolver, (i2 & 4) != 0 ? EmptySet.f87282a : set);
    }
}

package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.ICityRestLinkResolver;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0016\u001a\u0004\u0018\u00010\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u0004\u0018\u00010\u0010*\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0014H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.¨\u00061"}, d2 = {"Lin/swiggy/android/deeplinks/processor/CityRestLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ICityRestLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "application", "linkResolver", "Lin/swiggy/android/deeplinks/utils/a;", "cityAddressMatcher", "Lin/swiggy/android/deeplinkactivity/i;", "killSwitchEvaluator", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ICityRestLinkResolver;Lin/swiggy/android/deeplinks/utils/a;Lin/swiggy/android/deeplinkactivity/i;Ldagger/a;)V", "", "", "pathSegments", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "link", "Landroid/content/Intent;", "menuDestination", "intentForUnresolvedSeoCity", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "originalDeeplink", "createCoordinatorIntent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "deeplink", "createMenuDestination", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "", "isMenuComposeMigrationEnabled", "()Z", "Landroid/net/Uri;", "resolveCartScopeForMenuDeeplink", "(Landroid/net/Uri;)Ljava/lang/String;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "inputString", "extractRestaurantId", "(Ljava/lang/String;)Ljava/lang/String;", "Lin/swiggy/android/SwiggyApplication;", "Lin/swiggy/android/deeplinks/utils/a;", "Lin/swiggy/android/deeplinkactivity/i;", "Ldagger/a;", "Companion", "in/swiggy/android/deeplinks/processor/d", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CityRestLinkProcessor extends BaseLinkProcessor<ICityRestLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private static final d Companion = new d();

    @NotNull
    private static final String QUERY_PARAM_SCOPE = "scope";

    @NotNull
    private final SwiggyApplication application;

    @NotNull
    private final in.swiggy.android.deeplinks.utils.a cityAddressMatcher;

    @NotNull
    private final dagger.a featureFlags;

    @NotNull
    private final in.swiggy.android.deeplinkactivity.i killSwitchEvaluator;

    /* JADX INFO: renamed from: in.swiggy.android.deeplinks.processor.CityRestLinkProcessor$resolveCartScopeForMenuDeeplink$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        public AnonymousClass1(MroCartScope.Companion companion) {
            super(1, companion, MroCartScope.Companion.class, "normalizeScopeValue", "normalizeScopeValue(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((MroCartScope.Companion) this.receiver).normalizeScopeValue((String) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CityRestLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ICityRestLinkResolver iCityRestLinkResolver, @NotNull in.swiggy.android.deeplinks.utils.a aVar, @NotNull in.swiggy.android.deeplinkactivity.i iVar, @NotNull dagger.a aVar2) {
        super(swiggyApplication, iCityRestLinkResolver);
        swiggyApplication.getClass();
        iCityRestLinkResolver.getClass();
        aVar.getClass();
        iVar.getClass();
        aVar2.getClass();
        this.application = swiggyApplication;
        this.cityAddressMatcher = aVar;
        this.killSwitchEvaluator = iVar;
        this.featureFlags = aVar2;
    }

    private final Intent createCoordinatorIntent(String city, String restaurantId, String originalDeeplink, Intent menuDestination) {
        int i2 = SeoDeeplinkCoordinatorActivity.t;
        return in.swiggy.android.commonapp.navigator.e.b(this.application, city, restaurantId, null, originalDeeplink, menuDestination, 8);
    }

    private final Intent createMenuDestination(String restaurantId, String deeplink) {
        if (!isMenuComposeMigrationEnabled() || this.killSwitchEvaluator.a(null, false, false) != null) {
            Intent intent = new Intent(this.application, (Class<?>) MenuV2Activity.class);
            intent.putExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, restaurantId);
            intent.putExtra("launchReferrer", deeplink);
            intent.putExtra("is_seo_flow", true);
            return intent;
        }
        Intent intent2 = new Intent(this.application, (Class<?>) ComposeHostActivity.class);
        intent2.putExtra("compose_menu_launch_for_result", true);
        Bundle bundle = new Bundle();
        Uri uri = Uri.parse(deeplink);
        uri.getClass();
        kc.s(bundle, new MenuRoute(restaurantId, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, deeplink, null, null, null, false, null, false, null, 0, null, null, false, null, null, null, null, null, false, deeplink, resolveCartScopeForMenuDeeplink(uri), null, false, 2147483646, 66320383));
        intent2.putExtras(bundle);
        return intent2;
    }

    private final Intent intentForUnresolvedSeoCity(List<String> pathSegments, String restaurantId, String link, Intent menuDestination) {
        if (!this.cityAddressMatcher.c()) {
            return null;
        }
        this.cityAddressMatcher.getClass();
        String strA = in.swiggy.android.deeplinks.utils.a.a(pathSegments);
        if (strA.length() == 0 || this.cityAddressMatcher.b(strA) || this.cityAddressMatcher.d(strA) != null) {
            return null;
        }
        return createCoordinatorIntent(strA, restaurantId, link, menuDestination);
    }

    private final boolean isMenuComposeMigrationEnabled() {
        return com.facebook.appevents.j.O(((IFeatureFlags) this.featureFlags.get()).getValue("enable_menu_compose_migration"), true);
    }

    private final String resolveCartScopeForMenuDeeplink(Uri uri) {
        Object next;
        Iterator it = kotlin.sequences.s.l(kotlin.sequences.s.g(kotlin.collections.x.r(new String[]{uri.getQueryParameter("extra_mro_cart_scope"), uri.getQueryParameter("scope")})), new AnonymousClass1(MroCartScope.INSTANCE)).iterator();
        do {
            androidx.core.view.f0 f0Var = (androidx.core.view.f0) it;
            if (!f0Var.hasNext()) {
                next = null;
                break;
            }
            next = f0Var.next();
        } while (MroCartScope.INSTANCE.fromScopeValue((String) next) == null);
        return (String) next;
    }

    @NotNull
    public final String extractRestaurantId(String inputString) {
        String name;
        String value;
        if (inputString != null && StringsKt.K(inputString, "?", false)) {
            inputString = StringsKt.m0(inputString, "?", inputString);
        } else if (inputString == null) {
            inputString = "";
        }
        try {
            kotlin.text.n nVarB = new Regex("\\d+$").b(inputString);
            return (nVarB == null || (value = nVarB.getValue()) == null) ? "" : value;
        } catch (Exception e2) {
            if (CityRestLinkProcessor.class.isAnonymousClass()) {
                name = CityRestLinkProcessor.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "CityRestLinkProcessor";
            }
            in.swiggy.android.commons.utils.w.l(name, e2);
            return "";
        }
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
        String strExtractRestaurantId = extractRestaurantId(dataString);
        if (strExtractRestaurantId.length() == 0) {
            Intent intent2 = new Intent(this.application, (Class<?>) HomeActivity.class);
            intent2.setData(Uri.parse("swiggy://home"));
            intent2.putExtra("landingActivity", "home");
            return intent2;
        }
        Intent intentCreateMenuDestination = createMenuDestination(strExtractRestaurantId, dataString);
        Intent intentIntentForUnresolvedSeoCity = intentForUnresolvedSeoCity(arrayListL, strExtractRestaurantId, dataString, intentCreateMenuDestination);
        if (intentIntentForUnresolvedSeoCity != null) {
            in.swiggy.android.menucommons.instrumentation.b.b(intentIntentForUnresolvedSeoCity);
            return intentIntentForUnresolvedSeoCity;
        }
        in.swiggy.android.menucommons.instrumentation.b.b(intentCreateMenuDestination);
        return intentCreateMenuDestination;
    }
}

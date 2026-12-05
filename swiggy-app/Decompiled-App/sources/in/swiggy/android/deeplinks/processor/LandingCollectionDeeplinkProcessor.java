package in.swiggy.android.deeplinks.processor;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.deeplinkactivity.CollectionComposeKillSwitchReason;
import in.swiggy.android.deeplinks.resolver.interfaces.ILandingCollectionDeeplinkResolver;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ^2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001_BG\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0001\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\"\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0 2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u00122\u0006\u0010(\u001a\u00020!2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u0004\u0018\u00010\u0017*\u00020)2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u0004\u0018\u00010\u0017*\u00020\u0015H\u0002¢\u0006\u0004\b/\u0010'J\u0017\u00100\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b0\u0010%J\u0019\u00100\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001aH\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u001aH\u0002¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u001aH\u0002¢\u0006\u0004\b5\u00103J\u0011\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b7\u00108J#\u0010:\u001a\f\u0012\u0006\b\u0001\u0012\u00020!\u0018\u00010 2\b\u00109\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b:\u0010;J!\u0010:\u001a\f\u0012\u0006\b\u0001\u0012\u00020!\u0018\u00010 2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b:\u0010<J)\u0010>\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0010\u0010=\u001a\f\u0012\u0006\b\u0001\u0012\u00020!\u0018\u00010 H\u0002¢\u0006\u0004\b>\u0010?J)\u0010@\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0010\u0010=\u001a\f\u0012\u0006\b\u0001\u0012\u00020!\u0018\u00010 H\u0002¢\u0006\u0004\b@\u0010?J\u001d\u0010B\u001a\u0004\u0018\u00010\u0017*\u00020\u00152\u0006\u0010A\u001a\u00020\u0017H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020)2\u0006\u0010L\u001a\u00020)H\u0016¢\u0006\u0004\bM\u0010NR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010OR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010SR\"\u0010T\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u00103\"\u0004\bW\u0010XR\u0017\u0010Z\u001a\u00020Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lin/swiggy/android/deeplinks/processor/LandingCollectionDeeplinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ILandingCollectionDeeplinkResolver;", "Lin/swiggy/android/deeplink/f;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "landingCollectionDeeplinkResolver", "Ldagger/a;", "Lin/swiggy/android/apputils/c0;", "swiggyDataSourceHandler", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Lin/swiggy/android/deeplinkactivity/d;", "killSwitchEvaluator", "Lin/swiggy/android/commoninterfaces/d;", "buildConfigDataProvider", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ILandingCollectionDeeplinkResolver;Ldagger/a;Ldagger/a;Lin/swiggy/android/deeplinkactivity/d;Lin/swiggy/android/commoninterfaces/d;)V", "", "logComposePageLoadStart", "()V", "Landroid/net/Uri;", "uri", "", "deeplink", "source", "", "launchedFromDeeplinkActivity", "Lin/swiggy/android/compose/screen/host/LandingCollectionRoute;", "createLandingCollectionRoute", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Z)Lin/swiggy/android/compose/screen/host/LandingCollectionRoute;", "id", "Ljava/lang/Class;", "Landroid/app/Activity;", "landingCollectionTarget", "(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/Class;", "isNoHistoryRoute", "(Landroid/net/Uri;)Z", "collectionTheme", "(Landroid/net/Uri;)Ljava/lang/String;", "activity", "Landroid/content/Intent;", "childIntent", "launchActivityForResult", "(Landroid/app/Activity;Landroid/content/Intent;)V", "resolveCartScopeForCollectionDeeplink", "(Landroid/content/Intent;Landroid/net/Uri;)Ljava/lang/String;", "resolveCartScopeForRoute", "isLandingComposeMigrationEnabled", "(Ljava/lang/String;)Z", "isLandingComposeKillSwitchFired", "()Z", "isFoodComposeMigrationM1Enabled", "isLandingComposeMigrationXpEnabled", "Lin/swiggy/android/deeplinks/processor/u;", "getLandingComposeMigrationConfig", "()Lin/swiggy/android/deeplinks/processor/u;", "dataString", "forcedCollectionComparisonTarget", "(Ljava/lang/String;)Ljava/lang/Class;", "(Landroid/net/Uri;)Ljava/lang/Class;", "forcedTarget", "collectionComparisonChromeVisible", "(Landroid/net/Uri;Ljava/lang/Class;)Z", "isCollectionComparisonLaunch", PayU3DS2Constants.KEY, "query", "(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;", "Landroidx/appcompat/app/AppCompatActivity;", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "Lin/swiggy/android/deeplink/g;", "request", "Lin/swiggy/android/deeplink/e;", "getInPlaceDeepLinkRoute", "(Lin/swiggy/android/deeplink/g;)Lin/swiggy/android/deeplink/e;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", "Lin/swiggy/android/deeplinkactivity/d;", "Lin/swiggy/android/commoninterfaces/d;", "fromCart", "Z", "getFromCart", "setFromCart", "(Z)V", "Lkotlinx/serialization/json/b;", "json", "Lkotlinx/serialization/json/b;", "getJson", "()Lkotlinx/serialization/json/b;", "Companion", "in/swiggy/android/deeplinks/processor/r", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LandingCollectionDeeplinkProcessor extends BaseLinkProcessor<ILandingCollectionDeeplinkResolver> implements in.swiggy.android.deeplink.f {
    public static final int $stable = 8;

    @NotNull
    public static final String COLLECTION_COMPARISON_FIXTURE_FILE = "collectionComparisonFixtureFile";

    @NotNull
    public static final String COLLECTION_COMPARISON_FIXTURE_ID = "collectionComparisonFixtureId";

    @NotNull
    public static final r Companion = new r();

    @NotNull
    private static final String QUERY_PARAM_SCOPE = "scope";

    @NotNull
    private final in.swiggy.android.commoninterfaces.d buildConfigDataProvider;

    @NotNull
    private final dagger.a featureFlags;
    private boolean fromCart;

    @NotNull
    private final kotlinx.serialization.json.b json;

    @NotNull
    private final in.swiggy.android.deeplinkactivity.d killSwitchEvaluator;

    @NotNull
    private final dagger.a swiggyDataSourceHandler;

    /* JADX INFO: renamed from: in.swiggy.android.deeplinks.processor.LandingCollectionDeeplinkProcessor$resolveCartScopeForCollectionDeeplink$1, reason: invalid class name */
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

    /* JADX INFO: renamed from: in.swiggy.android.deeplinks.processor.LandingCollectionDeeplinkProcessor$resolveCartScopeForRoute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class C02311 extends FunctionReferenceImpl implements Function1<String, String> {
        public C02311(MroCartScope.Companion companion) {
            super(1, companion, MroCartScope.Companion.class, "normalizeScopeValue", "normalizeScopeValue(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((MroCartScope.Companion) this.receiver).normalizeScopeValue((String) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionDeeplinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ILandingCollectionDeeplinkResolver iLandingCollectionDeeplinkResolver, @NotNull dagger.a aVar, @NotNull dagger.a aVar2, @NotNull in.swiggy.android.deeplinkactivity.d dVar, @NotNull in.swiggy.android.commoninterfaces.d dVar2) {
        super(swiggyApplication, iLandingCollectionDeeplinkResolver);
        swiggyApplication.getClass();
        iLandingCollectionDeeplinkResolver.getClass();
        aVar.getClass();
        aVar2.getClass();
        dVar.getClass();
        dVar2.getClass();
        this.swiggyDataSourceHandler = aVar;
        this.featureFlags = aVar2;
        this.killSwitchEvaluator = dVar;
        this.buildConfigDataProvider = dVar2;
        this.json = kotlinx.serialization.json.s.a(new in.swiggy.android.analytics.newrelic.h(11));
    }

    private final boolean collectionComparisonChromeVisible(Uri uri, Class<? extends Activity> forcedTarget) {
        if (!isCollectionComparisonLaunch(uri, forcedTarget)) {
            return true;
        }
        String queryParameter = uri.getQueryParameter("collectionComparisonChrome");
        boolean z = false;
        if (queryParameter != null && queryParameter.equalsIgnoreCase(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            z = true;
        }
        return !z;
    }

    private final String collectionTheme(Uri uri) {
        if (com.facebook.appevents.j.O(((IFeatureFlags) this.featureFlags.get()).getValue("enable_dark_theme_for_collection"), true)) {
            return query(uri, CollectionLinkProcessor.THEME);
        }
        return null;
    }

    private final LandingCollectionRoute createLandingCollectionRoute(Uri uri, String deeplink, String source, boolean launchedFromDeeplinkActivity) {
        Class<? extends Activity> clsForcedCollectionComparisonTarget = forcedCollectionComparisonTarget(uri);
        String strQuery = query(uri, "show_location");
        String queryParameter = uri.getQueryParameter("page_type");
        String strQuery2 = query(uri, "header_title");
        String strQuery3 = query(uri, "source_page");
        if (strQuery3 == null) {
            strQuery3 = source;
        }
        String strQuery4 = query(uri, "id");
        String strQuery5 = query(uri, "collection_id");
        String strCollectionTheme = collectionTheme(uri);
        String queryParameter2 = uri.getQueryParameter("source_widget_type");
        String queryParameter3 = uri.getQueryParameter("source_banner_id");
        String queryParameter4 = uri.getQueryParameter("showAsRootController");
        boolean zEqualsIgnoreCase = queryParameter4 != null ? queryParameter4.equalsIgnoreCase("true") : false;
        String queryParameter5 = uri.getQueryParameter("post_payment_redirection_link");
        String queryParameter6 = uri.getQueryParameter("half_card_open");
        String queryParameter7 = uri.getQueryParameter("type");
        String strQuery6 = query(uri, "tags");
        String strQuery7 = query(uri, CollectionLinkProcessor.QUERY_PARAM_REST_ID);
        String strQuery8 = query(uri, "menu_item_id");
        String strQuery9 = query(uri, "menu_scroll_identifier_id");
        String queryParameter8 = uri.getQueryParameter("delivery_date");
        String queryParameter9 = uri.getQueryParameter("bg_color");
        String queryParameter10 = uri.getQueryParameter("bl_id");
        String queryParameter11 = uri.getQueryParameter("aan");
        String strQuery10 = query(uri, "category");
        boolean zCollectionComparisonChromeVisible = collectionComparisonChromeVisible(uri, clsForcedCollectionComparisonTarget);
        String queryParameter12 = uri.getQueryParameter("disableScreenshot");
        boolean zEqualsIgnoreCase2 = queryParameter12 != null ? queryParameter12.equalsIgnoreCase("true") : false;
        String strQuery11 = query(uri, "flow");
        String strQuery12 = query(uri, "start_time");
        Long lS0 = strQuery12 != null ? StringsKt.s0(10, strQuery12) : null;
        String strQuery13 = query(uri, "end_time");
        Long lS1 = strQuery13 != null ? StringsKt.s0(10, strQuery13) : null;
        String strQuery14 = query(uri, "offset_time");
        return new LandingCollectionRoute(strQuery, queryParameter, strQuery2, strQuery3, strQuery4, strQuery5, false, false, false, null, strCollectionTheme, launchedFromDeeplinkActivity, deeplink, queryParameter2, queryParameter3, zEqualsIgnoreCase, queryParameter5, queryParameter6, queryParameter7, strQuery6, strQuery7, strQuery8, strQuery9, queryParameter8, queryParameter9, queryParameter10, queryParameter11, strQuery10, zCollectionComparisonChromeVisible, deeplink, zEqualsIgnoreCase2, strQuery11, lS0, lS1, strQuery14 != null ? StringsKt.s0(10, strQuery14) : null, resolveCartScopeForRoute(uri), 1856);
    }

    private final Class<? extends Activity> forcedCollectionComparisonTarget(String dataString) {
        Object failure;
        if (dataString == null) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Uri.parse(dataString);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        if (uri != null) {
            return forcedCollectionComparisonTarget(uri);
        }
        return null;
    }

    private final u getLandingComposeMigrationConfig() {
        Object failure;
        String value = ((IFeatureFlags) this.featureFlags.get()).getValue("landing_compose_migration_config");
        if (value == null) {
            value = "{\"enabled\": true,\"collectionIds\": [\"SWIGGY_ONE_NEVER\",\"SWIGGY_ONE_ACTIVE\",\"SWIGGY_ONE_LITE_ACTIVE\",\"SWIGGY_ONE_EXPIRED\",\"SWIGGY_ONE_LITE_EXPIRED\",\"SWIGGY_ONE_LITE_NEVER\",\"MEMBERSHIP_PRIVILEGE_DETAILS_ALL_OFFERS\"]}";
        }
        try {
            kotlin.k kVar = Result.b;
            kotlinx.serialization.json.b bVar = this.json;
            bVar.getClass();
            failure = (u) bVar.b(value, u.Companion.serializer());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        return (u) failure;
    }

    private final boolean isCollectionComparisonLaunch(Uri uri, Class<? extends Activity> forcedTarget) {
        if (forcedTarget != null) {
            return true;
        }
        this.buildConfigDataProvider.getClass();
        this.buildConfigDataProvider.getClass();
        return false;
    }

    private final boolean isFoodComposeMigrationM1Enabled() {
        return com.facebook.appevents.j.O(((IFeatureFlags) this.featureFlags.get()).getValue("food_compose_migration_m1"), false);
    }

    private final boolean isLandingComposeKillSwitchFired() {
        CollectionComposeKillSwitchReason collectionComposeKillSwitchReason;
        in.swiggy.android.deeplinkactivity.d dVar = this.killSwitchEvaluator;
        dVar.getClass();
        in.swiggy.android.deeplinkactivity.b bVar = in.swiggy.android.deeplinkactivity.c.Companion;
        String value = ((IFeatureFlags) dVar.f41422a.get()).getValue("collection_compose_kill_switch");
        bVar.getClass();
        in.swiggy.android.deeplinkactivity.c cVarA = in.swiggy.android.deeplinkactivity.b.a(value);
        if (cVarA.b()) {
            collectionComposeKillSwitchReason = CollectionComposeKillSwitchReason.ALL;
        } else {
            collectionComposeKillSwitchReason = cVarA.c() ? CollectionComposeKillSwitchReason.LANDING : null;
        }
        return collectionComposeKillSwitchReason == null;
    }

    private final boolean isLandingComposeMigrationEnabled(String id) {
        u landingComposeMigrationConfig;
        if (isFoodComposeMigrationM1Enabled() && isLandingComposeKillSwitchFired()) {
            return true;
        }
        return id != null && !StringsKt.T(id) && isLandingComposeMigrationXpEnabled() && (landingComposeMigrationConfig = getLandingComposeMigrationConfig()) != null && landingComposeMigrationConfig.b() && landingComposeMigrationConfig.a().contains(id);
    }

    private final boolean isLandingComposeMigrationXpEnabled() {
        return com.facebook.appevents.j.O(((IFeatureFlags) this.featureFlags.get()).getValue("enable_landing_compose_migration"), false);
    }

    private final boolean isNoHistoryRoute(Uri uri) {
        return kotlin.text.x.q(uri.getQueryParameter("flag_no_history"), "true", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(kotlinx.serialization.json.g gVar) {
        gVar.getClass();
        gVar.f88615c = true;
        return Unit.f87273a;
    }

    private final Class<? extends Activity> landingCollectionTarget(Uri uri, String id) {
        Class<? extends Activity> cls;
        Class<? extends Activity> clsForcedCollectionComparisonTarget = forcedCollectionComparisonTarget(uri);
        if (clsForcedCollectionComparisonTarget == null) {
            cls = isLandingComposeMigrationEnabled(id) ? ComposeHostActivity.class : CollectionActivity.class;
        } else {
            cls = clsForcedCollectionComparisonTarget;
        }
        return (((in.swiggy.android.apputils.c0) this.swiggyDataSourceHandler.get()).f() || clsForcedCollectionComparisonTarget != null) ? cls : LandingCollectionListingActivity.class;
    }

    private final void launchActivityForResult(Activity activity, Intent childIntent) {
        activity.startActivityForResult(childIntent, 297);
    }

    private final void logComposePageLoadStart() {
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("", "compose-collection");
    }

    private final String query(Uri uri, String str) {
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter != null) {
            return StringsKt.u0(queryParameter).toString();
        }
        return null;
    }

    private final String resolveCartScopeForCollectionDeeplink(Intent intent, Uri uri) {
        Object next;
        Iterator it = kotlin.sequences.s.l(kotlin.sequences.s.g(kotlin.collections.x.r(new String[]{intent.getStringExtra("extra_mro_cart_scope"), uri.getQueryParameter("extra_mro_cart_scope"), uri.getQueryParameter("scope")})), new AnonymousClass1(MroCartScope.INSTANCE)).iterator();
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

    private final String resolveCartScopeForRoute(Uri uri) {
        Object next;
        Iterator it = kotlin.sequences.s.l(kotlin.sequences.s.g(kotlin.collections.x.r(new String[]{uri.getQueryParameter("extra_mro_cart_scope"), uri.getQueryParameter("scope")})), new C02311(MroCartScope.INSTANCE)).iterator();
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
    public final dagger.a getFeatureFlags() {
        return this.featureFlags;
    }

    public final boolean getFromCart() {
        return this.fromCart;
    }

    @Override // in.swiggy.android.deeplink.f
    public in.swiggy.android.deeplink.e getInPlaceDeepLinkRoute(@NotNull in.swiggy.android.deeplink.g request) {
        Object failure;
        request.getClass();
        try {
            kotlin.k kVar = Result.b;
            failure = Uri.parse(request.a());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        if (uri == null || isNoHistoryRoute(uri)) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("id");
        if (!Intrinsics.e(landingCollectionTarget(uri, queryParameter != null ? StringsKt.u0(queryParameter).toString() : null), ComposeHostActivity.class)) {
            return null;
        }
        logComposePageLoadStart();
        return createLandingCollectionRoute(uri, request.a(), request.b(), false);
    }

    @NotNull
    public final kotlinx.serialization.json.b getJson() {
        return this.json;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        Class<? extends Activity> cls;
        String string;
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        String queryParameter = uri.getQueryParameter("id");
        String string2 = queryParameter != null ? StringsKt.u0(queryParameter).toString() : null;
        Bundle bundle = new Bundle();
        boolean zIsLandingComposeMigrationEnabled = isLandingComposeMigrationEnabled(string2);
        Class<? extends Activity> clsForcedCollectionComparisonTarget = forcedCollectionComparisonTarget(uri);
        if (clsForcedCollectionComparisonTarget == null) {
            cls = zIsLandingComposeMigrationEnabled ? ComposeHostActivity.class : CollectionActivity.class;
        } else {
            cls = clsForcedCollectionComparisonTarget;
        }
        bundle.putString("landingActivity", "fusion-landing");
        String queryParameter2 = uri.getQueryParameter("show_location");
        bundle.putString("show_location", queryParameter2 != null ? StringsKt.u0(queryParameter2).toString() : null);
        bundle.putString("page_type", uri.getQueryParameter("page_type"));
        String queryParameter3 = uri.getQueryParameter("header_title");
        bundle.putString("header_title", queryParameter3 != null ? StringsKt.u0(queryParameter3).toString() : null);
        String queryParameter4 = uri.getQueryParameter("source_page");
        bundle.putString("source_page", queryParameter4 != null ? StringsKt.u0(queryParameter4).toString() : null);
        bundle.putString("id", string2);
        String queryParameter5 = uri.getQueryParameter("collection_id");
        bundle.putString("collection_id", queryParameter5 != null ? StringsKt.u0(queryParameter5).toString() : null);
        bundle.putBoolean("launched_from_deeplink_activity", intent.getBooleanExtra("launched_from_deeplink_activity", false));
        bundle.putString("launchReferrer", intent.getDataString());
        bundle.putString("source_widget_type", uri.getQueryParameter("source_widget_type"));
        bundle.putString("source_banner_id", uri.getQueryParameter("source_banner_id"));
        bundle.putBoolean("IS_LAUNCHED_FROM_HOME", false);
        String queryParameter6 = uri.getQueryParameter("showAsRootController");
        bundle.putBoolean("showAsRootController", queryParameter6 != null ? queryParameter6.equalsIgnoreCase("true") : false);
        bundle.putString("redirectionLink", uri.getQueryParameter("post_payment_redirection_link"));
        bundle.putString("IS_HALF_CARD_OPEN", uri.getQueryParameter("half_card_open"));
        bundle.putString("type", uri.getQueryParameter("type"));
        String queryParameter7 = uri.getQueryParameter("tags");
        bundle.putString("landing_deeplink_tags", queryParameter7 != null ? StringsKt.u0(queryParameter7).toString() : null);
        String queryParameter8 = uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
        bundle.putString(CollectionLinkProcessor.QUERY_PARAM_REST_ID, queryParameter8 != null ? StringsKt.u0(queryParameter8).toString() : null);
        String queryParameter9 = uri.getQueryParameter("menu_item_id");
        bundle.putString("menu_item_id", queryParameter9 != null ? StringsKt.u0(queryParameter9).toString() : null);
        String queryParameter10 = uri.getQueryParameter("menu_scroll_identifier_id");
        bundle.putString("menu_scroll_identifier_id", queryParameter10 != null ? StringsKt.u0(queryParameter10).toString() : null);
        bundle.putString("delivery_date", uri.getQueryParameter("delivery_date"));
        bundle.putString("bg_color", uri.getQueryParameter("bg_color"));
        bundle.putString("bl_id", uri.getQueryParameter("bl_id"));
        String queryParameter11 = uri.getQueryParameter("businessLineId");
        bundle.putString("businessLineId", queryParameter11 != null ? StringsKt.u0(queryParameter11).toString() : null);
        bundle.putString("aan", uri.getQueryParameter("aan"));
        bundle.putBoolean("collectionComparisonChrome", collectionComparisonChromeVisible(uri, clsForcedCollectionComparisonTarget));
        bundle.putString("deeplink", intent.getDataString());
        String strResolveCartScopeForCollectionDeeplink = resolveCartScopeForCollectionDeeplink(intent, uri);
        if (strResolveCartScopeForCollectionDeeplink != null) {
            bundle.putString("extra_mro_cart_scope", strResolveCartScopeForCollectionDeeplink);
        }
        String queryParameter12 = uri.getQueryParameter("fromCart");
        this.fromCart = (queryParameter12 == null || (string = StringsKt.u0(queryParameter12).toString()) == null) ? false : string.equals("true");
        String queryParameter13 = uri.getQueryParameter("disableScreenshot");
        bundle.putBoolean("disableScreenshot", queryParameter13 != null ? queryParameter13.equalsIgnoreCase("true") : false);
        boolean zF = ((in.swiggy.android.apputils.c0) this.swiggyDataSourceHandler.get()).f();
        if (zF || clsForcedCollectionComparisonTarget != null) {
            bundle.putBoolean("is_landing_page", true);
        }
        if (!zF && clsForcedCollectionComparisonTarget == null) {
            cls = LandingCollectionListingActivity.class;
        }
        if (cls.equals(ComposeHostActivity.class)) {
            logComposePageLoadStart();
            String dataString = intent.getDataString();
            if (dataString == null) {
                dataString = "";
            }
            kc.s(bundle, createLandingCollectionRoute(uri, dataString, null, intent.getBooleanExtra("launched_from_deeplink_activity", false)));
        }
        Intent intent2 = new Intent(getMApp(), cls);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(bundle);
        if (intent.getBooleanExtra("refreshLandingPage", false)) {
            intent2.setFlags(intent.getFlags());
        }
        if (kotlin.text.x.q(Uri.parse(intent.getDataString()).getQueryParameter("flag_no_history"), "true", true)) {
            intent2.addFlags(1073741824);
        }
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        Object failure;
        childIntent.getClass();
        activity.getClass();
        if (activity instanceof DeepLinkActivity) {
            Class<? extends Activity> clsForcedCollectionComparisonTarget = forcedCollectionComparisonTarget(childIntent.getDataString());
            if (clsForcedCollectionComparisonTarget == null) {
                if (((in.swiggy.android.apputils.c0) this.swiggyDataSourceHandler.get()).f()) {
                    String dataString = childIntent.getDataString();
                    Uri uri = null;
                    if (dataString != null) {
                        try {
                            kotlin.k kVar = Result.b;
                            failure = Uri.parse(dataString);
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        uri = (Uri) (failure instanceof Result.Failure ? null : failure);
                    }
                    clsForcedCollectionComparisonTarget = (uri == null || !isLandingComposeMigrationEnabled(uri)) ? CollectionActivity.class : ComposeHostActivity.class;
                } else {
                    clsForcedCollectionComparisonTarget = LandingCollectionListingActivity.class;
                }
            }
            childIntent.setComponent(new ComponentName(getMApp(), clsForcedCollectionComparisonTarget));
        } else if (this.fromCart && (activity instanceof MvvmSwiggyBaseActivity)) {
            launchActivityForResult(activity, childIntent);
            return;
        }
        super.renderTarget(childIntent, activity);
    }

    public final void setFromCart(boolean z) {
        this.fromCart = z;
    }

    private final Class<? extends Activity> forcedCollectionComparisonTarget(Uri uri) {
        this.buildConfigDataProvider.getClass();
        this.buildConfigDataProvider.getClass();
        return null;
    }

    private final boolean isLandingComposeMigrationEnabled(Uri uri) {
        String queryParameter = uri.getQueryParameter("id");
        return isLandingComposeMigrationEnabled(queryParameter != null ? StringsKt.u0(queryParameter).toString() : null);
    }
}

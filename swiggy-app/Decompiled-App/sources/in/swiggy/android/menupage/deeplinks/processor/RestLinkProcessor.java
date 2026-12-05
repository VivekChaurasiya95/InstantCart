package in.swiggy.android.menupage.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.view.f0;
import com.facebook.appevents.f;
import com.facebook.appevents.j;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.deeplink.interfaces.d;
import in.swiggy.android.deeplinkactivity.MenuComposeKillSwitchReason;
import in.swiggy.android.deeplinkactivity.i;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.deeplinks.resolver.interfaces.IRestLinkResolver;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001>Bc\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\r0\u0010\u0012\u000e\b\u0001\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\r¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u00172\f\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0017H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0017H\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u0004\u0018\u00010&*\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0017H\u0002¢\u0006\u0004\b+\u0010*J\u0017\u0010-\u001a\u00020&2\u0006\u0010,\u001a\u00020&H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u0002002\u0006\u0010/\u001a\u00020&2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u0002002\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b4\u00105R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b7\u00108R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00109R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010:R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010;R \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010<R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010;¨\u0006?"}, d2 = {"Lin/swiggy/android/menupage/deeplinks/processor/RestLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/menupage/deeplinks/resolver/interfaces/IRestLinkResolver;", "Lin/swiggy/android/deeplink/interfaces/d;", "Landroid/app/Application;", "mApp", "restLinkResolver", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Lin/swiggy/android/commoninterfaces/a;", "kClassProvider", "Lin/swiggy/android/deeplinkactivity/i;", "killSwitchEvaluator", "Ldagger/a;", "Lin/swiggy/android/menupage/d;", "menuLaunchService", "Ljava/util/Optional;", "Lin/swiggy/android/compose/screen/host/prefetch/b;", "menuListingPrefetcher", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Landroid/app/Application;Lin/swiggy/android/menupage/deeplinks/resolver/interfaces/IRestLinkResolver;Lin/swiggy/android/repositories/interfaces/a;Lin/swiggy/android/commoninterfaces/a;Lin/swiggy/android/deeplinkactivity/i;Ldagger/a;Ljava/util/Optional;Ldagger/a;)V", "Ljava/lang/Class;", "forcedTarget", "", "composeBlocked", "menuTarget", "(Ljava/lang/Class;Z)Ljava/lang/Class;", "Landroid/net/Uri;", "uri", "forcedMenuTarget", "(Landroid/net/Uri;)Ljava/lang/Class;", "menuComparisonChromeVisible", "(Landroid/net/Uri;Ljava/lang/Class;)Z", "isMenuComparisonLaunch", "isMenuComposeMigrationEnabled", "()Z", "", "resolveCartScopeForMenuDeeplink", "(Landroid/net/Uri;)Ljava/lang/String;", "menuActivityClass", "()Ljava/lang/Class;", "composeHostActivityClass", "path", "getRestId", "(Ljava/lang/String;)Ljava/lang/String;", "source", "Landroid/content/Intent;", "intent", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/repositories/interfaces/a;", "getUser", "()Lin/swiggy/android/repositories/interfaces/a;", "Lin/swiggy/android/commoninterfaces/a;", "Lin/swiggy/android/deeplinkactivity/i;", "Ldagger/a;", "Ljava/util/Optional;", "Companion", "in/swiggy/android/menupage/deeplinks/processor/c", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestLinkProcessor extends BaseLinkProcessor<IRestLinkResolver> implements d {
    public static final int $stable = 8;

    @NotNull
    private static final c Companion = new c();

    @Deprecated
    public static final long MENU_COMPARISON_MAX_FIXTURE_DELAY_MS = 30000;

    @NotNull
    private static final String MENU_KILL_SWITCH_LOG_TAG = "MenuComposeKillSwitch";

    @NotNull
    private static final String QUERY_PARAM_SCOPE = "scope";

    @NotNull
    private final dagger.a featureFlags;

    @NotNull
    private final in.swiggy.android.commoninterfaces.a kClassProvider;

    @NotNull
    private final i killSwitchEvaluator;

    @NotNull
    private final dagger.a menuLaunchService;

    @NotNull
    private final Optional<dagger.a> menuListingPrefetcher;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.a user;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.deeplinks.processor.RestLinkProcessor$resolveCartScopeForMenuDeeplink$1, reason: invalid class name */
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
    public RestLinkProcessor(@NotNull Application application, @NotNull IRestLinkResolver iRestLinkResolver, @NotNull in.swiggy.android.repositories.interfaces.a aVar, @NotNull in.swiggy.android.commoninterfaces.a aVar2, @NotNull i iVar, @NotNull dagger.a aVar3, @NotNull Optional<dagger.a> optional, @NotNull dagger.a aVar4) {
        super(application, iRestLinkResolver);
        application.getClass();
        iRestLinkResolver.getClass();
        aVar.getClass();
        aVar2.getClass();
        iVar.getClass();
        aVar3.getClass();
        optional.getClass();
        aVar4.getClass();
        this.user = aVar;
        this.kClassProvider = aVar2;
        this.killSwitchEvaluator = iVar;
        this.menuLaunchService = aVar3;
        this.menuListingPrefetcher = optional;
        this.featureFlags = aVar4;
    }

    private final Class<?> composeHostActivityClass() {
        this.kClassProvider.getClass();
        return ComposeHostActivity.class;
    }

    private final Class<?> forcedMenuTarget(Uri uri) {
        String lowerCase;
        String string;
        String queryParameter = uri.getQueryParameter("menuRenderMode");
        if (queryParameter == null || (string = StringsKt.u0(queryParameter).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (Intrinsics.e(lowerCase, "view")) {
            return menuActivityClass();
        }
        if (!Intrinsics.e(lowerCase, "compose")) {
            return null;
        }
        Class<?> clsComposeHostActivityClass = composeHostActivityClass();
        return clsComposeHostActivityClass == null ? menuActivityClass() : clsComposeHostActivityClass;
    }

    private final String getRestId(String path) {
        String string = StringsKt.u0(path).toString();
        int iU = StringsKt.U(6, string, "-") + 1;
        return iU >= 0 ? string.substring(iU) : "";
    }

    private final boolean isMenuComparisonLaunch(Uri uri, Class<?> forcedTarget) {
        if (forcedTarget != null) {
            return true;
        }
        String queryParameter = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE);
        if (queryParameter != null && !StringsKt.T(queryParameter)) {
            return true;
        }
        String queryParameter2 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE);
        if (queryParameter2 != null && !StringsKt.T(queryParameter2)) {
            return true;
        }
        String queryParameter3 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID);
        return (queryParameter3 == null || StringsKt.T(queryParameter3)) ? false : true;
    }

    private final boolean isMenuComposeMigrationEnabled() {
        return j.O(((IFeatureFlags) this.featureFlags.get()).getValue("enable_menu_compose_migration"), true);
    }

    private final Class<?> menuActivityClass() {
        this.kClassProvider.getClass();
        return MenuV2Activity.class;
    }

    private final boolean menuComparisonChromeVisible(Uri uri, Class<?> forcedTarget) {
        if (!isMenuComparisonLaunch(uri, forcedTarget)) {
            return true;
        }
        String queryParameter = uri.getQueryParameter("menuComparisonChrome");
        boolean z = false;
        if (queryParameter != null && queryParameter.equalsIgnoreCase(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            z = true;
        }
        return !z;
    }

    private final Class<?> menuTarget(Class<?> forcedTarget, boolean composeBlocked) {
        if (composeBlocked) {
            return menuActivityClass();
        }
        if (forcedTarget != null) {
            return forcedTarget;
        }
        if (!isMenuComposeMigrationEnabled()) {
            return menuActivityClass();
        }
        Class<?> clsComposeHostActivityClass = composeHostActivityClass();
        return clsComposeHostActivityClass == null ? menuActivityClass() : clsComposeHostActivityClass;
    }

    private final String resolveCartScopeForMenuDeeplink(Uri uri) {
        Object next;
        Iterator it = s.l(s.g(x.r(new String[]{uri.getQueryParameter("extra_mro_cart_scope"), uri.getQueryParameter("scope")})), new AnonymousClass1(MroCartScope.INSTANCE)).iterator();
        do {
            f0 f0Var = (f0) it;
            if (!f0Var.hasNext()) {
                next = null;
                break;
            }
            next = f0Var.next();
        } while (MroCartScope.INSTANCE.fromScopeValue((String) next) == null);
        return (String) next;
    }

    @NotNull
    public final in.swiggy.android.repositories.interfaces.a getUser() {
        return this.user;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x038f  */
    /* JADX WARN: Code duplicated, block: B:106:0x039f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:33:0x0102  */
    /* JADX WARN: Code duplicated, block: B:36:0x0158  */
    /* JADX WARN: Code duplicated, block: B:37:0x015f  */
    /* JADX WARN: Code duplicated, block: B:40:0x018c  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:46:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:50:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:53:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0292  */
    /* JADX WARN: Code duplicated, block: B:58:0x029b  */
    /* JADX WARN: Code duplicated, block: B:61:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x0302  */
    /* JADX WARN: Code duplicated, block: B:89:0x0309  */
    /* JADX WARN: Code duplicated, block: B:93:0x0368  */
    /* JADX WARN: Code duplicated, block: B:95:0x036b  */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x018c, please report this as an issue */
    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String str;
        String string;
        String restId;
        String queryParameter;
        boolean z;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        boolean booleanQueryParameter;
        String queryParameter9;
        String queryParameter10;
        String queryParameter11;
        Integer intOrNull;
        MenuComposeKillSwitchReason menuComposeKillSwitchReasonA;
        boolean z2;
        Class<?> clsMenuTarget;
        boolean zMenuComparisonChromeVisible;
        String dataString;
        Bundle extras;
        String string2;
        String queryParameter12;
        String queryParameter13;
        String queryParameter14;
        String queryParameter15;
        Long lValueOf;
        boolean z3;
        String str2;
        Intent intent2;
        int iIntValue;
        RestLinkProcessor restLinkProcessor;
        String strH;
        MenuRoute menuRoute;
        int iIntValue2;
        Optional<dagger.a> optional;
        dagger.a aVar;
        in.swiggy.android.compose.screen.host.prefetch.b bVar;
        String strB;
        String str3;
        String str4;
        String str5;
        Long lS0;
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        List<String> pathSegments = uri.getPathSegments();
        String host = uri.getHost();
        Bundle bundle = new Bundle();
        if (com.bumptech.glide.d.a0(host) || !Intrinsics.e(host, "restaurants") || pathSegments.size() < 1) {
            if (pathSegments.size() >= 2) {
                String str6 = pathSegments.get(0);
                str6.getClass();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = str6.toLowerCase(locale);
                lowerCase.getClass();
                if (!StringsKt.K(lowerCase, "restaurants", false)) {
                    String str7 = pathSegments.get(0);
                    str7.getClass();
                    Locale locale2 = Locale.getDefault();
                    locale2.getClass();
                    String lowerCase2 = str7.toLowerCase(locale2);
                    lowerCase2.getClass();
                    if (StringsKt.K(lowerCase2, "menu", false)) {
                    }
                    queryParameter = uri.getQueryParameter("isSld");
                    if (queryParameter != null) {
                        z = Boolean.parseBoolean(queryParameter);
                    } else {
                        z = false;
                    }
                    queryParameter2 = uri.getQueryParameter("source");
                    queryParameter3 = uri.getQueryParameter("subSource");
                    queryParameter4 = uri.getQueryParameter("sourceRequestId");
                    String queryParameter16 = uri.getQueryParameter("restSlug");
                    queryParameter5 = uri.getQueryParameter("query");
                    queryParameter6 = uri.getQueryParameter("submitAction");
                    queryParameter7 = uri.getQueryParameter("suggestType");
                    queryParameter8 = uri.getQueryParameter(APIConstants.PAYMENT_API_META_DATA);
                    booleanQueryParameter = uri.getBooleanQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, false);
                    queryParameter9 = uri.getQueryParameter("session_ref");
                    queryParameter10 = uri.getQueryParameter("restaurant_meta_data");
                    queryParameter11 = uri.getQueryParameter("kidsCategoryFrequencyCapping");
                    if (queryParameter11 != null) {
                        intOrNull = StringsKt.toIntOrNull(queryParameter11);
                    } else {
                        intOrNull = null;
                    }
                    String queryParameter17 = uri.getQueryParameter("flow");
                    String queryParameter18 = uri.getQueryParameter("ctx");
                    Class<?> clsForcedMenuTarget = forcedMenuTarget(uri);
                    menuComposeKillSwitchReasonA = this.killSwitchEvaluator.a(queryParameter18, f.b, Intrinsics.e(queryParameter17, CTAData.TYPE_PREORDER));
                    if (menuComposeKillSwitchReasonA != null) {
                        w.e(MENU_KILL_SWITCH_LOG_TAG, "kill switch forced legacy menu: reason=" + menuComposeKillSwitchReasonA);
                    }
                    if (menuComposeKillSwitchReasonA != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    clsMenuTarget = menuTarget(clsForcedMenuTarget, z2);
                    zMenuComparisonChromeVisible = menuComparisonChromeVisible(uri, clsForcedMenuTarget);
                    dataString = intent.getDataString();
                    extras = intent.getExtras();
                    if (extras != null) {
                        string2 = extras.getString("launch_source_package", "");
                    } else {
                        string2 = null;
                    }
                    queryParameter12 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE);
                    queryParameter13 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE);
                    queryParameter14 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID);
                    queryParameter15 = uri.getQueryParameter("menuComparisonFixtureDelayMs");
                    if (queryParameter15 != null || (lS0 = StringsKt.s0(10, queryParameter15)) == null) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(r.f(lS0.longValue(), 0L, 30000L));
                    }
                    z3 = z;
                    PostableMenuRequest postableMenuRequest = new PostableMenuRequest(queryParameter16, z3, queryParameter2, queryParameter4, ((in.swiggy.android.repositories.saveablecontexts.f) this.user).G(), queryParameter5, queryParameter8, queryParameter6, queryParameter7, queryParameter3, null, null, null, null, null, null, null, null, null, 33548294);
                    str2 = queryParameter16;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    intent2 = new Intent(getMApp(), clsMenuTarget);
                    intent2.putExtra("postable_data", postableMenuRequest);
                    bundle.putString("landingActivity", "restaurants");
                    bundle.putString("launchReferrer", dataString);
                    bundle.putString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str);
                    bundle.putString("brandId", string);
                    bundle.putString("sessionRef", queryParameter9);
                    bundle.putString("source", string2);
                    bundle.putBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, booleanQueryParameter);
                    bundle.putString("restaurant_meta_data", queryParameter10);
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    bundle.putInt("kidsCategoryFrequencyCapping", iIntValue);
                    bundle.putBoolean("menuComparisonChrome", zMenuComparisonChromeVisible);
                    if (queryParameter12 != null) {
                        if (StringsKt.T(queryParameter12)) {
                            str5 = null;
                        } else {
                            str5 = queryParameter12;
                        }
                        if (str5 != null) {
                            bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE, str5);
                        }
                    }
                    if (queryParameter13 != null) {
                        if (StringsKt.T(queryParameter13)) {
                            str4 = null;
                        } else {
                            str4 = queryParameter13;
                        }
                        if (str4 != null) {
                            bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE, str4);
                        }
                    }
                    if (queryParameter14 != null) {
                        if (StringsKt.T(queryParameter14)) {
                            str3 = null;
                        } else {
                            str3 = queryParameter14;
                        }
                        if (str3 != null) {
                            bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID, str3);
                        }
                    }
                    if (lValueOf != null) {
                        bundle.putLong("menuComparisonFixtureDelayMs", lValueOf.longValue());
                    }
                    if (Intrinsics.e(clsMenuTarget, composeHostActivityClass())) {
                        restLinkProcessor = this;
                        String strG = ((in.swiggy.android.repositories.saveablecontexts.f) restLinkProcessor.user).G();
                        if (intOrNull != null) {
                            iIntValue2 = intOrNull.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        menuRoute = new MenuRoute(str, null, string, str2, z3, queryParameter2, queryParameter4, strG, queryParameter3, queryParameter5, queryParameter6, queryParameter7, queryParameter8, queryParameter9, null, null, null, null, null, null, null, null, null, null, null, null, null, null, dataString, string2, null, null, booleanQueryParameter, null, false, queryParameter10, iIntValue2, "restaurants", null, f.b, null, queryParameter12, queryParameter13, queryParameter14, lValueOf, zMenuComparisonChromeVisible, uri.toString(), restLinkProcessor.resolveCartScopeForMenuDeeplink(uri), null, false, 2147467266, 66066998);
                        str2 = str2;
                        optional = restLinkProcessor.menuListingPrefetcher;
                        if (!optional.isPresent()) {
                            optional = null;
                        }
                        if (optional != null && (aVar = optional.get()) != null && (bVar = (in.swiggy.android.compose.screen.host.prefetch.b) aVar.get()) != null && (strB = bVar.b(menuRoute)) != null) {
                            menuRoute = kc.z(menuRoute, strB);
                        }
                        kc.s(bundle, menuRoute);
                        bundle.putBoolean("compose_menu_launch_for_result", true);
                    } else {
                        restLinkProcessor = this;
                    }
                    intent2.putExtras(bundle);
                    if (!Intrinsics.e(clsMenuTarget, restLinkProcessor.composeHostActivityClass()) && ((str2 == null || str2.length() == 0) && !StringsKt.T(str) && (strH = ((in.swiggy.android.menupage.d) restLinkProcessor.menuLaunchService.get()).h(str, postableMenuRequest, null, p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(booleanQueryParameter))))) != null)) {
                        intent2.putExtra("menu_prefetch_key", strH);
                    }
                    in.swiggy.android.menucommons.instrumentation.b.a(intent2, jUptimeMillis);
                    return intent2;
                }
                String str8 = pathSegments.get(1);
                str8.getClass();
                restId = getRestId(str8);
            }
            if (pathSegments.size() >= 3) {
                String str9 = pathSegments.get(0);
                str9.getClass();
                Locale locale3 = Locale.getDefault();
                locale3.getClass();
                String lowerCase3 = str9.toLowerCase(locale3);
                lowerCase3.getClass();
                if (StringsKt.K(lowerCase3, "direct", false)) {
                    String str10 = pathSegments.get(1);
                    str10.getClass();
                    Locale locale4 = Locale.getDefault();
                    locale4.getClass();
                    String lowerCase4 = str10.toLowerCase(locale4);
                    lowerCase4.getClass();
                    if (StringsKt.K(lowerCase4, "brand", false)) {
                        String str11 = pathSegments.get(2);
                        string = str11 != null ? StringsKt.u0(str11).toString() : null;
                        str = "";
                    }
                    queryParameter = uri.getQueryParameter("isSld");
                    if (queryParameter != null) {
                        z = Boolean.parseBoolean(queryParameter);
                    } else {
                        z = false;
                    }
                    queryParameter2 = uri.getQueryParameter("source");
                    queryParameter3 = uri.getQueryParameter("subSource");
                    queryParameter4 = uri.getQueryParameter("sourceRequestId");
                    String queryParameter19 = uri.getQueryParameter("restSlug");
                    queryParameter5 = uri.getQueryParameter("query");
                    queryParameter6 = uri.getQueryParameter("submitAction");
                    queryParameter7 = uri.getQueryParameter("suggestType");
                    queryParameter8 = uri.getQueryParameter(APIConstants.PAYMENT_API_META_DATA);
                    booleanQueryParameter = uri.getBooleanQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, false);
                    queryParameter9 = uri.getQueryParameter("session_ref");
                    queryParameter10 = uri.getQueryParameter("restaurant_meta_data");
                    queryParameter11 = uri.getQueryParameter("kidsCategoryFrequencyCapping");
                    if (queryParameter11 != null) {
                        intOrNull = StringsKt.toIntOrNull(queryParameter11);
                    } else {
                        intOrNull = null;
                    }
                    String queryParameter110 = uri.getQueryParameter("flow");
                    String queryParameter111 = uri.getQueryParameter("ctx");
                    Class<?> clsForcedMenuTarget2 = forcedMenuTarget(uri);
                    menuComposeKillSwitchReasonA = this.killSwitchEvaluator.a(queryParameter111, f.b, Intrinsics.e(queryParameter110, CTAData.TYPE_PREORDER));
                    if (menuComposeKillSwitchReasonA != null) {
                        w.e(MENU_KILL_SWITCH_LOG_TAG, "kill switch forced legacy menu: reason=" + menuComposeKillSwitchReasonA);
                    }
                    if (menuComposeKillSwitchReasonA != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    clsMenuTarget = menuTarget(clsForcedMenuTarget2, z2);
                    zMenuComparisonChromeVisible = menuComparisonChromeVisible(uri, clsForcedMenuTarget2);
                    dataString = intent.getDataString();
                    extras = intent.getExtras();
                    if (extras != null) {
                        string2 = extras.getString("launch_source_package", "");
                    } else {
                        string2 = null;
                    }
                    queryParameter12 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE);
                    queryParameter13 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE);
                    queryParameter14 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID);
                    queryParameter15 = uri.getQueryParameter("menuComparisonFixtureDelayMs");
                    if (queryParameter15 != null) {
                        lValueOf = null;
                    } else {
                        lValueOf = null;
                    }
                    z3 = z;
                    PostableMenuRequest postableMenuRequest2 = new PostableMenuRequest(queryParameter19, z3, queryParameter2, queryParameter4, ((in.swiggy.android.repositories.saveablecontexts.f) this.user).G(), queryParameter5, queryParameter8, queryParameter6, queryParameter7, queryParameter3, null, null, null, null, null, null, null, null, null, 33548294);
                    str2 = queryParameter19;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    intent2 = new Intent(getMApp(), clsMenuTarget);
                    intent2.putExtra("postable_data", postableMenuRequest2);
                    bundle.putString("landingActivity", "restaurants");
                    bundle.putString("launchReferrer", dataString);
                    bundle.putString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str);
                    bundle.putString("brandId", string);
                    bundle.putString("sessionRef", queryParameter9);
                    bundle.putString("source", string2);
                    bundle.putBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, booleanQueryParameter);
                    bundle.putString("restaurant_meta_data", queryParameter10);
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    bundle.putInt("kidsCategoryFrequencyCapping", iIntValue);
                    bundle.putBoolean("menuComparisonChrome", zMenuComparisonChromeVisible);
                    if (queryParameter12 != null) {
                        if (StringsKt.T(queryParameter12)) {
                            str5 = queryParameter12;
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE, str5);
                        }
                    }
                    if (queryParameter13 != null) {
                        if (StringsKt.T(queryParameter13)) {
                            str4 = queryParameter13;
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE, str4);
                        }
                    }
                    if (queryParameter14 != null) {
                        if (StringsKt.T(queryParameter14)) {
                            str3 = queryParameter14;
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID, str3);
                        }
                    }
                    if (lValueOf != null) {
                        bundle.putLong("menuComparisonFixtureDelayMs", lValueOf.longValue());
                    }
                    if (Intrinsics.e(clsMenuTarget, composeHostActivityClass())) {
                        restLinkProcessor = this;
                        String strG2 = ((in.swiggy.android.repositories.saveablecontexts.f) restLinkProcessor.user).G();
                        if (intOrNull != null) {
                            iIntValue2 = intOrNull.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        menuRoute = new MenuRoute(str, null, string, str2, z3, queryParameter2, queryParameter4, strG2, queryParameter3, queryParameter5, queryParameter6, queryParameter7, queryParameter8, queryParameter9, null, null, null, null, null, null, null, null, null, null, null, null, null, null, dataString, string2, null, null, booleanQueryParameter, null, false, queryParameter10, iIntValue2, "restaurants", null, f.b, null, queryParameter12, queryParameter13, queryParameter14, lValueOf, zMenuComparisonChromeVisible, uri.toString(), restLinkProcessor.resolveCartScopeForMenuDeeplink(uri), null, false, 2147467266, 66066998);
                        str2 = str2;
                        optional = restLinkProcessor.menuListingPrefetcher;
                        if (!optional.isPresent()) {
                            optional = null;
                        }
                        if (optional != null) {
                            menuRoute = kc.z(menuRoute, strB);
                        }
                        kc.s(bundle, menuRoute);
                        bundle.putBoolean("compose_menu_launch_for_result", true);
                    } else {
                        restLinkProcessor = this;
                    }
                    intent2.putExtras(bundle);
                    if (!Intrinsics.e(clsMenuTarget, restLinkProcessor.composeHostActivityClass())) {
                        intent2.putExtra("menu_prefetch_key", strH);
                    }
                    in.swiggy.android.menucommons.instrumentation.b.a(intent2, jUptimeMillis2);
                    return intent2;
                }
            }
            str = "";
            string = null;
            queryParameter = uri.getQueryParameter("isSld");
            if (queryParameter != null) {
                z = Boolean.parseBoolean(queryParameter);
            } else {
                z = false;
            }
            queryParameter2 = uri.getQueryParameter("source");
            queryParameter3 = uri.getQueryParameter("subSource");
            queryParameter4 = uri.getQueryParameter("sourceRequestId");
            String queryParameter112 = uri.getQueryParameter("restSlug");
            queryParameter5 = uri.getQueryParameter("query");
            queryParameter6 = uri.getQueryParameter("submitAction");
            queryParameter7 = uri.getQueryParameter("suggestType");
            queryParameter8 = uri.getQueryParameter(APIConstants.PAYMENT_API_META_DATA);
            booleanQueryParameter = uri.getBooleanQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, false);
            queryParameter9 = uri.getQueryParameter("session_ref");
            queryParameter10 = uri.getQueryParameter("restaurant_meta_data");
            queryParameter11 = uri.getQueryParameter("kidsCategoryFrequencyCapping");
            if (queryParameter11 != null) {
                intOrNull = StringsKt.toIntOrNull(queryParameter11);
            } else {
                intOrNull = null;
            }
            String queryParameter113 = uri.getQueryParameter("flow");
            String queryParameter114 = uri.getQueryParameter("ctx");
            Class<?> clsForcedMenuTarget3 = forcedMenuTarget(uri);
            menuComposeKillSwitchReasonA = this.killSwitchEvaluator.a(queryParameter114, f.b, Intrinsics.e(queryParameter113, CTAData.TYPE_PREORDER));
            if (menuComposeKillSwitchReasonA != null) {
                w.e(MENU_KILL_SWITCH_LOG_TAG, "kill switch forced legacy menu: reason=" + menuComposeKillSwitchReasonA);
            }
            if (menuComposeKillSwitchReasonA != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            clsMenuTarget = menuTarget(clsForcedMenuTarget3, z2);
            zMenuComparisonChromeVisible = menuComparisonChromeVisible(uri, clsForcedMenuTarget3);
            dataString = intent.getDataString();
            extras = intent.getExtras();
            if (extras != null) {
                string2 = extras.getString("launch_source_package", "");
            } else {
                string2 = null;
            }
            queryParameter12 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE);
            queryParameter13 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE);
            queryParameter14 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID);
            queryParameter15 = uri.getQueryParameter("menuComparisonFixtureDelayMs");
            if (queryParameter15 != null) {
                lValueOf = null;
            } else {
                lValueOf = null;
            }
            z3 = z;
            PostableMenuRequest postableMenuRequest3 = new PostableMenuRequest(queryParameter112, z3, queryParameter2, queryParameter4, ((in.swiggy.android.repositories.saveablecontexts.f) this.user).G(), queryParameter5, queryParameter8, queryParameter6, queryParameter7, queryParameter3, null, null, null, null, null, null, null, null, null, 33548294);
            str2 = queryParameter112;
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            intent2 = new Intent(getMApp(), clsMenuTarget);
            intent2.putExtra("postable_data", postableMenuRequest3);
            bundle.putString("landingActivity", "restaurants");
            bundle.putString("launchReferrer", dataString);
            bundle.putString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str);
            bundle.putString("brandId", string);
            bundle.putString("sessionRef", queryParameter9);
            bundle.putString("source", string2);
            bundle.putBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, booleanQueryParameter);
            bundle.putString("restaurant_meta_data", queryParameter10);
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            bundle.putInt("kidsCategoryFrequencyCapping", iIntValue);
            bundle.putBoolean("menuComparisonChrome", zMenuComparisonChromeVisible);
            if (queryParameter12 != null) {
                if (StringsKt.T(queryParameter12)) {
                    str5 = queryParameter12;
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE, str5);
                }
            }
            if (queryParameter13 != null) {
                if (StringsKt.T(queryParameter13)) {
                    str4 = queryParameter13;
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                    bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE, str4);
                }
            }
            if (queryParameter14 != null) {
                if (StringsKt.T(queryParameter14)) {
                    str3 = queryParameter14;
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID, str3);
                }
            }
            if (lValueOf != null) {
                bundle.putLong("menuComparisonFixtureDelayMs", lValueOf.longValue());
            }
            if (Intrinsics.e(clsMenuTarget, composeHostActivityClass())) {
                restLinkProcessor = this;
                String strG3 = ((in.swiggy.android.repositories.saveablecontexts.f) restLinkProcessor.user).G();
                if (intOrNull != null) {
                    iIntValue2 = intOrNull.intValue();
                } else {
                    iIntValue2 = 0;
                }
                menuRoute = new MenuRoute(str, null, string, str2, z3, queryParameter2, queryParameter4, strG3, queryParameter3, queryParameter5, queryParameter6, queryParameter7, queryParameter8, queryParameter9, null, null, null, null, null, null, null, null, null, null, null, null, null, null, dataString, string2, null, null, booleanQueryParameter, null, false, queryParameter10, iIntValue2, "restaurants", null, f.b, null, queryParameter12, queryParameter13, queryParameter14, lValueOf, zMenuComparisonChromeVisible, uri.toString(), restLinkProcessor.resolveCartScopeForMenuDeeplink(uri), null, false, 2147467266, 66066998);
                str2 = str2;
                optional = restLinkProcessor.menuListingPrefetcher;
                if (!optional.isPresent()) {
                    optional = null;
                }
                if (optional != null) {
                    menuRoute = kc.z(menuRoute, strB);
                }
                kc.s(bundle, menuRoute);
                bundle.putBoolean("compose_menu_launch_for_result", true);
            } else {
                restLinkProcessor = this;
            }
            intent2.putExtras(bundle);
            if (!Intrinsics.e(clsMenuTarget, restLinkProcessor.composeHostActivityClass())) {
                intent2.putExtra("menu_prefetch_key", strH);
            }
            in.swiggy.android.menucommons.instrumentation.b.a(intent2, jUptimeMillis3);
            return intent2;
        }
        String str12 = pathSegments.get(0);
        str12.getClass();
        restId = getRestId(str12);
        str = restId;
        string = null;
        queryParameter = uri.getQueryParameter("isSld");
        if (queryParameter != null) {
            z = Boolean.parseBoolean(queryParameter);
        } else {
            z = false;
        }
        queryParameter2 = uri.getQueryParameter("source");
        queryParameter3 = uri.getQueryParameter("subSource");
        queryParameter4 = uri.getQueryParameter("sourceRequestId");
        String queryParameter115 = uri.getQueryParameter("restSlug");
        queryParameter5 = uri.getQueryParameter("query");
        queryParameter6 = uri.getQueryParameter("submitAction");
        queryParameter7 = uri.getQueryParameter("suggestType");
        queryParameter8 = uri.getQueryParameter(APIConstants.PAYMENT_API_META_DATA);
        booleanQueryParameter = uri.getBooleanQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, false);
        queryParameter9 = uri.getQueryParameter("session_ref");
        queryParameter10 = uri.getQueryParameter("restaurant_meta_data");
        queryParameter11 = uri.getQueryParameter("kidsCategoryFrequencyCapping");
        if (queryParameter11 != null) {
            intOrNull = StringsKt.toIntOrNull(queryParameter11);
        } else {
            intOrNull = null;
        }
        String queryParameter116 = uri.getQueryParameter("flow");
        String queryParameter117 = uri.getQueryParameter("ctx");
        Class<?> clsForcedMenuTarget4 = forcedMenuTarget(uri);
        menuComposeKillSwitchReasonA = this.killSwitchEvaluator.a(queryParameter117, f.b, Intrinsics.e(queryParameter116, CTAData.TYPE_PREORDER));
        if (menuComposeKillSwitchReasonA != null) {
            w.e(MENU_KILL_SWITCH_LOG_TAG, "kill switch forced legacy menu: reason=" + menuComposeKillSwitchReasonA);
        }
        if (menuComposeKillSwitchReasonA != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        clsMenuTarget = menuTarget(clsForcedMenuTarget4, z2);
        zMenuComparisonChromeVisible = menuComparisonChromeVisible(uri, clsForcedMenuTarget4);
        dataString = intent.getDataString();
        extras = intent.getExtras();
        if (extras != null) {
            string2 = extras.getString("launch_source_package", "");
        } else {
            string2 = null;
        }
        queryParameter12 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE);
        queryParameter13 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE);
        queryParameter14 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID);
        queryParameter15 = uri.getQueryParameter("menuComparisonFixtureDelayMs");
        if (queryParameter15 != null) {
            lValueOf = null;
        } else {
            lValueOf = null;
        }
        z3 = z;
        PostableMenuRequest postableMenuRequest4 = new PostableMenuRequest(queryParameter115, z3, queryParameter2, queryParameter4, ((in.swiggy.android.repositories.saveablecontexts.f) this.user).G(), queryParameter5, queryParameter8, queryParameter6, queryParameter7, queryParameter3, null, null, null, null, null, null, null, null, null, 33548294);
        str2 = queryParameter115;
        long jUptimeMillis4 = SystemClock.uptimeMillis();
        intent2 = new Intent(getMApp(), clsMenuTarget);
        intent2.putExtra("postable_data", postableMenuRequest4);
        bundle.putString("landingActivity", "restaurants");
        bundle.putString("launchReferrer", dataString);
        bundle.putString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str);
        bundle.putString("brandId", string);
        bundle.putString("sessionRef", queryParameter9);
        bundle.putString("source", string2);
        bundle.putBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, booleanQueryParameter);
        bundle.putString("restaurant_meta_data", queryParameter10);
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        bundle.putInt("kidsCategoryFrequencyCapping", iIntValue);
        bundle.putBoolean("menuComparisonChrome", zMenuComparisonChromeVisible);
        if (queryParameter12 != null) {
            if (StringsKt.T(queryParameter12)) {
                str5 = queryParameter12;
            } else {
                str5 = null;
            }
            if (str5 != null) {
                bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE, str5);
            }
        }
        if (queryParameter13 != null) {
            if (StringsKt.T(queryParameter13)) {
                str4 = queryParameter13;
            } else {
                str4 = null;
            }
            if (str4 != null) {
                bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE, str4);
            }
        }
        if (queryParameter14 != null) {
            if (StringsKt.T(queryParameter14)) {
                str3 = queryParameter14;
            } else {
                str3 = null;
            }
            if (str3 != null) {
                bundle.putString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID, str3);
            }
        }
        if (lValueOf != null) {
            bundle.putLong("menuComparisonFixtureDelayMs", lValueOf.longValue());
        }
        if (Intrinsics.e(clsMenuTarget, composeHostActivityClass())) {
            restLinkProcessor = this;
            String strG4 = ((in.swiggy.android.repositories.saveablecontexts.f) restLinkProcessor.user).G();
            if (intOrNull != null) {
                iIntValue2 = intOrNull.intValue();
            } else {
                iIntValue2 = 0;
            }
            menuRoute = new MenuRoute(str, null, string, str2, z3, queryParameter2, queryParameter4, strG4, queryParameter3, queryParameter5, queryParameter6, queryParameter7, queryParameter8, queryParameter9, null, null, null, null, null, null, null, null, null, null, null, null, null, null, dataString, string2, null, null, booleanQueryParameter, null, false, queryParameter10, iIntValue2, "restaurants", null, f.b, null, queryParameter12, queryParameter13, queryParameter14, lValueOf, zMenuComparisonChromeVisible, uri.toString(), restLinkProcessor.resolveCartScopeForMenuDeeplink(uri), null, false, 2147467266, 66066998);
            str2 = str2;
            optional = restLinkProcessor.menuListingPrefetcher;
            if (!optional.isPresent()) {
                optional = null;
            }
            if (optional != null) {
                menuRoute = kc.z(menuRoute, strB);
            }
            kc.s(bundle, menuRoute);
            bundle.putBoolean("compose_menu_launch_for_result", true);
        } else {
            restLinkProcessor = this;
        }
        intent2.putExtras(bundle);
        if (!Intrinsics.e(clsMenuTarget, restLinkProcessor.composeHostActivityClass())) {
            intent2.putExtra("menu_prefetch_key", strH);
        }
        in.swiggy.android.menucommons.instrumentation.b.a(intent2, jUptimeMillis4);
        return intent2;
    }

    @Override // in.swiggy.android.deeplink.interfaces.d
    @NotNull
    public Intent processWithSource(@NotNull String source, @NotNull Intent intent) {
        source.getClass();
        intent.getClass();
        Intent intentProcess = process(intent);
        if (Intrinsics.e(source, "irctc_food_screen")) {
            intentProcess.putExtra("screen_source", source);
        }
        return intentProcess;
    }
}

package in.swiggy.android.menupage.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.view.f0;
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
import in.swiggy.android.deeplink.f;
import in.swiggy.android.deeplink.interfaces.d;
import in.swiggy.android.deeplinkactivity.MenuComposeKillSwitchReason;
import in.swiggy.android.deeplinkactivity.e;
import in.swiggy.android.deeplinkactivity.i;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.deeplinks.resolver.interfaces.IMenuLinkResolver;
import in.swiggy.android.perfmetrics.g;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.ranges.r;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 [2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\\B]\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011\u0012\u000e\b\u0001\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u00020!*\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\"\u0010#J)\u0010(\u001a\u0006\u0012\u0002\b\u00030$2\f\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\b\u0012\u0002\b\u0003\u0018\u00010$2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0002¢\u0006\u0004\b,\u0010-J%\u0010.\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0002¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020&H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00103\u001a\u0002022\n\u00101\u001a\u0006\u0012\u0002\b\u00030$H\u0002¢\u0006\u0004\b3\u00104J\u0013\u00105\u001a\u0006\u0012\u0002\b\u00030$H\u0002¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0002¢\u0006\u0004\b7\u00106J\u001b\u0010:\u001a\u000209*\u00020\u001b2\u0006\u00108\u001a\u00020!H\u0002¢\u0006\u0004\b:\u0010;J7\u0010>\u001a\"\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000202\u0018\u00010<j\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000202\u0018\u0001`=2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b>\u0010?J#\u0010B\u001a\u0004\u0018\u0001022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020\u001bH\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020\u001b2\u0006\u0010G\u001a\u0002022\u0006\u0010D\u001a\u00020\u001bH\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bM\u0010NR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010T\u001a\u0004\bU\u0010VR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010WR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010XR \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010YR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010Z¨\u0006]"}, d2 = {"Lin/swiggy/android/menupage/deeplinks/processor/MenuLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/menupage/deeplinks/resolver/interfaces/IMenuLinkResolver;", "Lin/swiggy/android/deeplinkactivity/e;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/deeplink/f;", "Landroid/app/Application;", "mApp", "menuLinkResolver", "Lin/swiggy/android/menupage/d;", "menuLaunchService", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Lin/swiggy/android/commoninterfaces/a;", "kClassProvider", "Lin/swiggy/android/deeplinkactivity/i;", "killSwitchEvaluator", "Ljava/util/Optional;", "Ldagger/a;", "Lin/swiggy/android/compose/screen/host/prefetch/b;", "menuListingPrefetcher", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Landroid/app/Application;Lin/swiggy/android/menupage/deeplinks/resolver/interfaces/IMenuLinkResolver;Lin/swiggy/android/menupage/d;Lin/swiggy/android/repositories/interfaces/a;Lin/swiggy/android/commoninterfaces/a;Lin/swiggy/android/deeplinkactivity/i;Ljava/util/Optional;Ldagger/a;)V", "Landroid/net/Uri;", "uri", "Landroid/content/Intent;", "getMenuIntent", "(Landroid/net/Uri;)Landroid/content/Intent;", "Lin/swiggy/android/menupage/deeplinks/processor/a;", "parseMenuDeepLink", "(Landroid/net/Uri;)Lin/swiggy/android/menupage/deeplinks/processor/a;", "Lin/swiggy/android/compose/screen/host/MenuRoute;", "toMenuRoute", "(Lin/swiggy/android/menupage/deeplinks/processor/a;Landroid/net/Uri;)Lin/swiggy/android/compose/screen/host/MenuRoute;", "Ljava/lang/Class;", "forcedTarget", "", "composeBlocked", "menuTarget", "(Ljava/lang/Class;Z)Ljava/lang/Class;", "forcedMenuTarget", "(Landroid/net/Uri;)Ljava/lang/Class;", "menuComparisonChromeVisible", "(Landroid/net/Uri;Ljava/lang/Class;)Z", "isMenuComparisonLaunch", "isMenuComposeMigrationEnabled", "()Z", "targetActivity", "", "menuPerfScreen", "(Ljava/lang/Class;)Ljava/lang/String;", "menuActivityClass", "()Ljava/lang/Class;", "composeHostActivityClass", "route", "", "putComposeMenuRoute", "(Landroid/content/Intent;Lin/swiggy/android/compose/screen/host/MenuRoute;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extractNavigationMetaMap", "(Landroid/net/Uri;)Ljava/util/HashMap;", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "flowContext", "resolveCartScopeForMenuDeeplink", "(Landroid/net/Uri;Lin/swiggy/android/tejas/feature/menu/FlowContext;)Ljava/lang/String;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/deeplink/g;", "request", "Lin/swiggy/android/deeplink/e;", "getInPlaceDeepLinkRoute", "(Lin/swiggy/android/deeplink/g;)Lin/swiggy/android/deeplink/e;", "Lin/swiggy/android/menupage/d;", "getMenuLaunchService", "()Lin/swiggy/android/menupage/d;", "setMenuLaunchService", "(Lin/swiggy/android/menupage/d;)V", "Lin/swiggy/android/repositories/interfaces/a;", "getUser", "()Lin/swiggy/android/repositories/interfaces/a;", "Lin/swiggy/android/commoninterfaces/a;", "Lin/swiggy/android/deeplinkactivity/i;", "Ljava/util/Optional;", "Ldagger/a;", "Companion", "in/swiggy/android/menupage/deeplinks/processor/b", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuLinkProcessor extends BaseLinkProcessor<IMenuLinkResolver> implements e, d, f {
    public static final int $stable = 8;

    @NotNull
    private static final b Companion = new b();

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
    private in.swiggy.android.menupage.d menuLaunchService;

    @NotNull
    private final Optional<dagger.a> menuListingPrefetcher;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.a user;

    /* JADX INFO: renamed from: in.swiggy.android.menupage.deeplinks.processor.MenuLinkProcessor$resolveCartScopeForMenuDeeplink$1, reason: invalid class name */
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
    public MenuLinkProcessor(@NotNull Application application, @NotNull IMenuLinkResolver iMenuLinkResolver, @NotNull in.swiggy.android.menupage.d dVar, @NotNull in.swiggy.android.repositories.interfaces.a aVar, @NotNull in.swiggy.android.commoninterfaces.a aVar2, @NotNull i iVar, @NotNull Optional<dagger.a> optional, @NotNull dagger.a aVar3) {
        super(application, iMenuLinkResolver);
        application.getClass();
        iMenuLinkResolver.getClass();
        dVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        iVar.getClass();
        optional.getClass();
        aVar3.getClass();
        this.menuLaunchService = dVar;
        this.user = aVar;
        this.kClassProvider = aVar2;
        this.killSwitchEvaluator = iVar;
        this.menuListingPrefetcher = optional;
        this.featureFlags = aVar3;
    }

    private final Class<?> composeHostActivityClass() {
        this.kClassProvider.getClass();
        return ComposeHostActivity.class;
    }

    private final HashMap<String, String> extractNavigationMetaMap(Uri uri) {
        try {
            HashMap<String, String> map = new HashMap<>();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            queryParameterNames.getClass();
            for (String str : queryParameterNames) {
                str.getClass();
                if (x.x(str, "nav_search_meta_", false)) {
                    String strX = StringsKt.X(str, "nav_search_meta_");
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    map.put(strX, queryParameter);
                }
            }
            if (map.isEmpty()) {
                return null;
            }
            return map;
        } catch (Exception e2) {
            w.l("MenuLinkProcessor", e2);
            return null;
        }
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

    private final Intent getMenuIntent(Uri uri) {
        dagger.a aVar;
        in.swiggy.android.compose.screen.host.prefetch.b bVar;
        String strB;
        List listSplit$default;
        a menuDeepLink = parseMenuDeepLink(uri);
        in.swiggy.android.perfmetrics.b bVar2 = h.f62120a;
        h.b(new g("", menuPerfScreen(menuDeepLink.O())));
        Intent intent = new Intent(getMApp(), (Class<?>) menuDeepLink.O());
        intent.putExtra("postable_data", menuDeepLink.w());
        intent.putExtra("launchReferrer", menuDeepLink.o());
        FlowContext flowContextJ = menuDeepLink.j();
        if (Intrinsics.e(flowContextJ != null ? flowContextJ.getType() : null, CTAData.TYPE_PREORDER)) {
            intent.putExtra("extra_mro_cart_scope", MroCartScope.PREORDER.getScopeValue());
        }
        intent.putExtra("flowContext", menuDeepLink.j());
        intent.putExtra("isFromReorderWidget", menuDeepLink.P());
        intent.putExtra("landingActivity", "menu");
        intent.putExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, menuDeepLink.m());
        intent.putExtra("brandId", menuDeepLink.a());
        intent.putExtra("sessionRef", menuDeepLink.C());
        intent.putExtra("delivery_date", uri.getQueryParameter("delivery_date"));
        String strA = menuDeepLink.A();
        if (strA != null) {
            if (StringsKt.T(strA)) {
                strA = null;
            }
            if (strA != null) {
                intent.putExtra("restId", strA);
            }
        }
        String strM = menuDeepLink.m();
        if (strM != null) {
            if (StringsKt.T(strM)) {
                strM = null;
            }
            if (strM != null) {
                intent.putExtra(CollectionLinkProcessor.QUERY_PARAM_REST_ID, strM);
            }
        }
        String strM2 = menuDeepLink.M();
        intent.putExtra("category_tab", (strM2 == null || (listSplit$default = StringsKt__StringsKt.split$default(strM2, new String[]{","}, false, 0, 6, null)) == null) ? null : (String[]) listSplit$default.toArray(new String[0]));
        intent.putExtra(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, menuDeepLink.Q());
        Integer numN = menuDeepLink.n();
        intent.putExtra("kidsCategoryFrequencyCapping", numN != null ? numN.intValue() : 0);
        intent.putExtra("launched_from_magic_cart", Boolean.parseBoolean(menuDeepLink.p()));
        intent.putExtra("restaurant_meta_data", menuDeepLink.B());
        intent.putExtra("group_cart_id", menuDeepLink.l());
        intent.putExtra("host_name", menuDeepLink.k());
        intent.putExtra("menu_scroll_identifier_id", menuDeepLink.r());
        intent.putExtra("menuComparisonChrome", menuDeepLink.D());
        String strE = menuDeepLink.e();
        if (strE != null) {
            if (StringsKt.T(strE)) {
                strE = null;
            }
            if (strE != null) {
                intent.putExtra(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE, strE);
            }
        }
        String strC = menuDeepLink.c();
        if (strC != null) {
            if (StringsKt.T(strC)) {
                strC = null;
            }
            if (strC != null) {
                intent.putExtra(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE, strC);
            }
        }
        String strF = menuDeepLink.f();
        if (strF != null) {
            if (StringsKt.T(strF)) {
                strF = null;
            }
            if (strF != null) {
                intent.putExtra(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID, strF);
            }
        }
        Long lD = menuDeepLink.d();
        if (lD != null) {
            intent.putExtra("menuComparisonFixtureDelayMs", lD.longValue());
        }
        String strG = menuDeepLink.g();
        if (strG != null) {
            if (StringsKt.T(strG)) {
                strG = null;
            }
            if (strG != null) {
                intent.putExtra("cart_additional_ctx", strG);
            }
        }
        HashMap mapT = menuDeepLink.t();
        if (mapT != null) {
            intent.putExtra("nav_search_meta_map", mapT);
        }
        if (Intrinsics.e(menuDeepLink.O(), composeHostActivityClass())) {
            MenuRoute menuRoute = toMenuRoute(menuDeepLink, uri);
            Optional<dagger.a> optional = this.menuListingPrefetcher;
            Optional<dagger.a> optional2 = optional.isPresent() ? optional : null;
            if (optional2 != null && (aVar = optional2.get()) != null && (bVar = (in.swiggy.android.compose.screen.host.prefetch.b) aVar.get()) != null && (strB = bVar.b(menuRoute)) != null) {
                menuRoute = kc.z(menuRoute, strB);
            }
            putComposeMenuRoute(intent, menuRoute);
            intent.putExtra("compose_menu_launch_for_result", true);
        } else {
            String strE2 = menuDeepLink.E();
            if (strE2 == null || strE2.length() == 0) {
                HashMap mapE = p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(menuDeepLink.Q())));
                HashMap mapT2 = menuDeepLink.t();
                if (mapT2 != null) {
                    mapE.put("nav_search_meta_map", mapT2);
                }
                String strH = this.menuLaunchService.h(menuDeepLink.m(), menuDeepLink.w(), menuDeepLink.l(), mapE);
                if (strH != null) {
                    intent.putExtra("menu_prefetch_key", strH);
                }
            }
        }
        in.swiggy.android.menucommons.instrumentation.b.b(intent);
        return intent;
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

    private final String menuPerfScreen(Class<?> targetActivity) {
        return Intrinsics.e(targetActivity, composeHostActivityClass()) ? "compose-menu" : "menu";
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

    /* JADX WARN: Code duplicated, block: B:37:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:43:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:55:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:57:0x0202  */
    /* JADX WARN: Code duplicated, block: B:58:0x0207  */
    /* JADX WARN: Code duplicated, block: B:60:0x020b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0222  */
    /* JADX WARN: Code duplicated, block: B:66:0x022f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0240  */
    /* JADX WARN: Code duplicated, block: B:71:0x0255  */
    /* JADX WARN: Code duplicated, block: B:72:0x0257  */
    /* JADX WARN: Code duplicated, block: B:75:0x0264  */
    /* JADX WARN: Code duplicated, block: B:78:0x026b  */
    /* JADX WARN: Code duplicated, block: B:81:0x026f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0278  */
    /* JADX WARN: Code duplicated, block: B:84:0x0285  */
    /* JADX WARN: Code duplicated, block: B:86:0x028a  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:91:0x032b  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x01fc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0240, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r49v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v6, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8 */
    private final a parseMenuDeepLink(Uri uri) {
        boolean z;
        String str;
        ?? arrayList;
        int size;
        ?? r5;
        String queryParameter;
        Long lS0;
        String queryParameter2;
        Long lS1;
        String queryParameter3;
        Long lS2;
        String queryParameter4;
        FlowContext flowContext;
        long jLongValue;
        String type;
        MenuComposeKillSwitchReason menuComposeKillSwitchReasonA;
        boolean z2;
        String queryParameter5;
        boolean z3;
        List listSplit$default;
        String str2;
        boolean z4;
        String str3;
        String str4;
        boolean zBooleanValue;
        int length;
        Long lS3;
        List listSplit$default2;
        Class<?> clsForcedMenuTarget = forcedMenuTarget(uri);
        boolean zMenuComparisonChromeVisible = menuComparisonChromeVisible(uri, clsForcedMenuTarget);
        String queryParameter6 = uri.getQueryParameter("isSld");
        boolean z5 = queryParameter6 != null ? Boolean.parseBoolean(queryParameter6) : false;
        String queryParameter7 = uri.getQueryParameter("source");
        String queryParameter8 = uri.getQueryParameter("sourceRequestId");
        String queryParameter9 = uri.getQueryParameter("restSlug");
        String queryParameter10 = uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
        String queryParameter11 = uri.getQueryParameter("brand_id");
        String queryParameter12 = uri.getQueryParameter("tab");
        String queryParameter13 = uri.getQueryParameter("query");
        String queryParameter14 = uri.getQueryParameter("submitAction");
        String queryParameter15 = uri.getQueryParameter("suggestType");
        String queryParameter16 = uri.getQueryParameter(APIConstants.PAYMENT_API_META_DATA);
        String queryParameter17 = uri.getQueryParameter("restId");
        String queryParameter18 = uri.getQueryParameter("subSource");
        boolean booleanQueryParameter = uri.getBooleanQueryParameter(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, false);
        String queryParameter19 = uri.getQueryParameter("session_ref");
        String queryParameter20 = uri.getQueryParameter("suggestion_title");
        String queryParameter21 = uri.getQueryParameter("launched_from_magic_cart");
        String queryParameter22 = uri.getQueryParameter("restaurant_meta_data");
        if (queryParameter12 != null && (listSplit$default2 = StringsKt__StringsKt.split$default(queryParameter12, new String[]{","}, false, 0, 6, null)) != null) {
        }
        String queryParameter23 = uri.getQueryParameter("kidsCategoryFrequencyCapping");
        Integer intOrNull = queryParameter23 != null ? StringsKt.toIntOrNull(queryParameter23) : null;
        String queryParameter24 = uri.getQueryParameter("offerIds");
        String queryParameter25 = uri.getQueryParameter("collectionId");
        String queryParameter26 = uri.getQueryParameter("menu_item_id");
        String queryParameter27 = uri.getQueryParameter("menu_scroll_identifier_id");
        String queryParameter28 = uri.getQueryParameter("qrEnabled");
        String queryParameter29 = uri.getQueryParameter("ctx");
        String queryParameter30 = uri.getQueryParameter("isFromReorderWidget");
        Boolean boolValueOf = queryParameter30 != null ? Boolean.valueOf(j.O(queryParameter30, false)) : null;
        String queryParameter31 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE);
        Boolean bool = boolValueOf;
        String queryParameter32 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_CROSS_SELL_FIXTURE_FILE);
        String queryParameter33 = uri.getQueryParameter(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID);
        String queryParameter34 = uri.getQueryParameter("menuComparisonFixtureDelayMs");
        Long lValueOf = (queryParameter34 == null || (lS3 = StringsKt.s0(10, queryParameter34)) == null) ? null : Long.valueOf(r.f(lS3.longValue(), 0L, 30000L));
        String queryParameter35 = uri.getQueryParameter("group_cart_id");
        Long l2 = lValueOf;
        String queryParameter36 = uri.getQueryParameter("host_name");
        String queryParameter37 = uri.getQueryParameter("restaurant_request_context");
        if (queryParameter37 != null) {
            z = z5;
            str = queryParameter8;
            List listSplit$default3 = StringsKt__StringsKt.split$default(StringsKt.a0(queryParameter37, "[", "]"), new String[]{","}, false, 0, 6, null);
            if (listSplit$default3 != null) {
                List list = listSplit$default3;
                arrayList = new ArrayList(b0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.u0((String) it.next()).toString());
                }
            }
            size = arrayList.size();
            r5 = arrayList;
            if (size == 1) {
                length = ((CharSequence) arrayList.get(0)).length();
                r5 = arrayList;
                if (length == 0) {
                    r5 = EmptyList.f87280a;
                }
            }
            queryParameter = uri.getQueryParameter("start_time");
            if (queryParameter != null) {
                lS0 = StringsKt.s0(10, queryParameter);
            } else {
                lS0 = null;
            }
            queryParameter2 = uri.getQueryParameter("end_time");
            if (queryParameter2 != null) {
                lS1 = StringsKt.s0(10, queryParameter2);
            } else {
                lS1 = null;
            }
            queryParameter3 = uri.getQueryParameter("offset_time");
            if (queryParameter3 != null) {
                lS2 = StringsKt.s0(10, queryParameter3);
            } else {
                lS2 = null;
            }
            queryParameter4 = uri.getQueryParameter("flow");
            if (queryParameter4 == null) {
                flowContext = null;
            } else {
                if (lS0 != null) {
                    jLongValue = lS0.longValue();
                } else {
                    jLongValue = 0;
                }
                flowContext = new FlowContext(queryParameter4, jLongValue, lS1 != null ? lS1.longValue() : 0L, lS2);
            }
            i iVar = this.killSwitchEvaluator;
            boolean zE = Intrinsics.e(queryParameter7, "irctc_food_screen");
            if (flowContext != null) {
                type = flowContext.getType();
            } else {
                type = null;
            }
            ?? r49 = r5;
            menuComposeKillSwitchReasonA = iVar.a(queryParameter29, zE, Intrinsics.e(type, CTAData.TYPE_PREORDER));
            if (menuComposeKillSwitchReasonA != null) {
                w.e(MENU_KILL_SWITCH_LOG_TAG, "kill switch forced legacy menu: reason=" + menuComposeKillSwitchReasonA);
            }
            if (menuComposeKillSwitchReasonA != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            Class<?> clsMenuTarget = menuTarget(clsForcedMenuTarget, z2);
            queryParameter5 = uri.getQueryParameter("launch_source");
            if (queryParameter5 == null) {
                queryParameter5 = uri.toString();
                queryParameter5.getClass();
            } else {
                if (!com.google.android.play.core.appupdate.b.v0(queryParameter5)) {
                    queryParameter5 = null;
                }
                if (queryParameter5 == null) {
                    queryParameter5 = uri.toString();
                    queryParameter5.getClass();
                }
            }
            if (queryParameter12 != null) {
                z3 = false;
                listSplit$default = StringsKt__StringsKt.split$default(queryParameter12, new String[]{","}, false, 0, 6, null);
            } else {
                z3 = false;
                listSplit$default = null;
            }
            if (listSplit$default == null) {
                listSplit$default = EmptyList.f87280a;
            }
            List list2 = listSplit$default;
            HashMap<String, String> mapExtractNavigationMetaMap = extractNavigationMetaMap(uri);
            str2 = str;
            boolean z6 = z;
            FlowContext flowContext2 = flowContext;
            z4 = z3;
            PostableMenuRequest postableMenuRequest = new PostableMenuRequest(queryParameter9, z6, queryParameter7, str2, ((in.swiggy.android.repositories.saveablecontexts.f) this.user).G(), queryParameter13, queryParameter16, queryParameter14, queryParameter15, queryParameter18, queryParameter20, queryParameter24, queryParameter25, queryParameter26, r49, queryParameter28, flowContext2, null, null, 32507910);
            if (bool != null) {
                str3 = str2;
                str4 = queryParameter19;
                zBooleanValue = bool.booleanValue();
            } else {
                str3 = str2;
                str4 = queryParameter19;
                zBooleanValue = z4;
            }
            return new a(clsMenuTarget, zMenuComparisonChromeVisible, menuComposeKillSwitchReasonA, z6, queryParameter7, str3, queryParameter9, queryParameter10, queryParameter11, queryParameter12, queryParameter13, queryParameter14, queryParameter15, queryParameter16, queryParameter17, queryParameter18, booleanQueryParameter, str4, queryParameter20, queryParameter21, queryParameter22, intOrNull, queryParameter24, queryParameter25, queryParameter26, queryParameter27, queryParameter28, queryParameter29, zBooleanValue, queryParameter31, queryParameter32, queryParameter33, l2, queryParameter35, queryParameter36, r49, lS0, lS1, lS2, queryParameter4, flowContext2, queryParameter5, list2, mapExtractNavigationMetaMap, postableMenuRequest);
        }
        z = z5;
        str = queryParameter8;
        arrayList = EmptyList.f87280a;
        size = arrayList.size();
        r5 = arrayList;
        if (size == 1) {
            length = ((CharSequence) arrayList.get(0)).length();
            r5 = arrayList;
            if (length == 0) {
                r5 = EmptyList.f87280a;
            }
        }
        queryParameter = uri.getQueryParameter("start_time");
        if (queryParameter != null) {
            lS0 = StringsKt.s0(10, queryParameter);
        } else {
            lS0 = null;
        }
        queryParameter2 = uri.getQueryParameter("end_time");
        if (queryParameter2 != null) {
            lS1 = StringsKt.s0(10, queryParameter2);
        } else {
            lS1 = null;
        }
        queryParameter3 = uri.getQueryParameter("offset_time");
        if (queryParameter3 != null) {
            lS2 = StringsKt.s0(10, queryParameter3);
        } else {
            lS2 = null;
        }
        queryParameter4 = uri.getQueryParameter("flow");
        if (queryParameter4 == null) {
            flowContext = null;
        } else {
            if (lS0 != null) {
                jLongValue = lS0.longValue();
            } else {
                jLongValue = 0;
            }
            flowContext = new FlowContext(queryParameter4, jLongValue, lS1 != null ? lS1.longValue() : 0L, lS2);
        }
        i iVar2 = this.killSwitchEvaluator;
        boolean zE2 = Intrinsics.e(queryParameter7, "irctc_food_screen");
        if (flowContext != null) {
            type = flowContext.getType();
        } else {
            type = null;
        }
        ?? r410 = r5;
        menuComposeKillSwitchReasonA = iVar2.a(queryParameter29, zE2, Intrinsics.e(type, CTAData.TYPE_PREORDER));
        if (menuComposeKillSwitchReasonA != null) {
            w.e(MENU_KILL_SWITCH_LOG_TAG, "kill switch forced legacy menu: reason=" + menuComposeKillSwitchReasonA);
        }
        if (menuComposeKillSwitchReasonA != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        Class<?> clsMenuTarget2 = menuTarget(clsForcedMenuTarget, z2);
        queryParameter5 = uri.getQueryParameter("launch_source");
        if (queryParameter5 == null) {
            queryParameter5 = uri.toString();
            queryParameter5.getClass();
        } else {
            if (!com.google.android.play.core.appupdate.b.v0(queryParameter5)) {
                queryParameter5 = null;
            }
            if (queryParameter5 == null) {
                queryParameter5 = uri.toString();
                queryParameter5.getClass();
            }
        }
        if (queryParameter12 != null) {
            z3 = false;
            listSplit$default = StringsKt__StringsKt.split$default(queryParameter12, new String[]{","}, false, 0, 6, null);
        } else {
            z3 = false;
            listSplit$default = null;
        }
        if (listSplit$default == null) {
            listSplit$default = EmptyList.f87280a;
        }
        List list3 = listSplit$default;
        HashMap<String, String> mapExtractNavigationMetaMap2 = extractNavigationMetaMap(uri);
        str2 = str;
        boolean z7 = z;
        FlowContext flowContext3 = flowContext;
        z4 = z3;
        PostableMenuRequest postableMenuRequest2 = new PostableMenuRequest(queryParameter9, z7, queryParameter7, str2, ((in.swiggy.android.repositories.saveablecontexts.f) this.user).G(), queryParameter13, queryParameter16, queryParameter14, queryParameter15, queryParameter18, queryParameter20, queryParameter24, queryParameter25, queryParameter26, r410, queryParameter28, flowContext3, null, null, 32507910);
        if (bool != null) {
            str3 = str2;
            str4 = queryParameter19;
            zBooleanValue = bool.booleanValue();
        } else {
            str3 = str2;
            str4 = queryParameter19;
            zBooleanValue = z4;
        }
        return new a(clsMenuTarget2, zMenuComparisonChromeVisible, menuComposeKillSwitchReasonA, z7, queryParameter7, str3, queryParameter9, queryParameter10, queryParameter11, queryParameter12, queryParameter13, queryParameter14, queryParameter15, queryParameter16, queryParameter17, queryParameter18, booleanQueryParameter, str4, queryParameter20, queryParameter21, queryParameter22, intOrNull, queryParameter24, queryParameter25, queryParameter26, queryParameter27, queryParameter28, queryParameter29, zBooleanValue, queryParameter31, queryParameter32, queryParameter33, l2, queryParameter35, queryParameter36, r410, lS0, lS1, lS2, queryParameter4, flowContext3, queryParameter5, list3, mapExtractNavigationMetaMap2, postableMenuRequest2);
    }

    private final void putComposeMenuRoute(Intent intent, MenuRoute menuRoute) {
        Bundle bundle = new Bundle();
        kc.s(bundle, menuRoute);
        intent.putExtras(bundle);
    }

    private final String resolveCartScopeForMenuDeeplink(Uri uri, FlowContext flowContext) {
        Object next;
        Object obj = null;
        if (Intrinsics.e(flowContext != null ? flowContext.getType() : null, CTAData.TYPE_PREORDER)) {
            return MroCartScope.PREORDER.getScopeValue();
        }
        Iterator it = s.l(s.g(kotlin.collections.x.r(new String[]{uri.getQueryParameter("extra_mro_cart_scope"), uri.getQueryParameter("scope")})), new AnonymousClass1(MroCartScope.INSTANCE)).iterator();
        do {
            f0 f0Var = (f0) it;
            if (f0Var.hasNext()) {
                next = f0Var.next();
            }
            return (String) obj;
        } while (MroCartScope.INSTANCE.fromScopeValue((String) next) == null);
        obj = next;
        return (String) obj;
    }

    private final MenuRoute toMenuRoute(a aVar, Uri uri) {
        String strM = aVar.m();
        String strA = aVar.A();
        String strA2 = aVar.a();
        String strE = aVar.E();
        boolean zR = aVar.R();
        String strF = aVar.F();
        String strG = aVar.G();
        String strG2 = ((in.swiggy.android.repositories.saveablecontexts.f) this.user).G();
        String strI = aVar.I();
        String strY = aVar.y();
        String strJ = aVar.J();
        String strK = aVar.K();
        String strS = aVar.s();
        String strC = aVar.C();
        String strL = aVar.L();
        String strU = aVar.u();
        String strB = aVar.b();
        String strQ = aVar.q();
        String strR = aVar.r();
        String strX = aVar.x();
        String strG3 = aVar.g();
        String strL2 = aVar.l();
        String strK2 = aVar.k();
        List listZ = aVar.z();
        String strI2 = aVar.i();
        Long lH = aVar.H();
        Long lH2 = aVar.h();
        Long lV = aVar.v();
        String strO = aVar.o();
        String queryParameter = uri.getQueryParameter("delivery_date");
        List listN = aVar.N();
        boolean zQ = aVar.Q();
        Boolean boolValueOf = Boolean.valueOf(aVar.P());
        boolean z = Boolean.parseBoolean(aVar.p());
        String strB2 = aVar.B();
        Integer numN = aVar.n();
        int iIntValue = numN != null ? numN.intValue() : 0;
        Map mapT = aVar.t();
        if (mapT == null) {
            mapT = p0.c();
        }
        return new MenuRoute(strM, strA, strA2, strE, zR, strF, strG, strG2, strI, strY, strJ, strK, strS, strC, strL, strU, strB, strQ, strR, strX, strG3, strL2, strK2, listZ, strI2, lH, lH2, lV, strO, null, queryParameter, listN, zQ, boolValueOf, z, strB2, iIntValue, "menu", mapT, com.facebook.appevents.f.b, null, aVar.e(), aVar.c(), aVar.f(), aVar.d(), aVar.D(), uri.toString(), resolveCartScopeForMenuDeeplink(uri, aVar.j()), null, false, 234881024, 66066433);
    }

    @Override // in.swiggy.android.deeplink.f
    public in.swiggy.android.deeplink.e getInPlaceDeepLinkRoute(@NotNull in.swiggy.android.deeplink.g request) {
        Object failure;
        dagger.a aVar;
        in.swiggy.android.compose.screen.host.prefetch.b bVar;
        String strB;
        request.getClass();
        try {
            k kVar = Result.b;
            failure = Uri.parse(request.a());
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        if (uri != null) {
            a menuDeepLink = parseMenuDeepLink(uri);
            if (Intrinsics.e(menuDeepLink.O(), composeHostActivityClass())) {
                in.swiggy.android.perfmetrics.b bVar2 = h.f62120a;
                com.swiggy.gandalf.widgets.v2.h.A("", "compose-menu");
                MenuRoute menuRoute = toMenuRoute(menuDeepLink, uri);
                Optional<dagger.a> optional = this.menuListingPrefetcher;
                Optional<dagger.a> optional2 = optional.isPresent() ? optional : null;
                return (optional2 == null || (aVar = optional2.get()) == null || (bVar = (in.swiggy.android.compose.screen.host.prefetch.b) aVar.get()) == null || (strB = bVar.b(menuRoute)) == null) ? menuRoute : kc.z(menuRoute, strB);
            }
        }
        return null;
    }

    @NotNull
    public final in.swiggy.android.menupage.d getMenuLaunchService() {
        return this.menuLaunchService;
    }

    @NotNull
    public final in.swiggy.android.repositories.interfaces.a getUser() {
        return this.user;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        uri.getClass();
        Intent menuIntent = getMenuIntent(uri);
        if (intent.hasExtra("orignal_deeplink")) {
            menuIntent.putExtra("orignal_deeplink", intent.getStringExtra("orignal_deeplink"));
        }
        return menuIntent;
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

    public final void setMenuLaunchService(@NotNull in.swiggy.android.menupage.d dVar) {
        dVar.getClass();
        this.menuLaunchService = dVar;
    }
}

package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.deeplinks.resolver.interfaces.ICollectionLinkResolver;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001JBI\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J)\u0010\u001e\u001a\u0004\u0018\u00010\u0015*\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010!J)\u0010#\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010\u0019J\u0019\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b*\u0010)J\u0019\u0010+\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b+\u0010)J.\u0010/\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010,2\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00018\u00000-H\u0082\b¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b3\u00104J\u0019\u00108\u001a\u0004\u0018\u0001072\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b:\u0010!J\u0017\u0010;\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b;\u0010!J\u0017\u0010<\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b>\u0010=R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010B\u001a\u0004\bC\u0010DR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010H¨\u0006K"}, d2 = {"Lin/swiggy/android/deeplinks/processor/CollectionLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ICollectionLinkResolver;", "Lin/swiggy/android/deeplink/f;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "collectionLinkResolver", "Lin/swiggy/android/repositories/interfaces/b;", "xpExperimentContext", "Lin/swiggy/android/commoninterfaces/a;", "kClassProvider", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "", "Lin/swiggy/android/deeplinks/processor/e;", "composeNavigationDelegates", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ICollectionLinkResolver;Lin/swiggy/android/repositories/interfaces/b;Lin/swiggy/android/commoninterfaces/a;Ldagger/a;Ljava/util/Set;)V", "Lin/swiggy/android/commons/utils/g0;", "uri", "", "deeplinkString", "Landroid/content/Intent;", "launchMenuItemCollection", "(Lin/swiggy/android/commons/utils/g0;Ljava/lang/String;)Landroid/content/Intent;", "launchCollectionV2", "Landroid/net/Uri;", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "flowContext", "resolveCartScopeForCollectionDeeplink", "(Landroid/content/Intent;Landroid/net/Uri;Lin/swiggy/android/tejas/feature/menu/FlowContext;)Ljava/lang/String;", "getCollectionIdOrNull", "(Lin/swiggy/android/commons/utils/g0;)Ljava/lang/String;", "intent", "createComposeIntent", "(Lin/swiggy/android/commons/utils/g0;Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "launchFavouritesOrHiddenCollection", "host", "", "isFavouritesHost", "(Ljava/lang/String;)Z", "isHiddenHost", "isFavouritesOrHiddenHost", "T", "Lkotlin/Function1;", in.swiggy.android.tejas.oldapi.models.order.t.TYPE_BLOCK, "firstComposeResult", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "createXmlCollectionIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "Lin/swiggy/android/deeplink/g;", "request", "Lin/swiggy/android/deeplink/e;", "getInPlaceDeepLinkRoute", "(Lin/swiggy/android/deeplink/g;)Lin/swiggy/android/deeplink/e;", "getHost", "getCollectionId", "isCollectionV2", "(Lin/swiggy/android/commons/utils/g0;)Z", "isWebCollectionV2", "Lin/swiggy/android/repositories/interfaces/b;", "getXpExperimentContext", "()Lin/swiggy/android/repositories/interfaces/b;", "Lin/swiggy/android/commoninterfaces/a;", "getKClassProvider", "()Lin/swiggy/android/commoninterfaces/a;", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", "Ljava/util/Set;", "Companion", "in/swiggy/android/deeplinks/processor/g", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CollectionLinkProcessor extends BaseLinkProcessor<ICollectionLinkResolver> implements in.swiggy.android.deeplink.f {
    public static final int $stable = 8;

    @NotNull
    public static final String COLLECTION_ID = "collection_id";

    @NotNull
    public static final g Companion = new g();

    @NotNull
    public static final String QUERY_COLLECTION_TYPE = "type";

    @NotNull
    public static final String QUERY_COLLECTION_TYPE_V2 = "rcv2";

    @NotNull
    public static final String QUERY_PARAM_ANCHOR_REST_ID = "anchor_restaurant_id";

    @NotNull
    public static final String QUERY_PARAM_IS_PROMOTED = "is_promoted";

    @NotNull
    public static final String QUERY_PARAM_REST_ID = "restaurant_id";

    @NotNull
    private static final String QUERY_PARAM_SCOPE = "scope";

    @NotNull
    public static final String QUERY_PARAM_USE_MIN_HEIGHT_FOR_MASTHEAD = "use_min_height_for_masthead";

    @NotNull
    public static final String THEME = "theme";

    @NotNull
    private final Set<e> composeNavigationDelegates;

    @NotNull
    private final dagger.a featureFlags;

    @NotNull
    private final in.swiggy.android.commoninterfaces.a kClassProvider;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.b xpExperimentContext;

    /* JADX INFO: renamed from: in.swiggy.android.deeplinks.processor.CollectionLinkProcessor$resolveCartScopeForCollectionDeeplink$1, reason: invalid class name */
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
    public CollectionLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull ICollectionLinkResolver iCollectionLinkResolver, @NotNull in.swiggy.android.repositories.interfaces.b bVar, @NotNull in.swiggy.android.commoninterfaces.a aVar, @NotNull dagger.a aVar2, @NotNull Set<e> set) {
        super(commonAppApplication, iCollectionLinkResolver);
        commonAppApplication.getClass();
        iCollectionLinkResolver.getClass();
        bVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        set.getClass();
        this.xpExperimentContext = bVar;
        this.kClassProvider = aVar;
        this.featureFlags = aVar2;
        this.composeNavigationDelegates = set;
    }

    private final Intent createComposeIntent(in.swiggy.android.commons.utils.g0 uri, String deeplinkString, Intent intent) {
        String collectionIdOrNull;
        boolean zIsFavouritesHost = isFavouritesHost(uri.f31972c);
        boolean zIsHiddenHost = isHiddenHost(uri.f31972c);
        if (zIsFavouritesHost || zIsHiddenHost) {
            collectionIdOrNull = "";
        } else {
            collectionIdOrNull = getCollectionIdOrNull(uri);
            if (collectionIdOrNull == null) {
                return null;
            }
        }
        f fVar = new f(uri, deeplinkString, collectionIdOrNull, zIsFavouritesHost, zIsHiddenHost, intent.getAction(), intent.getData(), intent.getBooleanExtra("launched_from_deeplink_activity", false), null, 256);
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

    private final String getCollectionIdOrNull(in.swiggy.android.commons.utils.g0 uri) {
        String string;
        String string2;
        if (uri.f31975f) {
            HttpUrl httpUrl = uri.b;
            String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("collection_id") : null;
            if (strQueryParameter != null && (string2 = StringsKt.u0(strQueryParameter).toString()) != null && string2.length() > 0) {
                return string2;
            }
        } else {
            String str = (String) CollectionsKt.W(1, uri.f31973d);
            if (str != null && (string = StringsKt.u0(str).toString()) != null && string.length() > 0) {
                return string;
            }
        }
        return null;
    }

    private final boolean isFavouritesHost(String host) {
        return Intrinsics.e(host, CTAData.TYPE_FAVORITES);
    }

    private final boolean isFavouritesOrHiddenHost(String host) {
        return isFavouritesHost(host) || isHiddenHost(host);
    }

    private final boolean isHiddenHost(String host) {
        return Intrinsics.e(host, CTAData.TYPE_HIDDEN);
    }

    private final Intent launchCollectionV2(in.swiggy.android.commons.utils.g0 uri, String deeplinkString) {
        String string;
        String string2;
        FlowContext flowContext;
        Intent intent = new Intent(getMApp(), (Class<?>) CollectionActivity.class);
        intent.putExtra("collection_id", getCollectionId(uri));
        HttpUrl httpUrl = uri.b;
        HttpUrl httpUrl2 = uri.b;
        String string3 = null;
        String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("tags") : null;
        intent.putExtra("collection_deeplink_tags", strQueryParameter != null ? StringsKt.u0(strQueryParameter).toString() : null);
        String strQueryParameter2 = httpUrl2 != null ? httpUrl2.queryParameter("layout_type") : null;
        intent.putExtra("layout_type", strQueryParameter2 != null ? StringsKt.u0(strQueryParameter2).toString() : null);
        intent.putExtra("landingActivity", "collection");
        intent.putExtra("launchReferrer", deeplinkString);
        String strQueryParameter3 = httpUrl2 != null ? httpUrl2.queryParameter(QUERY_PARAM_ANCHOR_REST_ID) : null;
        if (strQueryParameter3 == null || (string = StringsKt.u0(strQueryParameter3).toString()) == null) {
            string = "";
        }
        intent.putExtra(QUERY_PARAM_REST_ID, string);
        String strQueryParameter4 = httpUrl2 != null ? httpUrl2.queryParameter(QUERY_PARAM_USE_MIN_HEIGHT_FOR_MASTHEAD) : null;
        if (strQueryParameter4 == null || (string2 = StringsKt.u0(strQueryParameter4).toString()) == null) {
            string2 = "";
        }
        intent.putExtra(QUERY_PARAM_USE_MIN_HEIGHT_FOR_MASTHEAD, string2);
        String strQueryParameter5 = httpUrl2 != null ? httpUrl2.queryParameter(QUERY_PARAM_IS_PROMOTED) : null;
        intent.putExtra(QUERY_PARAM_IS_PROMOTED, strQueryParameter5 != null ? Boolean.valueOf(Boolean.parseBoolean(strQueryParameter5)) : null);
        String strQueryParameter6 = httpUrl2 != null ? httpUrl2.queryParameter("header_title") : null;
        intent.putExtra("header_title", strQueryParameter6 != null ? StringsKt.u0(strQueryParameter6).toString() : null);
        String strQueryParameter7 = httpUrl2 != null ? httpUrl2.queryParameter("animationType") : null;
        intent.putExtra("animationType", strQueryParameter7 != null ? StringsKt.u0(strQueryParameter7).toString() : null);
        intent.putExtra("IS_LAUNCHED_FROM_HOME", false);
        String strQueryParameter8 = httpUrl2 != null ? httpUrl2.queryParameter("category") : null;
        intent.putExtra("category", strQueryParameter8 != null ? StringsKt.u0(strQueryParameter8).toString() : null);
        intent.putExtra("delivery_date", httpUrl2 != null ? httpUrl2.queryParameter("delivery_date") : null);
        intent.putExtra("duration_offset", httpUrl2 != null ? httpUrl2.queryParameter("duration_offset") : null);
        intent.putExtra("tooltip_freq", httpUrl2 != null ? httpUrl2.queryParameter("tooltip_freq") : null);
        intent.putExtra("numOfSnapItems", httpUrl2 != null ? httpUrl2.queryParameter("numOfSnapItems") : null);
        intent.putExtra("pageType", httpUrl2 != null ? httpUrl2.queryParameter("pageType") : null);
        intent.putExtra("businessLine", httpUrl2 != null ? httpUrl2.queryParameter("businessLine") : null);
        intent.putExtra("collection_deeplink", deeplinkString);
        String strQueryParameter9 = httpUrl2 != null ? httpUrl2.queryParameter("start_time") : null;
        Long lS0 = strQueryParameter9 != null ? StringsKt.s0(10, strQueryParameter9) : null;
        String strQueryParameter10 = httpUrl2 != null ? httpUrl2.queryParameter("end_time") : null;
        Long lS1 = strQueryParameter10 != null ? StringsKt.s0(10, strQueryParameter10) : null;
        String strQueryParameter11 = httpUrl2 != null ? httpUrl2.queryParameter("offset_time") : null;
        Long lS2 = strQueryParameter11 != null ? StringsKt.s0(10, strQueryParameter11) : null;
        String strQueryParameter12 = httpUrl2 != null ? httpUrl2.queryParameter("flow") : null;
        if (strQueryParameter12 == null) {
            flowContext = null;
        } else {
            flowContext = new FlowContext(strQueryParameter12, lS0 != null ? lS0.longValue() : 0L, lS1 != null ? lS1.longValue() : 0L, lS2);
        }
        Uri uri2 = Uri.parse(deeplinkString);
        uri2.getClass();
        String strResolveCartScopeForCollectionDeeplink = resolveCartScopeForCollectionDeeplink(intent, uri2, flowContext);
        if (strResolveCartScopeForCollectionDeeplink != null) {
            intent.putExtra("extra_mro_cart_scope", strResolveCartScopeForCollectionDeeplink);
        }
        intent.putExtra("flowContext", flowContext);
        if (com.facebook.appevents.j.O(((IFeatureFlags) this.featureFlags.get()).getValue("enable_dark_theme_for_collection"), true)) {
            String strQueryParameter13 = httpUrl2 != null ? httpUrl2.queryParameter(THEME) : null;
            if (strQueryParameter13 != null) {
                string3 = StringsKt.u0(strQueryParameter13).toString();
            }
        } else {
            string3 = "";
        }
        intent.putExtra(THEME, string3);
        return intent;
    }

    private final Intent launchFavouritesOrHiddenCollection(in.swiggy.android.commons.utils.g0 uri, String deeplinkString) {
        Intent intent = new Intent(getMApp(), (Class<?>) CollectionActivity.class);
        if (isFavouritesHost(uri.f31972c)) {
            intent.putExtra("fetch_favourites", true);
            String strA = uri.a("source_page");
            if (strA == null) {
                strA = deeplinkString;
            }
            intent.putExtra("launchReferrer", strA);
        } else if (isHiddenHost(uri.f31972c)) {
            intent.putExtra("fetch_hidden", true);
            intent.putExtra("launchReferrer", deeplinkString);
        }
        intent.putExtra("collection_deeplink", deeplinkString);
        return intent;
    }

    private final Intent launchMenuItemCollection(in.swiggy.android.commons.utils.g0 uri, String deeplinkString) {
        String string;
        Application mApp = getMApp();
        this.kClassProvider.getClass();
        Intent intent = new Intent(mApp, (Class<?>) MenuV2Activity.class);
        intent.putExtra("landingActivity", "menu");
        intent.putExtra("launchReferrer", deeplinkString);
        intent.putExtra("collection_id", getCollectionId(uri));
        String strA = uri.a(QUERY_PARAM_IS_PROMOTED);
        intent.putExtra(QUERY_PARAM_IS_PROMOTED, strA != null ? Boolean.valueOf(Boolean.parseBoolean(strA)) : null);
        String strA2 = uri.a(QUERY_PARAM_REST_ID);
        if (strA2 == null || (string = StringsKt.u0(strA2).toString()) == null) {
            string = "";
        }
        intent.putExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, string);
        return intent;
    }

    private final String resolveCartScopeForCollectionDeeplink(Intent intent, Uri uri, FlowContext flowContext) {
        Object next;
        Object obj = null;
        if (Intrinsics.e(flowContext != null ? flowContext.getType() : null, CTAData.TYPE_PREORDER)) {
            return MroCartScope.PREORDER.getScopeValue();
        }
        Iterator it = kotlin.sequences.s.l(kotlin.sequences.s.g(kotlin.collections.x.r(new String[]{intent.getStringExtra("extra_mro_cart_scope"), uri.getQueryParameter("extra_mro_cart_scope"), uri.getQueryParameter("scope")})), new AnonymousClass1(MroCartScope.INSTANCE)).iterator();
        do {
            androidx.core.view.f0 f0Var = (androidx.core.view.f0) it;
            if (f0Var.hasNext()) {
                next = f0Var.next();
            }
            return (String) obj;
        } while (MroCartScope.INSTANCE.fromScopeValue((String) next) == null);
        obj = next;
        return (String) obj;
    }

    public static /* synthetic */ String resolveCartScopeForCollectionDeeplink$default(CollectionLinkProcessor collectionLinkProcessor, Intent intent, Uri uri, FlowContext flowContext, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            flowContext = null;
        }
        return collectionLinkProcessor.resolveCartScopeForCollectionDeeplink(intent, uri, flowContext);
    }

    @NotNull
    public final Intent createXmlCollectionIntent(@NotNull String deeplinkString) {
        deeplinkString.getClass();
        in.swiggy.android.commons.utils.g0 g0Var = new in.swiggy.android.commons.utils.g0(deeplinkString);
        if (isFavouritesOrHiddenHost(g0Var.f31972c)) {
            return launchFavouritesOrHiddenCollection(g0Var, deeplinkString);
        }
        String strA = g0Var.a(QUERY_PARAM_REST_ID);
        return (strA == null || strA.length() == 0) ? launchCollectionV2(g0Var, deeplinkString) : launchMenuItemCollection(g0Var, deeplinkString);
    }

    @NotNull
    public final String getCollectionId(@NotNull in.swiggy.android.commons.utils.g0 uri) {
        uri.getClass();
        String collectionIdOrNull = getCollectionIdOrNull(uri);
        return collectionIdOrNull == null ? "" : collectionIdOrNull;
    }

    @NotNull
    public final dagger.a getFeatureFlags() {
        return this.featureFlags;
    }

    @NotNull
    public final String getHost(@NotNull in.swiggy.android.commons.utils.g0 uri) {
        uri.getClass();
        if (uri.f31975f) {
            return uri.f31972c;
        }
        return isWebCollectionV2(uri) ? "collectionV2" : "collection";
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[LOOP:0: B:22:0x005b->B:38:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0040, please report this as an issue */
    @Override // in.swiggy.android.deeplink.f
    public in.swiggy.android.deeplink.e getInPlaceDeepLinkRoute(@NotNull in.swiggy.android.deeplink.g request) {
        String str;
        f fVar;
        Iterator<T> it;
        LandingCollectionRoute landingCollectionRouteB;
        request.getClass();
        in.swiggy.android.commons.utils.g0 g0Var = new in.swiggy.android.commons.utils.g0(request.a());
        String str2 = g0Var.f31972c;
        boolean zIsFavouritesHost = isFavouritesHost(str2);
        boolean zIsHiddenHost = isHiddenHost(str2);
        if (zIsFavouritesHost || zIsHiddenHost) {
            if (zIsFavouritesHost && !zIsHiddenHost) {
                String collectionIdOrNull = getCollectionIdOrNull(g0Var);
                str = collectionIdOrNull != null ? collectionIdOrNull : "";
            }
            fVar = new f(g0Var, request.a(), str, zIsFavouritesHost, zIsHiddenHost, null, null, false, request.b(), 224);
            it = this.composeNavigationDelegates.iterator();
            while (it.hasNext()) {
                j0 j0Var = (j0) ((e) it.next());
                j0Var.getClass();
                if (kotlin.text.x.q(j0.d(fVar.g(), "flag_no_history"), "true", true) && (landingCollectionRouteB = j0Var.b(fVar)) != null) {
                    in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                    com.swiggy.gandalf.widgets.v2.h.A("", "compose-collection");
                } else {
                    landingCollectionRouteB = null;
                }
                if (landingCollectionRouteB != null) {
                    return landingCollectionRouteB;
                }
            }
        } else {
            HttpUrl httpUrl = g0Var.b;
            String strQueryParameter = httpUrl != null ? httpUrl.queryParameter(QUERY_PARAM_REST_ID) : null;
            if (strQueryParameter == null || strQueryParameter.length() == 0) {
                if (zIsFavouritesHost) {
                    fVar = new f(g0Var, request.a(), str, zIsFavouritesHost, zIsHiddenHost, null, null, false, request.b(), 224);
                    it = this.composeNavigationDelegates.iterator();
                    while (it.hasNext()) {
                        j0 j0Var2 = (j0) ((e) it.next());
                        j0Var2.getClass();
                        if (kotlin.text.x.q(j0.d(fVar.g(), "flag_no_history"), "true", true)) {
                            landingCollectionRouteB = null;
                        } else {
                            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                            com.swiggy.gandalf.widgets.v2.h.A("", "compose-collection");
                        }
                        if (landingCollectionRouteB != null) {
                            return landingCollectionRouteB;
                        }
                    }
                } else {
                    fVar = new f(g0Var, request.a(), str, zIsFavouritesHost, zIsHiddenHost, null, null, false, request.b(), 224);
                    it = this.composeNavigationDelegates.iterator();
                    while (it.hasNext()) {
                        j0 j0Var3 = (j0) ((e) it.next());
                        j0Var3.getClass();
                        if (kotlin.text.x.q(j0.d(fVar.g(), "flag_no_history"), "true", true)) {
                            landingCollectionRouteB = null;
                        } else {
                            in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
                            com.swiggy.gandalf.widgets.v2.h.A("", "compose-collection");
                        }
                        if (landingCollectionRouteB != null) {
                            return landingCollectionRouteB;
                        }
                    }
                }
            }
        }
        return null;
    }

    @NotNull
    public final in.swiggy.android.commoninterfaces.a getKClassProvider() {
        return this.kClassProvider;
    }

    @NotNull
    public final in.swiggy.android.repositories.interfaces.b getXpExperimentContext() {
        return this.xpExperimentContext;
    }

    public final boolean isCollectionV2(@NotNull in.swiggy.android.commons.utils.g0 uri) {
        uri.getClass();
        return uri.f31975f ? Intrinsics.e(uri.f31972c, "collectionV2") : isWebCollectionV2(uri);
    }

    public final boolean isWebCollectionV2(@NotNull in.swiggy.android.commons.utils.g0 uri) {
        uri.getClass();
        String strA = uri.a("type");
        if (com.bumptech.glide.d.d0(strA)) {
            return Intrinsics.e(strA != null ? StringsKt.u0(strA).toString() : null, QUERY_COLLECTION_TYPE_V2);
        }
        return false;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            return new Intent(getMApp(), (Class<?>) HomeActivity.class);
        }
        in.swiggy.android.commons.utils.g0 g0Var = new in.swiggy.android.commons.utils.g0(dataString);
        if (isFavouritesOrHiddenHost(g0Var.f31972c)) {
            Intent intentCreateComposeIntent = createComposeIntent(g0Var, dataString, intent);
            return intentCreateComposeIntent != null ? intentCreateComposeIntent : launchFavouritesOrHiddenCollection(g0Var, dataString);
        }
        String strA = g0Var.a(QUERY_PARAM_REST_ID);
        if (strA != null && strA.length() != 0) {
            return launchMenuItemCollection(g0Var, dataString);
        }
        Intent intentCreateComposeIntent2 = createComposeIntent(g0Var, dataString, intent);
        return intentCreateComposeIntent2 != null ? intentCreateComposeIntent2 : launchCollectionV2(g0Var, dataString);
    }

    public CollectionLinkProcessor(CommonAppApplication commonAppApplication, ICollectionLinkResolver iCollectionLinkResolver, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commoninterfaces.a aVar, dagger.a aVar2, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(commonAppApplication, iCollectionLinkResolver, bVar, aVar, aVar2, (i2 & 32) != 0 ? EmptySet.f87282a : set);
    }
}

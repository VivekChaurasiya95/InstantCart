package in.swiggy.android.deeplinks.processor;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.SearchActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.deeplinks.resolver.interfaces.IExploreLinkResolver;
import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B7\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020\u00182\u0006\u0010+\u001a\u00020'2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\u00132\u0006\u0010(\u001a\u00020'2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b3\u00104R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b6\u00107R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00108¨\u00069"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ExploreLinkProcessor;", "Lin/swiggy/android/deeplinks/processor/HomeTabBaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IExploreLinkResolver;", "Lin/swiggy/android/deeplink/f;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "exploreLinkResolver", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Ljava/util/Optional;", "Lin/swiggy/android/commonapp/navigator/k;", "searchLaunchIntentProvider", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IExploreLinkResolver;Ldagger/a;Ljava/util/Optional;)V", "Landroid/net/Uri;", "uri", "", "action", "Landroid/os/Bundle;", "extras", "Lin/swiggy/android/commonapp/navigator/l;", "createSearchRequest", "(Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Lin/swiggy/android/commonapp/navigator/l;", "", "logPageLoadStart", "(Landroid/net/Uri;)V", "data", "getBundle", "(Landroid/net/Uri;Landroid/os/Bundle;)Landroid/os/Bundle;", "Lin/swiggy/android/commonapp_kit/interfaces/a;", "", "getLaunchFlags", "(Lin/swiggy/android/commonapp_kit/interfaces/a;Landroid/net/Uri;)Ljava/lang/Integer;", "Lin/swiggy/android/deeplink/g;", "request", "Lin/swiggy/android/deeplink/e;", "getInPlaceDeepLinkRoute", "(Lin/swiggy/android/deeplink/g;)Lin/swiggy/android/deeplink/e;", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "", "isRedirectionIssueFixed", "()Z", "getIntentForHomeActivity", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)Landroid/os/Bundle;", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", "Ljava/util/Optional;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExploreLinkProcessor extends HomeTabBaseLinkProcessor<IExploreLinkResolver> implements in.swiggy.android.deeplink.f {
    public static final int $stable = 8;

    @NotNull
    private final dagger.a featureFlags;

    @NotNull
    private final Optional<in.swiggy.android.commonapp.navigator.k> searchLaunchIntentProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExploreLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IExploreLinkResolver iExploreLinkResolver, @NotNull dagger.a aVar, @NotNull Optional<in.swiggy.android.commonapp.navigator.k> optional) {
        super(commonAppApplication, iExploreLinkResolver);
        commonAppApplication.getClass();
        iExploreLinkResolver.getClass();
        aVar.getClass();
        optional.getClass();
        this.featureFlags = aVar;
        this.searchLaunchIntentProvider = optional;
    }

    private final in.swiggy.android.commonapp.navigator.l createSearchRequest(Uri uri, String action, Bundle extras) {
        Integer launchFlags = getLaunchFlags(getApplication(), uri);
        in.swiggy.android.commonapp.navigator.l lVar = new in.swiggy.android.commonapp.navigator.l(getBundle(uri, extras), action, uri, launchFlags != null ? launchFlags.intValue() : 0, 16);
        lVar.c(((CommonAppApplication) getApplication()).m());
        return lVar;
    }

    public static /* synthetic */ in.swiggy.android.commonapp.navigator.l createSearchRequest$default(ExploreLinkProcessor exploreLinkProcessor, Uri uri, String str, Bundle bundle, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            bundle = null;
        }
        return exploreLinkProcessor.createSearchRequest(uri, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0202  */
    /* JADX WARN: Code duplicated, block: B:111:0x020e  */
    /* JADX WARN: Code duplicated, block: B:144:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX WARN: Code duplicated, block: B:56:0x011d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:82:0x0193  */
    /* JADX WARN: Code duplicated, block: B:84:0x0199  */
    /* JADX WARN: Code duplicated, block: B:85:0x019d  */
    private final Bundle getBundle(Uri data, Bundle extras) {
        String str;
        String queryParameter;
        boolean z;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String queryParameter10;
        String queryParameter11;
        String queryParameter12;
        String queryParameter13;
        String queryParameter14;
        String queryParameter15;
        String queryParameter16;
        String queryParameter17;
        String queryParameter18;
        String queryParameter19;
        String str2 = null;
        String string = data != null ? data.toString() : null;
        String string2 = extras != null ? extras.getString("actions.fulfillment.extra.ACTION_TOKEN") : null;
        Uri uri = Uri.parse(string);
        Bundle bundle = extras != null ? new Bundle(extras) : new Bundle();
        bundle.putString("landingActivity", "explore");
        bundle.putString("deeplink_uri", string);
        bundle.putString("launchReferrer", string);
        bundle.putString("actions.fulfillment.extra.ACTION_TOKEN", string2);
        String str3 = "query";
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("query"))) {
            queryParameter = uri.getQueryParameter("query");
        } else if (com.bumptech.glide.d.d0(uri.getQueryParameter("q"))) {
            queryParameter = uri.getQueryParameter("q");
        } else if (com.bumptech.glide.d.d0(uri.getQueryParameter("restaurant"))) {
            queryParameter = uri.getQueryParameter("restaurant");
        } else if (com.bumptech.glide.d.e0(uri.getQueryParameter(FirebaseAnalytics.Param.LOCATION))) {
            queryParameter = uri.getQueryParameter(FirebaseAnalytics.Param.LOCATION);
        } else {
            if (!com.bumptech.glide.d.d0(uri.getQueryParameter("dish"))) {
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("cuisine"))) {
                    queryParameter = uri.getQueryParameter("cuisine");
                } else {
                    str = null;
                }
                z = false;
                for (String str4 : kotlin.collections.a0.j(Labels.System.KEYBOARD, "show_submit_feedback", "show_submit_feedback_toast")) {
                    if (com.bumptech.glide.d.d0(uri.getQueryParameter(str4))) {
                        bundle.putBoolean(str4, uri.getBooleanQueryParameter(str4, false));
                        z = true;
                    }
                }
                if (str2 == null || z) {
                    str3 = str2;
                } else {
                    str = "";
                }
                if (str3 != null) {
                    bundle.putString(str3, str);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("trySpellCorrection")) && (queryParameter19 = uri.getQueryParameter("trySpellCorrection")) != null) {
                    bundle.putString("trySpellCorrection", queryParameter19);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("spellCorrection"))) {
                    bundle.putBoolean("spellCorrection", uri.getBooleanQueryParameter("spellCorrection", true));
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("ai_search"))) {
                    bundle.putBoolean("ai_search", uri.getBooleanQueryParameter("ai_search", false));
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("contextual_search_metadata")) && (queryParameter18 = uri.getQueryParameter("contextual_search_metadata")) != null) {
                    bundle.putString("contextual_search_metadata", queryParameter18);
                }
                queryParameter2 = uri.getQueryParameter("metadata");
                if (queryParameter2 != null) {
                    bundle.putString("metadata", queryParameter2);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("category")) && (queryParameter17 = uri.getQueryParameter("category")) != null) {
                    bundle.putString("category", queryParameter17);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("randomTrackingId")) && (queryParameter16 = uri.getQueryParameter("randomTrackingId")) != null) {
                    bundle.putString("randomTrackingId", queryParameter16);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("submitAction")) && (queryParameter15 = uri.getQueryParameter("submitAction")) != null) {
                    bundle.putString("submitAction", queryParameter15);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("screenSource"))) {
                    queryParameter14 = uri.getQueryParameter("screenSource");
                    if (queryParameter14 != null) {
                        bundle.putString("screenSource", queryParameter14);
                    }
                } else {
                    bundle.putString("screenSource", "food");
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("tabId")) && (queryParameter13 = uri.getQueryParameter("tabId")) != null) {
                    bundle.putString("tabId", queryParameter13);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("sortKey")) && (queryParameter12 = uri.getQueryParameter("sortKey")) != null) {
                    bundle.putString("sortKey", queryParameter12);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("requestedTabId")) && (queryParameter11 = uri.getQueryParameter("requestedTabId")) != null) {
                    bundle.putString("requestedTabId", queryParameter11);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("searchOperation")) && (queryParameter10 = uri.getQueryParameter("searchOperation")) != null) {
                    bundle.putString("searchOperation", queryParameter10);
                }
                queryParameter3 = uri.getQueryParameter("appliedFilters");
                if (queryParameter3 == null) {
                    queryParameter3 = uri.getQueryParameter("facets");
                }
                if (com.bumptech.glide.d.d0(queryParameter3)) {
                    bundle.putString("appliedFilters", queryParameter3);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("marketplace")) && (queryParameter9 = uri.getQueryParameter("marketplace")) != null) {
                    bundle.putString("marketplace", queryParameter9);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("metaMap")) && (queryParameter8 = uri.getQueryParameter("metaMap")) != null) {
                    bundle.putString("metaMap", queryParameter8);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("entityType")) && (queryParameter7 = uri.getQueryParameter("entityType")) != null) {
                    bundle.putString("entityType", queryParameter7);
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("autoSuggestLimit")) && (queryParameter6 = uri.getQueryParameter("autoSuggestLimit")) != null) {
                    bundle.putString("autoSuggestLimit", StringsKt.u0(queryParameter6).toString());
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("is_pre_search_xp_enabled")) && (queryParameter5 = uri.getQueryParameter("is_pre_search_xp_enabled")) != null) {
                    bundle.putBoolean("is_pre_search_xp_enabled", com.facebook.appevents.j.O(queryParameter5, false));
                }
                if (com.bumptech.glide.d.d0(uri.getQueryParameter("yPosition")) && (queryParameter4 = uri.getQueryParameter("yPosition")) != null) {
                    bundle.putInt("yPosition", Integer.parseInt(queryParameter4));
                }
                return bundle;
            }
            queryParameter = uri.getQueryParameter("dish");
        }
        str = queryParameter;
        str2 = "query";
        z = false;
        while (r0.hasNext()) {
            if (com.bumptech.glide.d.d0(uri.getQueryParameter(str4))) {
                bundle.putBoolean(str4, uri.getBooleanQueryParameter(str4, false));
                z = true;
            }
        }
        if (str2 == null) {
            str3 = str2;
        } else {
            str3 = str2;
        }
        if (str3 != null) {
            bundle.putString(str3, str);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("trySpellCorrection"))) {
            bundle.putString("trySpellCorrection", queryParameter19);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("spellCorrection"))) {
            bundle.putBoolean("spellCorrection", uri.getBooleanQueryParameter("spellCorrection", true));
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("ai_search"))) {
            bundle.putBoolean("ai_search", uri.getBooleanQueryParameter("ai_search", false));
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("contextual_search_metadata"))) {
            bundle.putString("contextual_search_metadata", queryParameter18);
        }
        queryParameter2 = uri.getQueryParameter("metadata");
        if (queryParameter2 != null) {
            bundle.putString("metadata", queryParameter2);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("category"))) {
            bundle.putString("category", queryParameter17);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("randomTrackingId"))) {
            bundle.putString("randomTrackingId", queryParameter16);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("submitAction"))) {
            bundle.putString("submitAction", queryParameter15);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("screenSource"))) {
            queryParameter14 = uri.getQueryParameter("screenSource");
            if (queryParameter14 != null) {
                bundle.putString("screenSource", queryParameter14);
            }
        } else {
            bundle.putString("screenSource", "food");
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("tabId"))) {
            bundle.putString("tabId", queryParameter13);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("sortKey"))) {
            bundle.putString("sortKey", queryParameter12);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("requestedTabId"))) {
            bundle.putString("requestedTabId", queryParameter11);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("searchOperation"))) {
            bundle.putString("searchOperation", queryParameter10);
        }
        queryParameter3 = uri.getQueryParameter("appliedFilters");
        if (queryParameter3 == null) {
            queryParameter3 = uri.getQueryParameter("facets");
        }
        if (com.bumptech.glide.d.d0(queryParameter3)) {
            bundle.putString("appliedFilters", queryParameter3);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("marketplace"))) {
            bundle.putString("marketplace", queryParameter9);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("metaMap"))) {
            bundle.putString("metaMap", queryParameter8);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("entityType"))) {
            bundle.putString("entityType", queryParameter7);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("autoSuggestLimit"))) {
            bundle.putString("autoSuggestLimit", StringsKt.u0(queryParameter6).toString());
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("is_pre_search_xp_enabled"))) {
            bundle.putBoolean("is_pre_search_xp_enabled", com.facebook.appevents.j.O(queryParameter5, false));
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("yPosition"))) {
            bundle.putInt("yPosition", Integer.parseInt(queryParameter4));
        }
        return bundle;
    }

    private final Integer getLaunchFlags(in.swiggy.android.commonapp_kit.interfaces.a mApp, Uri uri) {
        String queryParameter;
        String stringExtra;
        Activity activityM = mApp != null ? ((CommonAppApplication) mApp).m() : null;
        if (activityM instanceof SearchActivity) {
            Intent intent = ((SearchActivity) activityM).getIntent();
            String strK = (intent == null || (stringExtra = intent.getStringExtra("screenSource")) == null) ? null : x0.k(stringExtra);
            String strK2 = (uri == null || (queryParameter = uri.getQueryParameter("screenSource")) == null) ? null : x0.k(queryParameter);
            SearchEntryPoint searchEntryPoint = SearchEntryPoint.INSTAMART;
            if (!Intrinsics.e(strK, searchEntryPoint.getEntryPointName()) && Intrinsics.e(strK2, searchEntryPoint.getEntryPointName())) {
                return null;
            }
        }
        return 536870912;
    }

    private final void logPageLoadStart(Uri uri) {
        String str;
        String queryParameter = uri != null ? uri.getQueryParameter("screenSource") : null;
        if (Intrinsics.e(queryParameter, "dineout")) {
            str = "DO-SEARCH";
        } else {
            str = Intrinsics.e(queryParameter, "events") ? "events_search" : "explore";
        }
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("-", str);
    }

    @NotNull
    public final dagger.a getFeatureFlags() {
        return this.featureFlags;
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
        if (uri == null) {
            return null;
        }
        in.swiggy.android.commonapp.navigator.l lVarCreateSearchRequest$default = createSearchRequest$default(this, uri, "android.intent.action.VIEW", null, 4, null);
        in.swiggy.android.commonapp.navigator.k kVar3 = (in.swiggy.android.commonapp.navigator.k) in.swiggy.android.instamart_widgets.di.b.R(this.searchLaunchIntentProvider);
        if (kVar3 == null) {
            return null;
        }
        in.swiggy.android.commonapp.search.compose.routing.c cVar = (in.swiggy.android.commonapp.search.compose.routing.c) kVar3;
        lVarCreateSearchRequest$default.getClass();
        try {
            SearchRoute searchRouteB = cVar.b(lVarCreateSearchRequest$default, true);
            if (searchRouteB == null) {
                return null;
            }
            in.swiggy.android.commonapp.search.compose.routing.c.d(searchRouteB);
            return searchRouteB;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // in.swiggy.android.deeplinks.processor.HomeTabBaseLinkProcessor
    @NotNull
    public Bundle getIntentForHomeActivity(@NotNull Intent intent, @NotNull AppCompatActivity activity) {
        intent.getClass();
        activity.getClass();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("launchActivity", activity.getClass().getSimpleName());
        extras.putString("launchReferrer", intent.getStringExtra("launchReferrer"));
        return extras;
    }

    public final boolean isRedirectionIssueFixed() {
        String value = ((IFeatureFlags) this.featureFlags.get()).getValue("is_search_redirection_fix_enabled");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return com.facebook.appevents.j.O(value, false);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        logPageLoadStart(intent.getData());
        return org.slf4j.helpers.g.q(getMApp(), createSearchRequest(intent.getData(), intent.getAction(), intent.getExtras()), (in.swiggy.android.commonapp.navigator.k) in.swiggy.android.instamart_widgets.di.b.R(this.searchLaunchIntentProvider));
    }

    @Override // in.swiggy.android.deeplinks.processor.HomeTabBaseLinkProcessor, in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        boolean zIsRedirectionIssueFixed = isRedirectionIssueFixed();
        if (!(kc.n(childIntent) instanceof SearchRoute) && !zIsRedirectionIssueFixed) {
            if ((activity instanceof HomeActivity) || (activity instanceof DeepLinkActivity)) {
                super.renderTarget(childIntent, activity);
                return;
            } else {
                callSuperRenderTarget(childIntent, activity);
                return;
            }
        }
        childIntent.putExtra("launchActivity", activity.getClass().getSimpleName());
        childIntent.putExtra("launchReferrer", childIntent.getStringExtra("launchReferrer"));
        callSuperRenderTarget(childIntent, activity);
        if ((activity instanceof HomeActivity) && (kc.n(childIntent) instanceof SearchRoute)) {
            activity.setIntent(new Intent(activity, (Class<?>) HomeActivity.class));
        }
    }
}

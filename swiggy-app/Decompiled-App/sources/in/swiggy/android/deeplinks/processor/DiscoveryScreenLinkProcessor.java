package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.IDiscoveryScreenLinkResolver;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.v0;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00018BI\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u001b\u001a\u00020\u001a*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010/R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00103\u001a\u0004\b4\u00105R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106¨\u00069"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DiscoveryScreenLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDiscoveryScreenLinkResolver;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "discoveryLinkResolver", "Lin/swiggy/android/repositories/interfaces/b;", "xpExperimentContext", "Lin/swiggy/android/apputils/bottombar/d;", "dynamicBottomBarHelper", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Lin/swiggy/android/commoninterfaces/a;", "kClassProvider", "Lin/swiggy/android/commoninterfaces/d;", "buildConfigDataProvider", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IDiscoveryScreenLinkResolver;Lin/swiggy/android/repositories/interfaces/b;Lin/swiggy/android/apputils/bottombar/d;Ldagger/a;Lin/swiggy/android/commoninterfaces/a;Lin/swiggy/android/commoninterfaces/d;)V", "Landroid/content/Intent;", "", "deeplinkString", "Landroid/net/Uri;", "uri", "intent", "", "populateExtraParams", "(Landroid/content/Intent;Ljava/lang/String;Landroid/net/Uri;Landroid/content/Intent;)V", "", "isBotd", "(Landroid/content/Intent;)Z", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/repositories/interfaces/b;", "getXpExperimentContext", "()Lin/swiggy/android/repositories/interfaces/b;", "Lin/swiggy/android/apputils/bottombar/d;", "getDynamicBottomBarHelper", "()Lin/swiggy/android/apputils/bottombar/d;", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", "Lin/swiggy/android/commoninterfaces/a;", "getKClassProvider", "()Lin/swiggy/android/commoninterfaces/a;", "Lin/swiggy/android/commoninterfaces/d;", "Companion", "in/swiggy/android/deeplinks/processor/m", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoveryScreenLinkProcessor extends BaseLinkProcessor<IDiscoveryScreenLinkResolver> implements in.swiggy.android.deeplink.interfaces.d {
    public static final int $stable = 8;

    @NotNull
    public static final m Companion = new m();

    @NotNull
    public static final String QUERY_PARAM_OPEN_GIFTING_CART = "giftingCart";

    @NotNull
    private final in.swiggy.android.commoninterfaces.d buildConfigDataProvider;

    @NotNull
    private final in.swiggy.android.apputils.bottombar.d dynamicBottomBarHelper;

    @NotNull
    private final dagger.a featureFlags;

    @NotNull
    private final in.swiggy.android.commoninterfaces.a kClassProvider;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.b xpExperimentContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryScreenLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IDiscoveryScreenLinkResolver iDiscoveryScreenLinkResolver, @NotNull in.swiggy.android.repositories.interfaces.b bVar, @NotNull in.swiggy.android.apputils.bottombar.d dVar, @NotNull dagger.a aVar, @NotNull in.swiggy.android.commoninterfaces.a aVar2, @NotNull in.swiggy.android.commoninterfaces.d dVar2) {
        super(commonAppApplication, iDiscoveryScreenLinkResolver);
        commonAppApplication.getClass();
        iDiscoveryScreenLinkResolver.getClass();
        bVar.getClass();
        dVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        dVar2.getClass();
        this.xpExperimentContext = bVar;
        this.dynamicBottomBarHelper = dVar;
        this.featureFlags = aVar;
        this.kClassProvider = aVar2;
        this.buildConfigDataProvider = dVar2;
    }

    private final boolean isBotd(Intent intent) {
        String stringExtra = intent.getStringExtra("is_botd_flow");
        return stringExtra != null && com.facebook.appevents.j.O(stringExtra, false);
    }

    private final void populateExtraParams(Intent intent, String str, Uri uri, Intent intent2) {
        in.swiggy.android.discovery.b.J(intent, str);
        intent.putExtra(ComposeSessionReplayConstants.CSS.HEIGHT, uri.getQueryParameter(ComposeSessionReplayConstants.CSS.HEIGHT));
        intent.putExtra("is_botd_flow", uri.getQueryParameter("is_botd_flow"));
        intent.putExtra("is_fall_back_image", uri.getQueryParameter("is_fall_back_image"));
        intent.putExtra("launched_from_deeplink_activity", intent2.getBooleanExtra("launched_from_deeplink_activity", false));
        Bundle bundleExtra = intent2.getBundleExtra(DashWebLinkProcessor.BOTD_KEY);
        if (bundleExtra != null) {
            intent.putExtra(DashWebLinkProcessor.BOTD_KEY, bundleExtra);
        }
        intent.putExtra("parentData", intent2.getSerializableExtra("parentData"));
        intent.putExtra("businessLine", uri.getQueryParameter("businessLine"));
        intent.putExtra(QUERY_PARAM_OPEN_GIFTING_CART, uri.getBooleanQueryParameter(QUERY_PARAM_OPEN_GIFTING_CART, false));
        ArrayList<? extends Parcelable> parcelableArrayListExtra = intent2.getParcelableArrayListExtra("shared_file_uris_for_print");
        if (parcelableArrayListExtra != null) {
            intent.putParcelableArrayListExtra("shared_file_uris_for_print", parcelableArrayListExtra);
            Iterator<T> it = parcelableArrayListExtra.iterator();
            while (it.hasNext()) {
                intent.addFlags(1);
            }
        }
        if (intent2.getBooleanExtra("from_share", false)) {
            intent.putExtra("from_share", true);
        }
    }

    @NotNull
    public final in.swiggy.android.apputils.bottombar.d getDynamicBottomBarHelper() {
        return this.dynamicBottomBarHelper;
    }

    @NotNull
    public final dagger.a getFeatureFlags() {
        return this.featureFlags;
    }

    @NotNull
    public final in.swiggy.android.commoninterfaces.a getKClassProvider() {
        return this.kClassProvider;
    }

    @NotNull
    public final in.swiggy.android.repositories.interfaces.b getXpExperimentContext() {
        return this.xpExperimentContext;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String string;
        String queryParameter;
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            return new Intent(getMApp(), (Class<?>) HomeActivity.class);
        }
        Uri uri = Uri.parse(dataString);
        String queryParameter2 = uri.getQueryParameter("layout_type");
        boolean z = false;
        boolean z2 = this.dynamicBottomBarHelper.f() && Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.DINEOUT.getValue());
        boolean z3 = this.dynamicBottomBarHelper.g() && Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.INSTAMART.getValue());
        boolean z4 = Intrinsics.e(uri.getQueryParameter("force"), "true") && (queryParameter = uri.getQueryParameter("layout_type")) != null && queryParameter.equalsIgnoreCase(LayoutType.INSTAMART.getValue());
        boolean z5 = Intrinsics.e(queryParameter2, LayoutType.DINEOUT.getValue()) && Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.LANDING.getValue());
        boolean z6 = Intrinsics.e(queryParameter2, LayoutType.INSTAMART.getValue()) && Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.LANDING.getValue());
        Application mApp = getMApp();
        Object obj = this.featureFlags.get();
        obj.getClass();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj;
        in.swiggy.android.commoninterfaces.a aVar = this.kClassProvider;
        Serializable serializableExtra = intent.getSerializableExtra("parentData");
        String lowerCase = null;
        ArrayList arrayList = serializableExtra instanceof ArrayList ? (ArrayList) serializableExtra : null;
        this.buildConfigDataProvider.getClass();
        this.buildConfigDataProvider.getClass();
        Intent intentB = v0.b(mApp, iFeatureFlags, aVar, dataString, arrayList, false);
        if (intentB == null) {
            if (Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.LANDING.getValue()) && (z2 || z4 || z3 || z5 || z6)) {
                intentB = new Intent(getMApp(), (Class<?>) HomeActivity.class);
            } else {
                String queryParameter3 = uri.getQueryParameter("collectionComparisonRenderMode");
                if (queryParameter3 != null && (string = StringsKt.u0(queryParameter3).toString()) != null) {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                boolean zE = Intrinsics.e(lowerCase, "view");
                if (v0.d(dataString)) {
                    Object obj2 = this.featureFlags.get();
                    obj2.getClass();
                    if (v0.c((IFeatureFlags) obj2) && !zE) {
                        z = true;
                    }
                }
                if (!v0.e(dataString) && !z) {
                    String strConcat = "discovery-fragment-".concat(in.swiggy.android.discovery.f.b(dataString));
                    in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                    com.swiggy.gandalf.widgets.v2.h.A("", strConcat);
                }
                intentB = new Intent(getMApp(), (Class<?>) CollectionActivity.class);
            }
        }
        if (Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.COLLECTION.getValue())) {
            intentB.putExtra("landingActivity", "discovery_collection");
            intentB.putExtra("deeplink", dataString);
        }
        populateExtraParams(intentB, dataString, uri, intent);
        return intentB;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:81:0x0157 A[Catch: Exception -> 0x01a7, TryCatch #2 {Exception -> 0x01a7, blocks: (B:76:0x0144, B:78:0x0149, B:80:0x014f, B:83:0x0162, B:84:0x0165, B:87:0x016f, B:89:0x0175, B:92:0x017f, B:94:0x0185, B:98:0x0191, B:100:0x0197, B:81:0x0157), top: B:124:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0162 A[Catch: Exception -> 0x01a7, TryCatch #2 {Exception -> 0x01a7, blocks: (B:76:0x0144, B:78:0x0149, B:80:0x014f, B:83:0x0162, B:84:0x0165, B:87:0x016f, B:89:0x0175, B:92:0x017f, B:94:0x0185, B:98:0x0191, B:100:0x0197, B:81:0x0157), top: B:124:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x016f A[Catch: Exception -> 0x01a7, TryCatch #2 {Exception -> 0x01a7, blocks: (B:76:0x0144, B:78:0x0149, B:80:0x014f, B:83:0x0162, B:84:0x0165, B:87:0x016f, B:89:0x0175, B:92:0x017f, B:94:0x0185, B:98:0x0191, B:100:0x0197, B:81:0x0157), top: B:124:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0174  */
    /* JADX WARN: Code duplicated, block: B:91:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x017f A[Catch: Exception -> 0x01a7, TryCatch #2 {Exception -> 0x01a7, blocks: (B:76:0x0144, B:78:0x0149, B:80:0x014f, B:83:0x0162, B:84:0x0165, B:87:0x016f, B:89:0x0175, B:92:0x017f, B:94:0x0185, B:98:0x0191, B:100:0x0197, B:81:0x0157), top: B:124:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0184  */
    /* JADX WARN: Code duplicated, block: B:96:0x018d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0191 A[Catch: Exception -> 0x01a7, TryCatch #2 {Exception -> 0x01a7, blocks: (B:76:0x0144, B:78:0x0149, B:80:0x014f, B:83:0x0162, B:84:0x0165, B:87:0x016f, B:89:0x0175, B:92:0x017f, B:94:0x0185, B:98:0x0191, B:100:0x0197, B:81:0x0157), top: B:124:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0196  */
    @Override // in.swiggy.android.deeplink.interfaces.d
    @NotNull
    public Intent processWithSource(@NotNull String source, @NotNull Intent intent) {
        Intent intent2;
        Object obj;
        Iterator it;
        String str;
        String strT;
        Object obj2;
        String strQueryParameter;
        String strQueryParameter2;
        String strQueryParameter3;
        List<String> listPathSegments;
        String host;
        String str2 = "swiggy://";
        source.getClass();
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            return new Intent(getMApp(), (Class<?>) HomeActivity.class);
        }
        Uri uri = Uri.parse(dataString);
        if (!Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.GIFTING.getValue()) || !Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.LANDING.getValue())) {
            return process(intent);
        }
        if (source.equals("home") || source.equals("instamart")) {
            intent2 = new Intent(getMApp(), (Class<?>) CollectionActivity.class);
        } else {
            Iterator it2 = this.dynamicBottomBarHelper.b().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it2.next();
                try {
                    String link = ((BottomBarInfo) next).getCta().getLink();
                    String strSubstring = "";
                    if (link == null) {
                        link = "";
                    }
                    it = it2;
                    if (kotlin.text.x.x(link, str2, false)) {
                        try {
                            strT = kotlin.text.x.t(link, str2, "https://www.swiggy.com/", false);
                        } catch (Exception unused) {
                            str = str2;
                        }
                    } else if (kotlin.text.x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT = kotlin.text.x.t(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (kotlin.text.x.x(link, "toing://", false)) {
                        strT = kotlin.text.x.t(link, "toing://", "https://www.swiggy.com/", false);
                    } else {
                        strT = kotlin.text.x.x(link, "instamart://", false) ? kotlin.text.x.t(link, "instamart://", "https://www.swiggy.com/", false) : link;
                    }
                    HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
                    if (kotlin.text.x.x(link, str2, false) || kotlin.text.x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(link, "instamart://", false) || kotlin.text.x.x(link, "swiggydiners://", false) || kotlin.text.x.x(link, "toing://", false)) {
                        try {
                            int length = link.length();
                            int iQ = StringsKt.Q(link, ':', 0, 6);
                            int i2 = iQ + 2;
                            if (length > i2) {
                                str = str2;
                                if (link.charAt(iQ + 1) == '/') {
                                    try {
                                        if (link.charAt(i2) == '/') {
                                            int i3 = iQ + 3;
                                            int i4 = i3;
                                            while (true) {
                                                if (i4 >= length) {
                                                    obj2 = next;
                                                    break;
                                                }
                                                char cCharAt = link.charAt(i4);
                                                obj2 = next;
                                                if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                                    break;
                                                    break;
                                                    break;
                                                    break;
                                                }
                                                i4++;
                                                next = obj2;
                                            }
                                            try {
                                                strSubstring = link.substring(i3, i4);
                                            } catch (Exception unused2) {
                                            }
                                        }
                                    } catch (Exception unused3) {
                                    }
                                }
                            } else {
                                str = str2;
                            }
                        } catch (Exception unused4) {
                        }
                        obj2 = next;
                    } else if (httpUrl == null || (host = httpUrl.getHost()) == null) {
                        str = str2;
                        obj2 = next;
                    } else {
                        str = str2;
                        obj2 = next;
                        strSubstring = host;
                    }
                    if (httpUrl != null) {
                        try {
                            httpUrl.query();
                            if (httpUrl != null || (listPathSegments = httpUrl.pathSegments()) == null) {
                                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                            } else {
                                new ArrayList(listPathSegments);
                            }
                            if (httpUrl != null) {
                                httpUrl.encodedPath();
                            }
                            if (strSubstring.equals("discovery")) {
                                if (httpUrl != null) {
                                    strQueryParameter = httpUrl.queryParameter("screen_type");
                                } else {
                                    strQueryParameter = null;
                                }
                                if (Intrinsics.e(strQueryParameter, "landing")) {
                                    if (httpUrl != null) {
                                        strQueryParameter2 = httpUrl.queryParameter("layout_type");
                                    } else {
                                        strQueryParameter2 = null;
                                    }
                                    if (Intrinsics.e(strQueryParameter2, "GIFTING")) {
                                        if (httpUrl != null) {
                                            strQueryParameter3 = httpUrl.queryParameter("excludeTab");
                                        } else {
                                            strQueryParameter3 = null;
                                        }
                                        if (!Intrinsics.e(strQueryParameter3, "true")) {
                                            obj = obj2;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        } catch (Exception unused5) {
                            continue;
                        }
                    } else {
                        if (httpUrl != null) {
                            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                        } else {
                            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                        }
                        if (httpUrl != null) {
                            httpUrl.encodedPath();
                        }
                        if (strSubstring.equals("discovery")) {
                            continue;
                        } else {
                            if (httpUrl != null) {
                                strQueryParameter = httpUrl.queryParameter("screen_type");
                            } else {
                                strQueryParameter = null;
                            }
                            if (Intrinsics.e(strQueryParameter, "landing")) {
                                continue;
                            } else {
                                if (httpUrl != null) {
                                    strQueryParameter2 = httpUrl.queryParameter("layout_type");
                                } else {
                                    strQueryParameter2 = null;
                                }
                                if (Intrinsics.e(strQueryParameter2, "GIFTING")) {
                                    continue;
                                } else {
                                    if (httpUrl != null) {
                                        strQueryParameter3 = httpUrl.queryParameter("excludeTab");
                                    } else {
                                        strQueryParameter3 = null;
                                    }
                                    if (!Intrinsics.e(strQueryParameter3, "true")) {
                                        obj = obj2;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused6) {
                    it = it2;
                }
                str2 = str;
                it2 = it;
            }
            if (obj != null) {
                intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
            } else {
                intent2 = new Intent(getMApp(), (Class<?>) CollectionActivity.class);
            }
        }
        populateExtraParams(intent2, dataString, uri, intent);
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        String className;
        childIntent.getClass();
        activity.getClass();
        if ((activity instanceof DeepLinkActivity) || (activity instanceof IMLauncherActivity)) {
            super.renderTarget(childIntent, activity);
            return;
        }
        ComponentName component = childIntent.getComponent();
        if (component == null || (className = component.getClassName()) == null) {
            className = "";
        }
        if (StringsKt.K(className, "HomeActivity", false)) {
            childIntent.addFlags(603979776);
        }
        if (isBotd(childIntent)) {
            activity.startActivity(childIntent, childIntent.getBundleExtra(DashWebLinkProcessor.BOTD_KEY));
        } else {
            activity.startActivity(childIntent);
        }
        if (childIntent.getBooleanExtra("addToBackStack", true)) {
            return;
        }
        activity.finish();
    }
}

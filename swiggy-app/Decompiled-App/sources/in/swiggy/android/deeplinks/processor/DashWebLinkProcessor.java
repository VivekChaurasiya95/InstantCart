package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.activities.SearchActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.interfaces.IDashWebLinkResolver;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001KB!\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R.\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b>\u0010?\u0012\u0004\bD\u0010E\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I¨\u0006L"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DashWebLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDashWebLinkResolver;", "Lin/swiggy/android/payment/behaviour/a;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "dashWebLinkResolver", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IDashWebLinkResolver;Landroid/content/SharedPreferences;)V", "Landroid/content/Intent;", "intent", "", "isBotd", "(Landroid/content/Intent;)Z", "Landroid/net/Uri;", "uri", "isInstamart", "isGenie", "Landroid/os/Bundle;", "intentExtras", "launchNewDashFlow", "(Landroid/net/Uri;ZZLandroid/os/Bundle;)Landroid/content/Intent;", "isStoresLinks", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Landroid/content/SharedPreferences;", "Lin/swiggy/android/apputils/bottombar/c;", "dashWebLinkProcessorUtils", "Lin/swiggy/android/apputils/bottombar/c;", "getDashWebLinkProcessorUtils", "()Lin/swiggy/android/apputils/bottombar/c;", "setDashWebLinkProcessorUtils", "(Lin/swiggy/android/apputils/bottombar/c;)V", "Lin/swiggy/android/commons/utils/a;", "appBuildDetails", "Lin/swiggy/android/commons/utils/a;", "getAppBuildDetails", "()Lin/swiggy/android/commons/utils/a;", "setAppBuildDetails", "(Lin/swiggy/android/commons/utils/a;)V", "Lin/swiggy/android/swiggylynx/lynxdata/b;", "dashLynxData", "Lin/swiggy/android/swiggylynx/lynxdata/b;", "getDashLynxData", "()Lin/swiggy/android/swiggylynx/lynxdata/b;", "setDashLynxData", "(Lin/swiggy/android/swiggylynx/lynxdata/b;)V", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", "setFeatureFlags", "(Ldagger/a;)V", "getFeatureFlags$annotations", "()V", "isBrandOfTheDayEnabled$delegate", "Lkotlin/Lazy;", "isBrandOfTheDayEnabled", "()Z", "Companion", "in/swiggy/android/deeplinks/processor/i", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DashWebLinkProcessor extends BaseLinkProcessor<IDashWebLinkResolver> implements in.swiggy.android.payment.behaviour.a, in.swiggy.android.deeplink.interfaces.d {
    public static final int $stable = 8;

    @NotNull
    public static final String BOTD_KEY = "BOTD_OP";

    @NotNull
    public static final i Companion = new i();

    @NotNull
    private static final String HEADER_DASH_WEBVIEW_V2 = "x-websdk";

    @NotNull
    private static final String SWIGGY_SCHEMA = "www.swiggy.com";
    public in.swiggy.android.commons.utils.a appBuildDetails;
    public in.swiggy.android.swiggylynx.lynxdata.b dashLynxData;
    public in.swiggy.android.apputils.bottombar.c dashWebLinkProcessorUtils;
    public dagger.a featureFlags;

    /* JADX INFO: renamed from: isBrandOfTheDayEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isBrandOfTheDayEnabled;

    @NotNull
    private final SharedPreferences sharedPreferences;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashWebLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IDashWebLinkResolver iDashWebLinkResolver, @NotNull SharedPreferences sharedPreferences) {
        super(commonAppApplication, iDashWebLinkResolver);
        commonAppApplication.getClass();
        iDashWebLinkResolver.getClass();
        sharedPreferences.getClass();
        this.sharedPreferences = sharedPreferences;
        this.isBrandOfTheDayEnabled = LazyKt.lazy(new com.moengage.core.internal.data.reports.l(this, 24));
    }

    public static /* synthetic */ void getFeatureFlags$annotations() {
    }

    private final boolean isBotd(Intent intent) {
        String stringExtra = intent.getStringExtra("is_botd_flow");
        return stringExtra != null && com.facebook.appevents.j.O(stringExtra, false);
    }

    private final boolean isBrandOfTheDayEnabled() {
        return ((Boolean) this.isBrandOfTheDayEnabled.getF87262a()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isBrandOfTheDayEnabled_delegate$lambda$0(DashWebLinkProcessor dashWebLinkProcessor) {
        String value = ((IFeatureFlags) dashWebLinkProcessor.getFeatureFlags().get()).getValue("android_botd_enabled");
        if (value == null) {
            value = "true";
        }
        return com.facebook.appevents.j.O(value, false);
    }

    private final boolean isStoresLinks(Intent intent) {
        String dataString = intent.getDataString();
        Object objB = kotlin.jvm.internal.m.t().b(this.sharedPreferences.getString("dash_store_link_list", "[\"listing\", \"menu\", \"collection\"]"), new TypeToken<List<? extends String>>() { // from class: in.swiggy.android.deeplinks.processor.DashWebLinkProcessor$isStoresLinks$links$1
        }.getType());
        objB.getClass();
        for (String str : (ArrayList) objB) {
            if (dataString != null && StringsKt.K(dataString, str, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    private final Intent launchNewDashFlow(Uri uri, boolean isInstamart, boolean isGenie, Bundle intentExtras) {
        String strX;
        Object next;
        ArrayList arrayList;
        Object next2;
        Object next3;
        Context applicationContext = getMApp().getApplicationContext();
        applicationContext.getClass();
        init(applicationContext);
        Intent intent = new Intent(getMApp(), (Class<?>) LynxActivity.class);
        int i2 = 0;
        boolean z = intentExtras != null && intentExtras.getBoolean("shouldRefresh");
        i iVar = Companion;
        in.swiggy.android.swiggylynx.lynxdata.b dashLynxData = getDashLynxData();
        iVar.getClass();
        uri.getClass();
        dashLynxData.getClass();
        String path = uri.getPath();
        if (kotlin.text.x.q(path, "/swiggy-genie", false) || (path != null && StringsKt.T(path))) {
            path = "/go";
        }
        if (path == null) {
            strX = "";
        } else if ((path.length() > 0 ? path : null) != null) {
            String host = uri.getHost();
            strX = (host == null || !StringsKt.K(host, SWIGGY_SCHEMA, false)) ? StringsKt.X(StringsKt.X(path, RemoteSettings.FORWARD_SLASH_STRING), "stores") : StringsKt.X(path, RemoteSettings.FORWARD_SLASH_STRING);
            String encodedQuery = uri.getEncodedQuery();
            if (encodedQuery != null) {
                strX = com.airbnb.lottie.compose.a.l(strX, !com.bumptech.glide.d.a0(encodedQuery) ? "?".concat(encodedQuery) : "");
            }
        } else {
            strX = "";
        }
        String strM0 = StringsKt.m0(strX, "?", strX);
        ArrayList arrayList2 = new ArrayList();
        for (String str : StringsKt__StringsKt.split$default(StringsKt.j0(strX, "?", strX), new String[]{"&"}, false, 0, 6, null)) {
            int i3 = i2;
            char[] cArr = new char[1];
            cArr[i3] = '=';
            List listD0 = StringsKt.d0(str, cArr);
            if (listD0.size() == 2) {
                arrayList2.add(new Pair(listD0.get(i3), listD0.get(1)));
            }
            i2 = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        Iterator it = arrayList3.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((Pair) next).f87263a, "addressId"));
        Pair pair = (Pair) next;
        String str2 = pair != null ? (String) pair.b : null;
        if (pair != null) {
            arrayList3.remove(pair);
        }
        Iterator it2 = arrayList3.iterator();
        while (true) {
            if (!it2.hasNext()) {
                arrayList = arrayList3;
                next2 = null;
                break;
            }
            next2 = it2.next();
            arrayList = arrayList3;
            if (Intrinsics.e(((Pair) next2).f87263a, "lat")) {
                break;
            }
            arrayList3 = arrayList;
        }
        boolean z2 = next2 != null;
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            Iterator it4 = it3;
            if (Intrinsics.e(((Pair) next3).f87263a, "lng")) {
                break;
            }
            it3 = it4;
        }
        String strK = (z2 && (next3 != null)) ? "" : com.payu.otpparser.d.K(dashLynxData.b);
        String strB0 = CollectionsKt.b0(arrayList, "&", null, null, new in.swiggy.android.referral.c(27), 30);
        if (!StringsKt.T(strB0)) {
            strK = !StringsKt.T(strK) ? defpackage.w.m(strB0, "&", strK) : strB0;
        }
        in.swiggy.android.dependencyconfig.b bVar = (in.swiggy.android.dependencyconfig.b) dashLynxData.f64849a;
        SharedPreferences sharedPreferences = bVar.f41465a;
        bVar.b.getClass();
        String string = sharedPreferences.getString("dash_endpoint", "https://stores.swiggy.com");
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(dashLynxData.a(com.payu.otpparser.d.M(defpackage.w.m(string != null ? string : "", RemoteSettings.FORWARD_SLASH_STRING, strM0), strK, com.payu.otpparser.d.Q(dashLynxData.f64850c)), str2, z), false, null, null, null, null, null, 126).b());
        intent.putExtra("isInstamart", isInstamart);
        intent.putExtra("deeplink", uri.toString());
        if (isBrandOfTheDayEnabled()) {
            intent.putExtra(ComposeSessionReplayConstants.CSS.HEIGHT, uri.getQueryParameter(ComposeSessionReplayConstants.CSS.HEIGHT));
            intent.putExtra("is_botd_flow", uri.getQueryParameter("is_botd_flow"));
            intent.putExtra("is_fall_back_image", uri.getQueryParameter("is_fall_back_image"));
        }
        if (isInstamart) {
            intent.putExtra("landingActivity", "instamart");
        } else if (isGenie) {
            intent.putExtra("isGenie", isGenie);
            intent.putExtra("landingActivity", "genie");
        } else {
            intent.putExtra("landingActivity", "lynx");
        }
        if (Intrinsics.e(uri.getQueryParameter("isQuicks"), "true")) {
            intent.putExtra("isQuicks", true);
        }
        if (Intrinsics.e(uri.getQueryParameter("show_generic_loader"), "true")) {
            intent.putExtra("show_generic_loader", true);
        }
        intent.putExtra("show_dash_loaders", true);
        if (intentExtras != null) {
            intent.putExtras(intentExtras);
        }
        Application mApp = getMApp();
        CommonAppApplication commonAppApplication = mApp instanceof CommonAppApplication ? (CommonAppApplication) mApp : null;
        if (((commonAppApplication != null ? commonAppApplication.m() : null) instanceof SearchActivity) && Intrinsics.e(uri.getQueryParameter("keep_back_stack"), "true")) {
            return intent;
        }
        intent.addFlags(67108864);
        return intent;
    }

    public static /* synthetic */ Intent launchNewDashFlow$default(DashWebLinkProcessor dashWebLinkProcessor, Uri uri, boolean z, boolean z2, Bundle bundle, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            bundle = null;
        }
        return dashWebLinkProcessor.launchNewDashFlow(uri, z, z2, bundle);
    }

    @NotNull
    public final in.swiggy.android.commons.utils.a getAppBuildDetails() {
        in.swiggy.android.commons.utils.a aVar = this.appBuildDetails;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    @NotNull
    public final in.swiggy.android.swiggylynx.lynxdata.b getDashLynxData() {
        in.swiggy.android.swiggylynx.lynxdata.b bVar = this.dashLynxData;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("dashLynxData");
        throw null;
    }

    @NotNull
    public final in.swiggy.android.apputils.bottombar.c getDashWebLinkProcessorUtils() {
        in.swiggy.android.apputils.bottombar.c cVar = this.dashWebLinkProcessorUtils;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("dashWebLinkProcessorUtils");
        throw null;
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

    @Override // in.swiggy.android.payment.behaviour.a
    public /* bridge */ void init(@NotNull Context context) {
        super.init(context);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri data = intent.getData();
        String dataString = intent.getDataString();
        getDashWebLinkProcessorUtils().getClass();
        if (in.swiggy.android.apputils.bottombar.c.c(dataString, "instamart") && data != null && "true".equals(this.sharedPreferences.getString("enable_dash_instamart", "true"))) {
            return launchNewDashFlow(data, true, false, intent.getExtras());
        }
        if (isStoresLinks(intent) && data != null && "true".equals(this.sharedPreferences.getString("enable_dash_stores", "true"))) {
            return launchNewDashFlow$default(this, data, false, false, null, 8, null);
        }
        getDashWebLinkProcessorUtils().getClass();
        if (in.swiggy.android.apputils.bottombar.c.c(dataString, "go") && data != null && "true".equals(this.sharedPreferences.getString("enable_dash_genie_v2", "true"))) {
            return launchNewDashFlow$default(this, data, false, true, null, 8, null);
        }
        getDashWebLinkProcessorUtils().getClass();
        if (in.swiggy.android.apputils.bottombar.c.c(dataString, "order-anything") && data != null && "true".equals(this.sharedPreferences.getString("enable_dash_genie_v2", "true"))) {
            return launchNewDashFlow$default(this, data, false, true, null, 8, null);
        }
        getDashWebLinkProcessorUtils().getClass();
        if (in.swiggy.android.apputils.bottombar.c.c(dataString, "genie/onboarding") && data != null && "true".equals(this.sharedPreferences.getString("enable_dash_genie_v2", "true"))) {
            return launchNewDashFlow$default(this, data, false, true, null, 8, null);
        }
        getDashWebLinkProcessorUtils().getClass();
        if (in.swiggy.android.apputils.bottombar.c.c(dataString, "kyc") && data != null) {
            return launchNewDashFlow$default(this, data, false, false, null, 8, null);
        }
        if (data == null) {
            data = Uri.EMPTY;
        }
        data.getClass();
        return launchNewDashFlow$default(this, data, false, false, null, 8, null);
    }

    @Override // in.swiggy.android.deeplink.interfaces.d
    @NotNull
    public Intent processWithSource(@NotNull String source, @NotNull Intent intent) {
        source.getClass();
        intent.getClass();
        Intent intentProcess = process(intent);
        intentProcess.putExtra("source_screen", source);
        return intentProcess;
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
        if (isBotd(childIntent) && isBrandOfTheDayEnabled()) {
            activity.startActivityForResult(childIntent, 1201, childIntent.getBundleExtra(BOTD_KEY));
        } else {
            activity.startActivityForResult(childIntent, 1201);
        }
    }

    public final void setAppBuildDetails(@NotNull in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.appBuildDetails = aVar;
    }

    public final void setDashLynxData(@NotNull in.swiggy.android.swiggylynx.lynxdata.b bVar) {
        bVar.getClass();
        this.dashLynxData = bVar;
    }

    public final void setDashWebLinkProcessorUtils(@NotNull in.swiggy.android.apputils.bottombar.c cVar) {
        cVar.getClass();
        this.dashWebLinkProcessorUtils = cVar;
    }

    public final void setFeatureFlags(@NotNull dagger.a aVar) {
        aVar.getClass();
        this.featureFlags = aVar;
    }
}

package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IDinersLinkResolver;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0019\u0010\u001aR.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DinersLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDinersLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "dinersLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IDinersLinkResolver;)V", "", "deepLink", "screenName", "Landroid/content/Intent;", "routeDeepLink", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "childIntent", "getAdditionalBackStackIntent", "(Landroid/content/Intent;)Landroid/content/Intent;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "intent", Labels.HyperSdk.PROCESS, "dataString", "parseSeoUrl", "(Ljava/lang/String;)Ljava/lang/String;", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", "setFeatureFlags", "(Ldagger/a;)V", "getFeatureFlags$annotations", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersLinkProcessor extends BaseLinkProcessor<IDinersLinkResolver> {
    public static final int $stable = 8;
    public dagger.a featureFlags;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinersLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IDinersLinkResolver iDinersLinkResolver) {
        super(swiggyApplication, iDinersLinkResolver);
        swiggyApplication.getClass();
        iDinersLinkResolver.getClass();
    }

    public static /* synthetic */ void getFeatureFlags$annotations() {
    }

    private final Intent routeDeepLink(String deepLink, String screenName) {
        if (Intrinsics.e(screenName, "details") || in.swiggy.android.discovery.services.b0.L(deepLink)) {
            Object obj = getFeatureFlags().get();
            obj.getClass();
            Intent intent = new Intent(getMApp(), (Class<?>) DineoutRestaurantDetailActivity.class);
            if (deepLink == null) {
                deepLink = "";
            }
            intent.putExtra("deeplink", deepLink);
            intent.putExtra("landingActivity", "details");
            return intent;
        }
        if (!Intrinsics.e(screenName, "buydeal")) {
            return null;
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) CombinedInventoryActivity.class);
        if (deepLink == null) {
            deepLink = "";
        }
        intent2.putExtra("deeplink", deepLink);
        intent2.putExtra("landingActivity", "buydeal");
        intent2.addFlags(603979776);
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor
    public Intent getAdditionalBackStackIntent(@NotNull Intent childIntent) {
        childIntent.getClass();
        return in.swiggy.android.discovery.b.t(getMApp(), childIntent);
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

    @NotNull
    public final String parseSeoUrl(String dataString) {
        return in.swiggy.android.docombinedinventory.deeplink.a.a(dataString);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String dataString;
        String dataString2;
        intent.getClass();
        String dataString3 = intent.getDataString();
        if ((dataString3 == null || !StringsKt.K(dataString3, "https://www.swiggy.com/swiggy-diners", false)) && ((dataString = intent.getDataString()) == null || !StringsKt.K(dataString, "https://www.swiggy.com/swiggy-dineout", false))) {
            String dataString4 = intent.getDataString();
            dataString2 = (dataString4 == null || !kotlin.text.x.x(dataString4, "https://www.swiggy.com/restaurants", false)) ? intent.getDataString() : parseSeoUrl(intent.getDataString());
        } else {
            dataString2 = "swiggydiners://home";
        }
        Intent intentRouteDeepLink = routeDeepLink(dataString2, Uri.parse(dataString2).getAuthority());
        if (intentRouteDeepLink != null) {
            return intentRouteDeepLink;
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setData(Uri.parse(dataString2));
        intent2.putExtra("deeplink", dataString2);
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        if (Intrinsics.e(childIntent.getStringExtra("landingActivity"), "buydeal")) {
            childIntent.putExtra("launched_from_deeplink_activity", (activity instanceof DeepLinkActivity) || (activity instanceof IMLauncherActivity));
        }
        super.renderTarget(childIntent, activity);
    }

    public final void setFeatureFlags(@NotNull dagger.a aVar) {
        aVar.getClass();
        this.featureFlags = aVar;
    }
}

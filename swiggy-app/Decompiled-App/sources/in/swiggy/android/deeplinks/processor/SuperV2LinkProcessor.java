package in.swiggy.android.deeplinks.processor;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.ISuperV2LinkResolver;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010\"\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\"\u0010#R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SuperV2LinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISuperV2LinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "superV2LinkResolver", "Ldagger/a;", "Lin/swiggy/android/tejas/api/a;", "apiBaseUrl", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ISuperV2LinkResolver;Ldagger/a;)V", "Landroid/app/Activity;", "activity", "Landroid/content/Intent;", "childIntent", "", "launchActivityForResult", "(Landroid/app/Activity;Landroid/content/Intent;)V", "", PaymentConstants.URL, "Landroid/os/Bundle;", "getBundle", "(Ljava/lang/String;)Landroid/os/Bundle;", "getLynxBundle", "Landroidx/appcompat/app/AppCompatActivity;", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "makePayment", "lastMile", "lat", "lng", "getUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ldagger/a;", "", "shouldStartActivityForResult", "Z", "Companion", "in/swiggy/android/deeplinks/processor/i0", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuperV2LinkProcessor extends BaseLinkProcessor<ISuperV2LinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final i0 Companion = new i0();

    @NotNull
    public static final String LASTMILE = "&lastMile=";

    @NotNull
    public static final String LAT = "&lat=";

    @NotNull
    public static final String LNG = "&lng=";

    @NotNull
    private final dagger.a apiBaseUrl;
    private boolean shouldStartActivityForResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuperV2LinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ISuperV2LinkResolver iSuperV2LinkResolver, @NotNull dagger.a aVar) {
        super(swiggyApplication, iSuperV2LinkResolver);
        swiggyApplication.getClass();
        iSuperV2LinkResolver.getClass();
        aVar.getClass();
        this.apiBaseUrl = aVar;
    }

    private final Bundle getBundle(String url) {
        Uri uri = Uri.parse(url);
        Bundle bundleB = com.airbnb.lottie.compose.a.b("landingActivity", "super");
        String queryParameter = uri.getQueryParameter("makePayment");
        if (queryParameter != null) {
            bundleB.putBoolean("deeplink-make-payment-superv2", Boolean.parseBoolean(queryParameter));
        }
        return bundleB;
    }

    private final Bundle getLynxBundle(String url) {
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("makePayment");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("lastMile");
        String queryParameter3 = uri.getQueryParameter("lat");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        String queryParameter4 = uri.getQueryParameter("lng");
        return new in.swiggy.android.swiggylynx.ui.n(new LynxData(getUrl(queryParameter, queryParameter2, queryParameter3, queryParameter4 != null ? queryParameter4 : ""), false, 297, null, null, null, false, null, AnalyticsEvent.EVENT_TYPE_LIMIT, null), false, null, null, null, null, null, 126).b();
    }

    private final void launchActivityForResult(Activity activity, Intent childIntent) {
        activity.startActivityForResult(childIntent, 297);
    }

    @NotNull
    public final String getUrl(@NotNull String makePayment, String lastMile, @NotNull String lat, @NotNull String lng) {
        androidx.compose.ui.unit.a.u(makePayment, lat, lng);
        ((in.swiggy.android.dependencyconfig.b) ((in.swiggy.android.tejas.api.a) this.apiBaseUrl.get())).b.getClass();
        String strConcat = "https://www.swiggy.com/swiggy-super/?v2=true&makePayment=".concat(makePayment);
        if (lastMile != null) {
            strConcat = defpackage.w.m(strConcat, LASTMILE, lastMile);
        }
        return com.airbnb.lottie.compose.a.n(strConcat, LAT, lat, LNG, lng);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        this.shouldStartActivityForResult = false;
        String queryParameter = uri.getQueryParameter("makePayment");
        if (queryParameter != null && queryParameter.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            this.shouldStartActivityForResult = true;
        }
        if (uri.getQueryParameter(CTAData.TYPE_INTERNAL) != null) {
            Intent intent2 = new Intent(getMApp(), (Class<?>) LynxActivity.class);
            intent2.setAction(intent.getAction());
            intent2.setData(intent.getData());
            intent2.putExtras(getLynxBundle(intent.getDataString()));
            return intent2;
        }
        Intent intent3 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent3.setAction(intent.getAction());
        intent3.setData(intent.getData());
        intent3.putExtras(getBundle(intent.getDataString()));
        return intent3;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        if (this.shouldStartActivityForResult && (activity instanceof MvvmSwiggyBaseActivity)) {
            launchActivityForResult(activity, childIntent);
        } else {
            super.renderTarget(childIntent, activity);
        }
    }
}

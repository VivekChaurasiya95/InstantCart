package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SubscriptionPurchaseProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/SubscriptionPurchaseResolver;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "purchaseResolver", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/SubscriptionPurchaseResolver;Landroid/content/SharedPreferences;)V", "Landroid/content/Intent;", "getDefaultIntent", "()Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "Landroid/content/SharedPreferences;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SubscriptionPurchaseProcessor extends BaseLinkProcessor<SubscriptionPurchaseResolver> implements in.swiggy.android.deeplink.interfaces.d {
    public static final int $stable = 8;

    @NotNull
    private final SharedPreferences sharedPreferences;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscriptionPurchaseProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull SubscriptionPurchaseResolver subscriptionPurchaseResolver, @NotNull SharedPreferences sharedPreferences) {
        super(commonAppApplication, subscriptionPurchaseResolver);
        commonAppApplication.getClass();
        subscriptionPurchaseResolver.getClass();
        sharedPreferences.getClass();
        this.sharedPreferences = sharedPreferences;
    }

    private final Intent getDefaultIntent() {
        return new Intent(getMApp(), (Class<?>) HomeActivity.class);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        intent.getClass();
        Uri data = intent.getData();
        if (data == null || (queryParameter = data.getQueryParameter("quantity")) == null) {
            return getDefaultIntent();
        }
        Uri data2 = intent.getData();
        if (data2 == null || (queryParameter2 = data2.getQueryParameter(SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID)) == null) {
            return getDefaultIntent();
        }
        Uri data3 = intent.getData();
        if (data3 == null || (queryParameter3 = data3.getQueryParameter(SubscriptionPurchaseResolver.QUERY_PARAM_BL)) == null) {
            return getDefaultIntent();
        }
        String string = this.sharedPreferences.getString("web_payment_url", "");
        String str = string != null ? string : "";
        if (!com.google.android.play.core.appupdate.b.v0(str)) {
            str = "https://payments.swiggy.com";
        }
        LynxData lynxData = new LynxData(str, false, 0, p0.i(new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_BL, queryParameter3), new Pair("quantity", queryParameter), new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID, queryParameter2)), x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData()), null, false, null, 230, null);
        Intent intent2 = new Intent(getMApp(), (Class<?>) LynxActivity.class);
        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        return intent2;
    }

    @Override // in.swiggy.android.deeplink.interfaces.d
    @NotNull
    public Intent processWithSource(@NotNull String source, @NotNull Intent intent) {
        source.getClass();
        intent.getClass();
        return Intrinsics.e(source, "deeplink") ? getDefaultIntent() : process(intent);
    }
}

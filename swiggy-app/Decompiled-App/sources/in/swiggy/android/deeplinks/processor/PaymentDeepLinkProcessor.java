package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.PaymentDeepLinkResolver;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/PaymentDeepLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/PaymentDeepLinkResolver;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/CommonAppApplication;", Constants.APP_DIR, "Ldagger/a;", "Lin/swiggy/android/apputils/swiggymoneywallet/d;", "swiggyMoneyWalletUtil", "paymentDeepLinkResolver", "Lin/swiggy/android/commoninterfaces/l;", "webConstants", "<init>", "(Lin/swiggy/android/CommonAppApplication;Ldagger/a;Lin/swiggy/android/deeplinks/resolver/PaymentDeepLinkResolver;Ldagger/a;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "Ldagger/a;", "getWebConstants", "()Ldagger/a;", "setWebConstants", "(Ldagger/a;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PaymentDeepLinkProcessor extends BaseLinkProcessor<PaymentDeepLinkResolver> implements in.swiggy.android.deeplink.interfaces.d {
    public static final int $stable = 8;

    @NotNull
    private final dagger.a swiggyMoneyWalletUtil;

    @NotNull
    private dagger.a webConstants;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentDeepLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull dagger.a aVar, @NotNull PaymentDeepLinkResolver paymentDeepLinkResolver, @NotNull dagger.a aVar2) {
        super(commonAppApplication, paymentDeepLinkResolver);
        commonAppApplication.getClass();
        aVar.getClass();
        paymentDeepLinkResolver.getClass();
        aVar2.getClass();
        this.swiggyMoneyWalletUtil = aVar;
        this.webConstants = aVar2;
    }

    @NotNull
    public final dagger.a getWebConstants() {
        return this.webConstants;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        String string = uri.toString();
        string.getClass();
        String strValueOf = String.valueOf(uri.getHost());
        if (strValueOf.equals("swiggyMoneyKyc") || strValueOf.equals("swiggyMoneyV2")) {
            string = ((in.swiggy.android.apputils.swiggymoneywallet.d) this.swiggyMoneyWalletUtil.get()).a(((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) this.webConstants.get())).f50664k);
        }
        Bundle bundleB = com.airbnb.lottie.compose.a.b("landingActivity", "swiggyMoneyKyc");
        bundleB.putString("launchReferrer", intent.getDataString());
        bundleB.putString("WebviewActivity.loadUrl", com.bumptech.glide.d.e0(string) ? string : ((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) this.webConstants.get())).f50664k);
        bundleB.putString("WebviewActivity.endUrl", ((in.swiggy.android.feature.web.a) ((in.swiggy.android.commoninterfaces.l) this.webConstants.get())).f50665l);
        bundleB.putString("WebviewActivity.callerName", CallerContext.SWIGGY_PAY.getContext());
        Intent intent2 = new Intent(getMApp(), (Class<?>) LynxActivity.class);
        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(((in.swiggy.android.apputils.swiggymoneywallet.d) this.swiggyMoneyWalletUtil.get()).c(string), false, null, null, null, null, null, 126).b());
        return intent2;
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

    public final void setWebConstants(@NotNull dagger.a aVar) {
        aVar.getClass();
        this.webConstants = aVar;
    }
}

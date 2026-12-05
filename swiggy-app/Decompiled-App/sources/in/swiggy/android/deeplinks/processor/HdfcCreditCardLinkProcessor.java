package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.interfaces.IHdfcCreditCardLinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/deeplinks/processor/HdfcCreditCardLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IHdfcCreditCardLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "hdfcCreditCardLinkResolver", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Ldagger/a;", "Lin/swiggy/android/deeplink/c;", "deeplinkHandler", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IHdfcCreditCardLinkResolver;Lin/swiggy/android/commons/featureFlags/IFeatureFlags;Ldagger/a;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "Ldagger/a;", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HdfcCreditCardLinkProcessor extends BaseLinkProcessor<IHdfcCreditCardLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final dagger.a deeplinkHandler;

    @NotNull
    private final IFeatureFlags featureFlags;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HdfcCreditCardLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IHdfcCreditCardLinkResolver iHdfcCreditCardLinkResolver, @NotNull IFeatureFlags iFeatureFlags, @NotNull dagger.a aVar) {
        super(swiggyApplication, iHdfcCreditCardLinkResolver);
        swiggyApplication.getClass();
        iHdfcCreditCardLinkResolver.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        this.featureFlags = iFeatureFlags;
        this.deeplinkHandler = aVar;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        String value = this.featureFlags.getValue("hdfc_credit_card_deeplink");
        if (value == null) {
            value = "swiggy://webviewV2?pushScreen=true&webview_url=https://webviews.swiggy.com/orange-card/application_start/";
        }
        in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) this.deeplinkHandler.get();
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse(value));
        Intent intentB = cVar.b(intent2);
        return intentB == null ? new Intent() : intentB;
    }
}

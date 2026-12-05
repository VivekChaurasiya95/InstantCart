package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.deeplinks.resolver.interfaces.IGiftCardOrdersResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, d2 = {"Lin/swiggy/android/deeplinks/processor/GiftCardOrdersProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IGiftCardOrdersResolver;", "mApp", "Lin/swiggy/android/CommonAppApplication;", "giftCardOrdersResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IGiftCardOrdersResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "logPageLoadStart", "", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GiftCardOrdersProcessor extends BaseLinkProcessor<IGiftCardOrdersResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardOrdersProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IGiftCardOrdersResolver iGiftCardOrdersResolver) {
        super(commonAppApplication, iGiftCardOrdersResolver);
        commonAppApplication.getClass();
        iGiftCardOrdersResolver.getClass();
    }

    private final void logPageLoadStart() {
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("", "giftcard-details");
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        GiftCardOrdersRoute giftCardOrdersRouteG = k.a.G(intent.getDataString());
        logPageLoadStart();
        Intent intent2 = new Intent(getMApp(), (Class<?>) ComposeHostActivity.class);
        intent2.setFlags(67108864);
        intent2.putExtra("landingActivity", "giftcard-details");
        kc.r(intent2, giftCardOrdersRouteG);
        return intent2;
    }
}

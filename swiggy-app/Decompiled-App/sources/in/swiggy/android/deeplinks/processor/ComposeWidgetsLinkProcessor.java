package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.deeplinks.resolver.interfaces.IComposeWidgetsLinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ComposeWidgetsLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IComposeWidgetsLinkResolver;", Constants.APP_DIR, "Lin/swiggy/android/SwiggyApplication;", "resolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IComposeWidgetsLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposeWidgetsLinkProcessor extends BaseLinkProcessor<IComposeWidgetsLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeWidgetsLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IComposeWidgetsLinkResolver iComposeWidgetsLinkResolver) {
        super(swiggyApplication, iComposeWidgetsLinkResolver);
        swiggyApplication.getClass();
        iComposeWidgetsLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) ComposeHostActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        return intent2;
    }
}

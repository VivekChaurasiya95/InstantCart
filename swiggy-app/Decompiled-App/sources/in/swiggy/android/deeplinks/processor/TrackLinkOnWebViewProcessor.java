package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.ITrackLinkOnWebViewResolver;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/TrackLinkOnWebViewProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ITrackLinkOnWebViewResolver;", "mApp", "Lin/swiggy/android/CommonAppApplication;", "iTrackLinkOnWebViewResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ITrackLinkOnWebViewResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackLinkOnWebViewProcessor extends BaseLinkProcessor<ITrackLinkOnWebViewResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackLinkOnWebViewProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull ITrackLinkOnWebViewResolver iTrackLinkOnWebViewResolver) {
        super(commonAppApplication, iTrackLinkOnWebViewResolver);
        commonAppApplication.getClass();
        iTrackLinkOnWebViewResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = LynxData.DEFAULT_URL;
        }
        LynxData lynxData = new LynxData(dataString, false, 0, null, null, null, false, null, 254, null);
        Intent intent2 = new Intent(getMApp(), (Class<?>) LynxActivity.class);
        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        return intent2;
    }
}

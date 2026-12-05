package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.os.Bundle;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IDailyDeeplinkResolver;
import in.swiggy.android.feature.web.WebviewActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DailyDeeplinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDailyDeeplinkResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "dailyWebLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IDailyDeeplinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DailyDeeplinkProcessor extends BaseLinkProcessor<IDailyDeeplinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyDeeplinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IDailyDeeplinkResolver iDailyDeeplinkResolver) {
        super(swiggyApplication, iDailyDeeplinkResolver);
        swiggyApplication.getClass();
        iDailyDeeplinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Bundle bundle = new Bundle();
        Intent intent2 = new Intent(getMApp(), (Class<?>) WebviewActivity.class);
        bundle.putString("landingActivity", "daily");
        bundle.putString("WebviewActivity.callerName", CallerContext.OTHER.getContext());
        if (com.bumptech.glide.d.e0(intent.getDataString())) {
            bundle.putString("WebviewActivity.loadUrl", intent.getDataString());
        }
        intent2.putExtras(bundle);
        return intent2;
    }
}

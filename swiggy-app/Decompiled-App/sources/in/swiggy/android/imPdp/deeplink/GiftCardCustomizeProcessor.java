package in.swiggy.android.imPdp.deeplink;

import android.content.Intent;
import android.os.Bundle;
import androidx.camera.camera2.internal.t1;
import androidx.camera.core.impl.utils.p;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.perfmetrics.b;
import in.swiggy.android.perfmetrics.g;
import in.swiggy.android.perfmetrics.h;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/imPdp/deeplink/GiftCardCustomizeProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/imPdp/deeplink/IGiftCardCustomizeResolver;", "mApp", "Lin/swiggy/android/CommonAppApplication;", "giftCardCustomizeResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/imPdp/deeplink/IGiftCardCustomizeResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "instamart-pdp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GiftCardCustomizeProcessor extends BaseLinkProcessor<IGiftCardCustomizeResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardCustomizeProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IGiftCardCustomizeResolver iGiftCardCustomizeResolver) {
        super(commonAppApplication, iGiftCardCustomizeResolver);
        commonAppApplication.getClass();
        iGiftCardCustomizeResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParamsQ = p.Q(intent.getDataString());
        Bundle extras = intent.getExtras();
        Serializable serializable = extras != null ? extras.getSerializable("parentData") : null;
        GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParamsA = GiftCardCustomizationLaunchParams.a(giftCardCustomizationLaunchParamsQ, serializable instanceof ArrayList ? (ArrayList) serializable : null);
        b bVar = h.f62120a;
        h.b(new g("", "instamart/giftCustomize"));
        Intent intentD = t1.d(getMApp(), giftCardCustomizationLaunchParamsA);
        if (intentD == null) {
            return intent;
        }
        intentD.putExtra("landingActivity", "instamart/giftCustomize");
        return intentD;
    }
}

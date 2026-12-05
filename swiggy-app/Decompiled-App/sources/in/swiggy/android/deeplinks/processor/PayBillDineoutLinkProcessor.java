package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IPayBillDineoutLinkResolver;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/PayBillDineoutLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IPayBillDineoutLinkResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "payBillDineoutLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IPayBillDineoutLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillDineoutLinkProcessor extends BaseLinkProcessor<IPayBillDineoutLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IPayBillDineoutLinkResolver iPayBillDineoutLinkResolver) {
        super(swiggyApplication, iPayBillDineoutLinkResolver);
        swiggyApplication.getClass();
        iPayBillDineoutLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) PayBillDineoutActivity.class);
        intent2.putExtra("deeplink", dataString);
        intent2.putExtra("landingActivity", "pay");
        if (!StringsKt.T(dataString)) {
            intent2.setData(Uri.parse(dataString));
        }
        return intent2;
    }
}

package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IMenuRestInfoLinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/deeplinks/processor/MenuRestInfoLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IMenuRestInfoLinkResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "menuRestInfoLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IMenuRestInfoLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "getBundle", "Landroid/os/Bundle;", PaymentConstants.URL, "", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuRestInfoLinkProcessor extends BaseLinkProcessor<IMenuRestInfoLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuRestInfoLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IMenuRestInfoLinkResolver iMenuRestInfoLinkResolver) {
        super(swiggyApplication, iMenuRestInfoLinkResolver);
        swiggyApplication.getClass();
        iMenuRestInfoLinkResolver.getClass();
    }

    private final Bundle getBundle(String url) {
        Uri uri = Uri.parse(url);
        Bundle bundleB = com.airbnb.lottie.compose.a.b("landingActivity", "menuInfo");
        bundleB.putString("restId", uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID));
        bundleB.putString("menuTab", "info");
        bundleB.putString("launchReferrer", uri.toString());
        return bundleB;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(getBundle(intent.getDataString()));
        return intent2;
    }
}

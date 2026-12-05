package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.os.Bundle;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IEventDetailLinkResolver;
import in.swiggy.android.doeventdetail.ui.EventsDetailActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/EventsDetailLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IEventDetailLinkResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "eventDetailLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IEventDetailLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventsDetailLinkProcessor extends BaseLinkProcessor<IEventDetailLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventsDetailLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IEventDetailLinkResolver iEventDetailLinkResolver) {
        super(swiggyApplication, iEventDetailLinkResolver);
        swiggyApplication.getClass();
        iEventDetailLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) EventsDetailActivity.class);
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        intent2.putExtra("deeplink", dataString);
        if (intent.hasExtra("EDP_SHARED_VIEWS_IMAGE_URL")) {
            intent2.putExtra("EDP_SHARED_VIEWS_IMAGE_URL", intent.getStringExtra("EDP_SHARED_VIEWS_IMAGE_URL"));
        }
        Bundle bundleExtra = intent.getBundleExtra("EDP_TRANSITION_BUNDLE");
        if (bundleExtra != null) {
            intent2.putExtra("EDP_TRANSITION_BUNDLE", bundleExtra);
        }
        return intent2;
    }
}

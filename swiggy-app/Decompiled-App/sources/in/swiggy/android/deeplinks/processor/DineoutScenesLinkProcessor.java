package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.deeplinks.resolver.interfaces.IDineoutScenesLinkResolver;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DineoutScenesLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDineoutScenesLinkResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "dineoutScenesLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IDineoutScenesLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutScenesLinkProcessor extends BaseLinkProcessor<IDineoutScenesLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutScenesLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IDineoutScenesLinkResolver iDineoutScenesLinkResolver) {
        super(swiggyApplication, iDineoutScenesLinkResolver);
        swiggyApplication.getClass();
        iDineoutScenesLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) DineoutScenesActivity.class);
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        intent2.putExtra("deeplink", dataString);
        intent2.putExtra("landingActivity", "scenes");
        intent2.putExtra("layout_type", LayoutType.DINEOUT.getValue());
        intent2.addFlags(603979776);
        return intent2;
    }
}

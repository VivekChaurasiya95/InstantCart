package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IReorderOnSearchLinkResolver;
import in.swiggy.android.discovery.reorder.SearchOnReorderActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ReorderOnSearchLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IReorderOnSearchLinkResolver;", "application", "Lin/swiggy/android/SwiggyApplication;", "resolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IReorderOnSearchLinkResolver;)V", "getApplication", "()Lin/swiggy/android/SwiggyApplication;", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReorderOnSearchLinkProcessor extends BaseLinkProcessor<IReorderOnSearchLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final SwiggyApplication application;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReorderOnSearchLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IReorderOnSearchLinkResolver iReorderOnSearchLinkResolver) {
        super(swiggyApplication, iReorderOnSearchLinkResolver);
        swiggyApplication.getClass();
        iReorderOnSearchLinkResolver.getClass();
        this.application = swiggyApplication;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor
    @NotNull
    public final SwiggyApplication getApplication() {
        return this.application;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        return new Intent(this.application, (Class<?>) SearchOnReorderActivity.class);
    }
}

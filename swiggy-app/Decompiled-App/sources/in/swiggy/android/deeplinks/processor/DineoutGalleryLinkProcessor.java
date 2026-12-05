package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IDineoutGalleryLinkResolver;
import in.swiggy.android.dogallery.ui.DineoutGalleryActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DineoutGalleryLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDineoutGalleryLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "dineoutGalleryLinkResolver", "Lin/swiggy/android/deeplinks/services/b;", "dineoutGalleryDeeplinkService", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IDineoutGalleryLinkResolver;Lin/swiggy/android/deeplinks/services/b;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/deeplinks/services/b;", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutGalleryLinkProcessor extends BaseLinkProcessor<IDineoutGalleryLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final in.swiggy.android.deeplinks.services.b dineoutGalleryDeeplinkService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutGalleryLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IDineoutGalleryLinkResolver iDineoutGalleryLinkResolver, @NotNull in.swiggy.android.deeplinks.services.b bVar) {
        super(swiggyApplication, iDineoutGalleryLinkResolver);
        swiggyApplication.getClass();
        iDineoutGalleryLinkResolver.getClass();
        bVar.getClass();
        this.dineoutGalleryDeeplinkService = bVar;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        in.swiggy.android.deeplinks.services.b bVar = this.dineoutGalleryDeeplinkService;
        Application mApp = getMApp();
        mApp.getClass();
        ((com.moengage.core.internal.repository.e) bVar).getClass();
        intent.getClass();
        Intent intent2 = new Intent((CommonAppApplication) mApp, (Class<?>) DineoutGalleryActivity.class);
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        intent2.putExtra("deeplink", dataString);
        return intent2;
    }
}

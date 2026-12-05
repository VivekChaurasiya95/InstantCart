package in.swiggy.android.instamartcommons.imReels.deeplink;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.instamartcommons.imReels.activity.ImReelsActivity;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/instamartcommons/imReels/deeplink/ImReelsLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/instamartcommons/imReels/deeplink/IImReelsLinkResolver;", "application", "Landroid/app/Application;", "resolver", "<init>", "(Landroid/app/Application;Lin/swiggy/android/instamartcommons/imReels/deeplink/IImReelsLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImReelsLinkProcessor extends BaseLinkProcessor<IImReelsLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImReelsLinkProcessor(@NotNull Application application, @NotNull IImReelsLinkResolver iImReelsLinkResolver) {
        super(application, iImReelsLinkResolver);
        application.getClass();
        iImReelsLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String queryParameter;
        Serializable serializable;
        intent.getClass();
        Uri data = intent.getData();
        Intent intent2 = new Intent(getMApp(), (Class<?>) ImReelsActivity.class);
        if (data == null || (queryParameter = data.getQueryParameter("reels.landing_reel_id")) == null) {
            queryParameter = "";
        }
        intent2.putExtra("reels.landing_reel_id", queryParameter);
        Bundle extras = intent.getExtras();
        if (extras != null && (serializable = extras.getSerializable("parentData")) != null) {
            intent2.putExtra("parentData", serializable);
        }
        return intent2;
    }
}

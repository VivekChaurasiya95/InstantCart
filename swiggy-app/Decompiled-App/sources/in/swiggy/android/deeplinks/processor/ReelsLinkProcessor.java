package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IReelsResolver;
import in.swiggy.android.reels.activity.ReelsActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ReelsLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IReelsResolver;", "Lin/swiggy/android/SwiggyApplication;", "application", "resolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IReelsResolver;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/SwiggyApplication;", "getApplication", "()Lin/swiggy/android/SwiggyApplication;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IReelsResolver;", "getResolver", "()Lin/swiggy/android/deeplinks/resolver/interfaces/IReelsResolver;", "Companion", "in/swiggy/android/deeplinks/processor/a0", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReelsLinkProcessor extends BaseLinkProcessor<IReelsResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final a0 Companion = new a0();

    @NotNull
    private final SwiggyApplication application;

    @NotNull
    private final IReelsResolver resolver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReelsLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IReelsResolver iReelsResolver) {
        super(swiggyApplication, iReelsResolver);
        swiggyApplication.getClass();
        iReelsResolver.getClass();
        this.application = swiggyApplication;
        this.resolver = iReelsResolver;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor
    @NotNull
    public final SwiggyApplication getApplication() {
        return this.application;
    }

    @NotNull
    public final IReelsResolver getResolver() {
        return this.resolver;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        intent.getClass();
        Uri data = intent.getData();
        Intent intent2 = new Intent(this.application, (Class<?>) ReelsActivity.class);
        String str = "";
        if (data == null || (queryParameter = data.getQueryParameter("source")) == null) {
            queryParameter = "";
        }
        intent2.putExtra("source", queryParameter);
        if (data == null || (queryParameter2 = data.getQueryParameter("business_line")) == null) {
            queryParameter2 = "";
        }
        intent2.putExtra("business_line", queryParameter2);
        if (data == null || (queryParameter3 = data.getQueryParameter("tags")) == null) {
            queryParameter3 = "";
        }
        intent2.putExtra("tags", queryParameter3);
        if (data == null || (queryParameter4 = data.getQueryParameter("collection_id")) == null) {
            queryParameter4 = "";
        }
        intent2.putExtra("collection_id", queryParameter4);
        if (data == null || (queryParameter5 = data.getQueryParameter("itemId")) == null) {
            queryParameter5 = "";
        }
        intent2.putExtra("itemId", queryParameter5);
        if (data == null || (queryParameter6 = data.getQueryParameter("bitesPrimaryFilter")) == null) {
            queryParameter6 = "";
        }
        intent2.putExtra("bitesPrimaryFilter", queryParameter6);
        if (data == null || (queryParameter7 = data.getQueryParameter("veg_mode_state")) == null) {
            queryParameter7 = "";
        }
        intent2.putExtra("veg_mode_state", queryParameter7);
        if (data == null || (queryParameter8 = data.getQueryParameter("filter_state")) == null) {
            queryParameter8 = "";
        }
        intent2.putExtra("filter_state", queryParameter8);
        if (data != null && (queryParameter9 = data.getQueryParameter("filter_applied")) != null) {
            str = queryParameter9;
        }
        intent2.putExtra("filter_applied", str);
        return intent2;
    }
}

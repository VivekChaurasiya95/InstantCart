package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.ISupportLinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SupportLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISupportLinkResolver;", "mApp", "Lin/swiggy/android/CommonAppApplication;", "supportLinkResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ISupportLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "getOrderId", "", "dataString", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SupportLinkProcessor extends BaseLinkProcessor<ISupportLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull ISupportLinkResolver iSupportLinkResolver) {
        super(commonAppApplication, iSupportLinkResolver);
        commonAppApplication.getClass();
        iSupportLinkResolver.getClass();
    }

    private final String getOrderId(String dataString) {
        String queryParameter;
        if (dataString != null) {
            Uri uri = Uri.parse(dataString);
            if (com.bumptech.glide.d.a0(uri.getQueryParameter("ordId"))) {
                return (com.bumptech.glide.d.a0(uri.getQueryParameter("orderId")) || (queryParameter = uri.getQueryParameter("orderId")) == null) ? "" : queryParameter;
            }
            String queryParameter2 = uri.getQueryParameter("ordId");
            return queryParameter2 == null ? "" : queryParameter2;
        }
        return "";
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("landingActivity", "support");
        String orderId = getOrderId(intent.getDataString());
        String queryParameter = uri.getQueryParameter("conversationId");
        String queryParameter2 = uri.getQueryParameter("conversationType");
        String str = queryParameter2 != null ? queryParameter2 : "support";
        if (!TextUtils.isEmpty(orderId)) {
            extras.putString("orderId", orderId);
        }
        if (!TextUtils.isEmpty(queryParameter)) {
            extras.putString("conversationId", queryParameter);
            extras.putString("conversationType", str);
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(extras);
        return intent2;
    }
}

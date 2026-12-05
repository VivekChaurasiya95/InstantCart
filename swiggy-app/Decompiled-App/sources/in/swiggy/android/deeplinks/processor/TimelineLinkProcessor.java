package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.deeplinks.resolver.interfaces.ITimelineLinkResolver;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/TimelineLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ITimelineLinkResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "timelineLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ITimelineLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimelineLinkProcessor extends BaseLinkProcessor<ITimelineLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ITimelineLinkResolver iTimelineLinkResolver) {
        super(swiggyApplication, iTimelineLinkResolver);
        swiggyApplication.getClass();
        iTimelineLinkResolver.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String string;
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        String queryParameter = uri.getQueryParameter("orderJobId");
        String str = null;
        if (queryParameter == null) {
            queryParameter = uri.getQueryParameter("orderId");
            if (queryParameter != null || queryParameter.length() <= 0) {
                queryParameter = null;
            }
        } else {
            if (queryParameter.length() <= 0) {
                queryParameter = null;
            }
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("orderId");
                if (queryParameter != null) {
                    queryParameter = null;
                } else {
                    queryParameter = null;
                }
            }
        }
        String queryParameter2 = uri.getQueryParameter("orderJobType");
        String queryParameter3 = uri.getQueryParameter("returnId");
        if (queryParameter3 != null && (string = StringsKt.u0(queryParameter3).toString()) != null && string.length() > 0) {
            str = string;
        }
        if (queryParameter2 == null || queryParameter2.length() == 0) {
            Intent intent2 = new Intent(getMApp(), (Class<?>) DashActivity.class);
            intent2.putExtra("landingActivity", "timeline");
            intent2.putExtra("LAUNCH_TYPE", 2);
            intent2.putExtra("ORDER_ID", queryParameter);
            shouldHandleLoginScenario(intent, intent2);
            return intent2;
        }
        Intent intent3 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent3.setAction(intent.getAction());
        intent3.setData(intent.getData());
        intent3.putExtra("landingActivity", "timeline");
        intent3.putExtra("orderJobId", queryParameter);
        intent3.putExtra("orderJobType", queryParameter2);
        if (str != null) {
            intent3.putExtra("returnId", str);
        }
        shouldHandleLoginScenario(intent, intent3);
        return intent3;
    }
}

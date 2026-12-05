package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.orderdetails.deeplinks.resolver.interfaces.IOrderDetailLinkResolver;
import in.swiggy.android.track.activities.TrackOrderActivity;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/deeplinks/processor/OrderDetailLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/orderdetails/deeplinks/resolver/interfaces/IOrderDetailLinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "orderDetailLinkResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/orderdetails/deeplinks/resolver/interfaces/IOrderDetailLinkResolver;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Companion", "in/swiggy/android/deeplinks/processor/z", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderDetailLinkProcessor extends BaseLinkProcessor<IOrderDetailLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final z Companion = new z();

    @NotNull
    public static final String REVAMPED = "revamped";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IOrderDetailLinkResolver iOrderDetailLinkResolver) {
        super(commonAppApplication, iOrderDetailLinkResolver);
        commonAppApplication.getClass();
        iOrderDetailLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        String queryParameter = uri.getQueryParameter("id");
        if (queryParameter == null && (queryParameter = uri.getQueryParameter("order_id")) == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("tenant");
        String str = queryParameter2 != null ? queryParameter2 : "";
        String queryParameter3 = uri.getQueryParameter("expandRefund");
        if (queryParameter3 == null) {
            queryParameter3 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (kotlin.text.x.q(uri.getQueryParameter(REVAMPED), "true", true) && StringsKt.K(str, "SW-FOOD", true)) {
            Intent intent2 = new Intent(getMApp(), (Class<?>) TrackOrderActivity.class);
            intent2.putExtra("TrackOrderActivityorderId", queryParameter);
            intent2.putExtra("launchScreen", "order-info");
            return intent2;
        }
        if (!StringsKt.K(str, "SW-FOOD", true)) {
            int i2 = DashActivity.n;
            return in.swiggy.android.widget.instamart.item.kit.marker.c.m(getMApp(), queryParameter);
        }
        if (queryParameter3.equals("true")) {
            int i3 = OrderDetailsActivity.G;
            return com.payu.crashlogger.e.z(getMApp(), queryParameter);
        }
        int i4 = OrderDetailsActivity.G;
        return com.payu.crashlogger.e.A(getMApp(), queryParameter);
    }
}

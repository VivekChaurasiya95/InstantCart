package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.ITrackLinkResolver;
import in.swiggy.android.track.activities.TrackOrderActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/deeplinks/processor/TrackLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ITrackLinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "trackLinkResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ITrackLinkResolver;)V", "Landroid/net/Uri;", "uri", "", "extractOrderIdQueryParam", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Companion", "in/swiggy/android/deeplinks/processor/l0", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackLinkProcessor extends BaseLinkProcessor<ITrackLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final l0 Companion = new l0();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull ITrackLinkResolver iTrackLinkResolver) {
        super(commonAppApplication, iTrackLinkResolver);
        commonAppApplication.getClass();
        iTrackLinkResolver.getClass();
    }

    private final String extractOrderIdQueryParam(Uri uri) {
        String queryParameter;
        if (uri == null || (queryParameter = uri.getQueryParameter("ordId")) == null) {
            queryParameter = uri != null ? uri.getQueryParameter("ordid") : null;
            if (queryParameter == null) {
                queryParameter = uri != null ? uri.getQueryParameter("orderId") : null;
                if (queryParameter == null) {
                    queryParameter = uri != null ? uri.getQueryParameter("orderid") : null;
                    if (queryParameter == null) {
                        queryParameter = uri != null ? uri.getQueryParameter("order_id") : null;
                    }
                }
            }
        }
        if (queryParameter != null) {
            return StringsKt.u0(queryParameter).toString();
        }
        return null;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String name;
        Boolean boolValueOf;
        intent.getClass();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        if (TrackLinkProcessor.class.isAnonymousClass()) {
            name = TrackLinkProcessor.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = "TrackLinkProcessor";
        }
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g(name, "track"));
        Uri uri = Uri.parse(intent.getDataString());
        List<String> pathSegments = uri.getPathSegments();
        Bundle bundle = new Bundle();
        String strExtractOrderIdQueryParam = extractOrderIdQueryParam(uri);
        if (strExtractOrderIdQueryParam == null) {
            l0 l0Var = Companion;
            pathSegments.getClass();
            l0Var.getClass();
            strExtractOrderIdQueryParam = l0.a(pathSegments);
        }
        String queryParameter = uri.getQueryParameter("orderType");
        if (strExtractOrderIdQueryParam != null) {
            boolValueOf = Boolean.valueOf(strExtractOrderIdQueryParam.length() > 0);
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            bundle.putString("TrackOrderActivityorderId", strExtractOrderIdQueryParam);
            bundle.putString("order_id", strExtractOrderIdQueryParam);
            bundle.putBoolean("showAskRating", true);
        }
        if (queryParameter != null) {
            bundle.putString("TrackOrderActivityorderType", queryParameter);
        }
        if (strExtractOrderIdQueryParam == null || strExtractOrderIdQueryParam.length() == 0) {
            Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
            intent2.setAction(intent.getAction());
            intent2.setData(intent.getData());
            return intent2;
        }
        bundle.putString("landingActivity", "track-order");
        Intent intent3 = new Intent(getMApp(), (Class<?>) TrackOrderActivity.class);
        intent3.putExtras(bundle);
        return intent3;
    }
}

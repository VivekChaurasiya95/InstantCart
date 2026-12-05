package in.swiggy.android.dash.tracking.cards;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.webkit.URLUtil;
import com.bumptech.glide.d;
import com.newrelic.agent.android.NewRelic;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.differentialapps.b;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TrackingFragment f41214a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f41215c;

    public a(TrackingFragment trackingFragment, SharedPreferences sharedPreferences, b bVar) {
        trackingFragment.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        this.f41214a = trackingFragment;
        this.b = sharedPreferences;
        this.f41215c = bVar;
    }

    public final void a() {
        TrackingFragment trackingFragment = this.f41214a;
        Context context = trackingFragment.getContext();
        Intent intent = new Intent();
        intent.setAction("in.swiggy.android.ACTION_LAUNCH_WEB");
        intent.setPackage(context != null ? context.getPackageName() : null);
        intent.putExtra("WebviewActivity.launchedFrom", "track");
        intent.putExtra("WebviewActivity.callerName", "SUPER_LANDING");
        if (d.e0("https://www.swiggy.com/swiggy-super")) {
            intent.putExtra("WebviewActivity.loadUrl", "https://www.swiggy.com/swiggy-super");
        }
        if (d.e0("")) {
            intent.putExtra("WebviewActivity.endUrl", "");
        }
        trackingFragment.startActivity(intent);
    }

    public final void b(String str) {
        if (!URLUtil.isHttpsUrl(str)) {
            try {
                NewRelic.recordCustomEvent("swiggy_generic_event", "deeplink_info", com.airbnb.lottie.compose.a.s("type", CTA.Type.CTA_TYPE_WEB_LINK, PaymentConstants.URL, str));
            } catch (Throwable unused) {
            }
        }
        TrackingFragment trackingFragment = this.f41214a;
        Context context = trackingFragment.getContext();
        Intent intent = new Intent();
        intent.setAction("in.swiggy.android.ACTION_LAUNCH_WEB");
        intent.setPackage(context != null ? context.getPackageName() : null);
        intent.putExtra("WebviewActivity.launchedFrom", "track");
        intent.putExtra("WebviewActivity.callerName", "WEBLINK");
        if (d.e0(str)) {
            intent.putExtra("WebviewActivity.loadUrl", str);
        }
        if (d.e0("")) {
            intent.putExtra("WebviewActivity.endUrl", "");
        }
        trackingFragment.startActivity(intent);
    }
}

package in.swiggy.android.analytics.appsflyer;

import com.appsflyer.attribution.AppsFlyerRequestListener;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements AppsFlyerRequestListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29971a;

    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
    public final void onError(int i2, String str) {
        int i3 = this.f29971a;
        str.getClass();
        switch (i3) {
            case 0:
                w.e("AppsFlyerJsInterface", "Event failed to be sent:\nError code: " + i2 + "\nError description: " + str);
                break;
            default:
                w.e("DashAppsFlyerUtils", "Event failed to be sent:\nError code: " + i2 + "\nError description: " + str);
                break;
        }
    }

    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
    public final void onSuccess() {
        switch (this.f29971a) {
            case 0:
                w.e("AppsFlyerJsInterface", "Event sent successfully");
                break;
            default:
                w.e("DashAppsFlyerUtils", "Event sent successfully");
                break;
        }
    }
}

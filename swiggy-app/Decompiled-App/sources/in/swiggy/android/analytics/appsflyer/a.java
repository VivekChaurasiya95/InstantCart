package in.swiggy.android.analytics.appsflyer;

import com.appsflyer.attribution.AppsFlyerRequestListener;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements AppsFlyerRequestListener {
    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
    public final void onError(int i2, String str) {
        w.e("b", "Event failed to be sent:\nError code: " + i2 + "\nError description: " + str);
    }

    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
    public final void onSuccess() {
        w.e("b", "Event sent successfully");
    }
}

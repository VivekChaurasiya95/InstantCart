package com.appsflyer.internal;

import android.app.Activity;
import android.content.Intent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFh1qSDK {

    @NotNull
    public final String getCurrencyIso4217Code;
    public final String getMediationNetwork;
    public final Intent getRevenue;

    public AFh1qSDK(@NotNull Activity activity, @NotNull AFi1kSDK aFi1kSDK) {
        activity.getClass();
        aFi1kSDK.getClass();
        this.getRevenue = activity.getIntent();
        this.getCurrencyIso4217Code = aFi1kSDK.getMonetizationNetwork(activity);
        this.getMediationNetwork = aFi1kSDK.getCurrencyIso4217Code(activity);
    }
}

package com.appsflyer.internal;

import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFa1uSDK implements Runnable {
    private final Map<String, Object> getMediationNetwork;

    @NotNull
    private final AFc1dSDK getMonetizationNetwork;

    @NotNull
    private final AFh1rSDK getRevenue;

    public AFa1uSDK(@NotNull AFc1dSDK aFc1dSDK, @NotNull AFh1rSDK aFh1rSDK, Map<String, ? extends Object> map) {
        aFc1dSDK.getClass();
        aFh1rSDK.getClass();
        this.getMonetizationNetwork = aFc1dSDK;
        this.getRevenue = aFh1rSDK;
        this.getMediationNetwork = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AFe1sSDK aFf1sSDK;
        if (this.getRevenue.getMediationNetwork()) {
            AFf1uSDK aFf1uSDK = new AFf1uSDK(this.getRevenue, this.getMonetizationNetwork);
            aFf1uSDK.copydefault = this.getMediationNetwork;
            aFf1sSDK = aFf1uSDK;
        } else {
            aFf1sSDK = this.getRevenue instanceof AFh1lSDK ? new AFf1sSDK((AFh1lSDK) this.getRevenue, this.getMonetizationNetwork) : new AFf1rSDK(this.getRevenue, this.getMonetizationNetwork);
        }
        AFe1lSDK aFe1lSDKCopydefault = this.getMonetizationNetwork.copydefault();
        aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new AnonymousClass5(aFf1sSDK));
        this.getMonetizationNetwork.AFKeystoreWrapper();
        if (AFe1zSDK.AFAdRevenueData()) {
            AFe1uSDK mediationNetwork = this.getMonetizationNetwork.getMediationNetwork();
            AFh1rSDK aFh1rSDK = this.getRevenue;
            aFh1rSDK.getClass();
            if (AFj1iSDK.getRevenue(mediationNetwork.getRevenue.getMonetizationNetwork)) {
                AFe1tSDK.Companion companion = AFe1tSDK.INSTANCE;
                AFe1tSDK revenue = AFe1tSDK.Companion.getRevenue(aFh1rSDK);
                if (revenue == null) {
                    return;
                }
                mediationNetwork.getMediationNetwork(revenue, AFe1uSDK.AnonymousClass3.getRevenue);
            }
        }
    }
}

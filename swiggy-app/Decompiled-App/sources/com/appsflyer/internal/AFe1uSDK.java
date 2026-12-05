package com.appsflyer.internal;

import android.annotation.SuppressLint;
import com.appsflyer.internal.AFe1lSDK.AnonymousClass5;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFe1uSDK {

    @NotNull
    public final AFc1qSDK AFAdRevenueData;

    @NotNull
    private final AFe1lSDK component3;

    @NotNull
    private final AFf1gSDK component4;

    @NotNull
    private final AFg1qSDK getCurrencyIso4217Code;

    @NotNull
    private final ExecutorService getMediationNetwork;

    @NotNull
    private final AFc1pSDK getMonetizationNetwork;

    @NotNull
    public final AFc1iSDK getRevenue;

    public AFe1uSDK(@NotNull AFc1qSDK aFc1qSDK, @NotNull AFc1iSDK aFc1iSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull ExecutorService executorService, @NotNull AFg1qSDK aFg1qSDK, @NotNull AFf1gSDK aFf1gSDK, @NotNull AFe1lSDK aFe1lSDK) {
        aFc1qSDK.getClass();
        aFc1iSDK.getClass();
        aFc1pSDK.getClass();
        executorService.getClass();
        aFg1qSDK.getClass();
        aFf1gSDK.getClass();
        aFe1lSDK.getClass();
        this.AFAdRevenueData = aFc1qSDK;
        this.getRevenue = aFc1iSDK;
        this.getMonetizationNetwork = aFc1pSDK;
        this.getMediationNetwork = executorService;
        this.getCurrencyIso4217Code = aFg1qSDK;
        this.component4 = aFf1gSDK;
        this.component3 = aFe1lSDK;
    }

    @SuppressLint({"NewApi"})
    public final void getMediationNetwork(@NotNull AFe1tSDK aFe1tSDK, @NotNull Function1<? super AFe1rSDK, Unit> function1) {
        aFe1tSDK.getClass();
        function1.getClass();
        AFf1zSDK aFf1zSDK = new AFf1zSDK(aFe1tSDK, this.getMediationNetwork, this.getMonetizationNetwork, this.getRevenue, this.getCurrencyIso4217Code, this.component4, function1);
        AFe1lSDK aFe1lSDK = this.component3;
        aFe1lSDK.getRevenue.execute(aFe1lSDK.new AnonymousClass5(aFf1zSDK));
    }

    @SuppressLint({"NewApi"})
    public final void getRevenue() {
        if (this.AFAdRevenueData.getMediationNetwork("didSendRevenueTriggerOnLastBackground", true) || !AFj1iSDK.getRevenue(this.getRevenue.getMonetizationNetwork)) {
            return;
        }
        getMediationNetwork(AFe1tSDK.AFa1uSDK.INSTANCE, new Function1<AFe1rSDK, Unit>() { // from class: com.appsflyer.internal.AFe1uSDK.4
            {
                super(1);
            }

            public final void getRevenue(@NotNull AFe1rSDK aFe1rSDK) {
                aFe1rSDK.getClass();
                if (aFe1rSDK == AFe1rSDK.SUCCESS) {
                    AFe1uSDK.this.AFAdRevenueData.getCurrencyIso4217Code("didSendRevenueTriggerOnLastBackground", true);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                getRevenue((AFe1rSDK) obj);
                return Unit.f87273a;
            }
        });
    }
}

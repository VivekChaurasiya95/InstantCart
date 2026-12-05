package com.appsflyer.internal;

import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFd1sSDK {
    public static boolean getMediationNetwork(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        int monetizationNetwork = AFj1aSDK.getMonetizationNetwork(str);
        int monetizationNetwork2 = AFj1aSDK.getMonetizationNetwork(str2);
        Pair<Integer, Integer> revenue = AFd1rSDK.getRevenue(str2);
        Pair<Integer, Integer> mediationNetwork = AFd1rSDK.getMediationNetwork(str2);
        if (monetizationNetwork2 != -1 && revenue == null) {
            return monetizationNetwork2 == monetizationNetwork;
        }
        if (mediationNetwork != null) {
            return ((Number) mediationNetwork.f87263a).intValue() <= monetizationNetwork && monetizationNetwork <= ((Number) mediationNetwork.b).intValue();
        }
        return revenue != null && ((Number) revenue.f87263a).intValue() <= monetizationNetwork && monetizationNetwork <= ((Number) revenue.b).intValue();
    }
}

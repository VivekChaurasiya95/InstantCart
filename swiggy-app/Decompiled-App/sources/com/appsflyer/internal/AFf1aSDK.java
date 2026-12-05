package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1aSDK {
    public final long AFAdRevenueData;
    public final boolean getMediationNetwork;

    @NotNull
    public final String getRevenue;

    public AFf1aSDK(@NotNull String str, long j2, boolean z) {
        str.getClass();
        this.getRevenue = str;
        this.AFAdRevenueData = j2;
        this.getMediationNetwork = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFf1aSDK)) {
            return false;
        }
        AFf1aSDK aFf1aSDK = (AFf1aSDK) obj;
        return Intrinsics.e(this.getRevenue, aFf1aSDK.getRevenue) && this.AFAdRevenueData == aFf1aSDK.AFAdRevenueData && this.getMediationNetwork == aFf1aSDK.getMediationNetwork;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final int hashCode() {
        int iC = androidx.camera.camera2.internal.l.c(this.getRevenue.hashCode() * 31, 31, this.AFAdRevenueData);
        boolean z = this.getMediationNetwork;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        return iC + r4;
    }

    @NotNull
    public final String toString() {
        String str = this.getRevenue;
        long j2 = this.AFAdRevenueData;
        return com.airbnb.lottie.compose.a.q(androidx.compose.ui.unit.a.o(j2, "AFUninstallToken(token=", str, ", receivedTime="), ", isQueued=", this.getMediationNetwork, ")");
    }
}

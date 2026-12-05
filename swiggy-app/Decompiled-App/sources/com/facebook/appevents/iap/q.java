package com.facebook.appevents.iap;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16105a;

    static {
        int[] iArr = new int[InAppPurchaseUtils$BillingClientVersion.values().length];
        try {
            iArr[InAppPurchaseUtils$BillingClientVersion.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InAppPurchaseUtils$BillingClientVersion.V1.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[InAppPurchaseUtils$BillingClientVersion.V2_V4.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[InAppPurchaseUtils$BillingClientVersion.V5_V7.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f16105a = iArr;
    }
}

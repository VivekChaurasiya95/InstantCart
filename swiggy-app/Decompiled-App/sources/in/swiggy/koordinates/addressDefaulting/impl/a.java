package in.swiggy.koordinates.addressDefaulting.impl;

import in.swiggy.koordinates.addressDefaulting.models.GpsOffReason;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f84777a;

    static {
        int[] iArr = new int[GpsOffReason.values().length];
        try {
            iArr[GpsOffReason.GPS_OFF.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GpsOffReason.PERMISSION_MISSING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GpsOffReason.GPS_FETCH_TIMEOUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f84777a = iArr;
    }
}

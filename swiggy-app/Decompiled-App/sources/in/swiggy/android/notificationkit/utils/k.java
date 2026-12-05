package in.swiggy.android.notificationkit.utils;

import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$PermissionEvent;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f60457a;

    static {
        int[] iArr = new int[LiveUpdateTracker$PermissionEvent.values().length];
        try {
            iArr[LiveUpdateTracker$PermissionEvent.PROMPT_SHOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LiveUpdateTracker$PermissionEvent.GRANTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LiveUpdateTracker$PermissionEvent.DENIED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[LiveUpdateTracker$PermissionEvent.COOLDOWN_SKIPPED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f60457a = iArr;
    }
}

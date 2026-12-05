package in.swiggy.android.overlays.trackCrouton.store.impl;

import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f61545a;

    static {
        int[] iArr = new int[CroutonSource.values().length];
        try {
            iArr[CroutonSource.OVERLAYS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CroutonSource.PERSISTENT_STORAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CroutonSource.POLLING_API.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f61545a = iArr;
    }
}

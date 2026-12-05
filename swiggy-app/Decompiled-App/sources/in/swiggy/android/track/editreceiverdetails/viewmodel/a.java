package in.swiggy.android.track.editreceiverdetails.viewmodel;

import in.swiggy.android.track.editreceiverdetails.data.HalfCardDismissEntryPoint;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f66346a;

    static {
        int[] iArr = new int[HalfCardDismissEntryPoint.values().length];
        try {
            iArr[HalfCardDismissEntryPoint.ERROR_OKAY_CTA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HalfCardDismissEntryPoint.SUCCESS_OKAY_CTA.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f66346a = iArr;
    }
}

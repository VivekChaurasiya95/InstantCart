package in.swiggy.address.formV2;

import in.swiggy.address.formV2.data.ImageSourceType;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27859a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[AddressFromAnalyticsActions.values().length];
        try {
            iArr[AddressFromAnalyticsActions.DISMISS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AddressFromAnalyticsActions.OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f27859a = iArr;
        int[] iArr2 = new int[ImageSourceType.values().length];
        try {
            iArr2[ImageSourceType.CAMERA.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ImageSourceType.GALLERY.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}

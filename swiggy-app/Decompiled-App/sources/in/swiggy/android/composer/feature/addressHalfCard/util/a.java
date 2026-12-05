package in.swiggy.android.composer.feature.addressHalfCard.util;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f37802a;

    static {
        int[] iArr = new int[AddressHalfcardHelper$TextType.values().length];
        try {
            iArr[AddressHalfcardHelper$TextType.HEADER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AddressHalfcardHelper$TextType.SUB_HEADER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AddressHalfcardHelper$TextType.DISTANCE_INFO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f37802a = iArr;
    }
}

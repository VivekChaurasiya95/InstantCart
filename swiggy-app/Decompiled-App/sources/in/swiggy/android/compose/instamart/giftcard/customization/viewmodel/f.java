package in.swiggy.android.compose.instamart.giftcard.customization.viewmodel;

import in.swiggy.android.compose.screen.host.InputType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f33360a;

    static {
        int[] iArr = new int[InputType.values().length];
        try {
            iArr[InputType.RECEIVER_NAME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InputType.SENDER_NAME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[InputType.INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f33360a = iArr;
    }
}

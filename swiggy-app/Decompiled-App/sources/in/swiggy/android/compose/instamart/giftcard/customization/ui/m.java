package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import in.swiggy.android.compose.screen.host.InputType;
import in.swiggy.android.compose.screen.host.RecipientType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f33310a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[RecipientType.values().length];
        try {
            iArr[RecipientType.SOMEONE_ELSE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f33310a = iArr;
        int[] iArr2 = new int[InputType.values().length];
        try {
            iArr2[InputType.RECEIVER_NAME.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[InputType.SENDER_NAME.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[InputType.INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}

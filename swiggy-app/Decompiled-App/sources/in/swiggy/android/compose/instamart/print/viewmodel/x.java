package in.swiggy.android.compose.instamart.print.viewmodel;

import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.tejas.print.data.ValidationStatus;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f33716a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ValidationStatus.values().length];
        try {
            iArr[ValidationStatus.VALIDATION_STATUS_VALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ValidationStatus.VALIDATION_STATUS_INVALID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ValidationStatus.VALIDATION_STATUS_PENDING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f33716a = iArr;
        int[] iArr2 = new int[EventType.values().length];
        try {
            iArr2[EventType.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[EventType.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}

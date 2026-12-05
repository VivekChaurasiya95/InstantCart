package in.swiggy.android.compose.instamart.print.viewmodel;

import in.swiggy.android.analytics.utils.EventType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f33690a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[PrintPreviewDialogState$Kind.values().length];
        try {
            iArr[PrintPreviewDialogState$Kind.LEAVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PrintPreviewDialogState$Kind.DELETE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PrintPreviewDialogState$Kind.SERVER_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PrintPreviewDialogState$Kind.OFFLINE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PrintPreviewDialogState$Kind.PAGE_LIMIT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f33690a = iArr;
        int[] iArr2 = new int[EventType.values().length];
        try {
            iArr2[EventType.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[EventType.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}

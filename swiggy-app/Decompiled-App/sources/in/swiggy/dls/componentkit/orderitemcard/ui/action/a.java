package in.swiggy.dls.componentkit.orderitemcard.ui.action;

import in.swiggy.dls.componentkit.orderitemcard.models.CardActionButtonType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81410a;

    static {
        int[] iArr = new int[CardActionButtonType.values().length];
        try {
            iArr[CardActionButtonType.PRIMARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CardActionButtonType.SECONDARY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CardActionButtonType.POSITIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f81410a = iArr;
    }
}

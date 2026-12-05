package in.swiggy.android.widgetitem.dishfirst;

import in.swiggy.android.tejas.commons.model.InlineSeparatorType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f79427a;

    static {
        int[] iArr = new int[InlineSeparatorType.values().length];
        try {
            iArr[InlineSeparatorType.SEPARATOR_TYPE_TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InlineSeparatorType.SEPARATOR_TYPE_SPACER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f79427a = iArr;
    }
}

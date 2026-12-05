package in.swiggy.android.menupage.provider;

import in.swiggy.android.menupage.widgetviewmodel.MenuFilterAction;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f56516a;

    static {
        int[] iArr = new int[MenuFilterAction.values().length];
        try {
            iArr[MenuFilterAction.FILTER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MenuFilterAction.SEARCH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[MenuFilterAction.MICROPHONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f56516a = iArr;
    }
}

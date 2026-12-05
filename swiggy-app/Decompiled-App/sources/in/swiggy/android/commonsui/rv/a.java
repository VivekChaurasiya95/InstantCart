package in.swiggy.android.commonsui.rv;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32339a;

    static {
        int[] iArr = new int[BusinessLine.values().length];
        try {
            iArr[BusinessLine.Food.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BusinessLine.Instamart.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BusinessLine.Dineout.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BusinessLine.Events.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f32339a = iArr;
    }
}

package in.swiggy.android.utils;

import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f68081a;

    static {
        int[] iArr = new int[LabelFont.values().length];
        try {
            iArr[LabelFont.BlackFont.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LabelFont.Bold.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LabelFont.ExtraBold.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[LabelFont.Light.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[LabelFont.Medium.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[LabelFont.Regular.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[LabelFont.SemiBold.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f68081a = iArr;
    }
}

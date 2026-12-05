package in.swiggy.android.utils;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f68082a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[BusinessLineType.values().length];
        try {
            iArr[BusinessLineType.Food.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BusinessLineType.Instamart.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BusinessLineType.Dineout.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BusinessLineType.Events.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[BusinessLineType.Gifting.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f68082a = iArr;
        int[] iArr2 = new int[BusinessLine.values().length];
        try {
            iArr2[BusinessLine.Food.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[BusinessLine.HOME.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[BusinessLine.Invalid.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[BusinessLine.Instamart.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[BusinessLine.Dineout.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[BusinessLine.DigitalMenu.ordinal()] = 6;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[BusinessLine.Events.ordinal()] = 7;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[BusinessLine.Gifting.ordinal()] = 8;
        } catch (NoSuchFieldError unused13) {
        }
        b = iArr2;
    }
}

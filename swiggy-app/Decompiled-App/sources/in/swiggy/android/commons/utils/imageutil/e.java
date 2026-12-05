package in.swiggy.android.commons.utils.imageutil;

import com.facebook.network.connectionclass.ConnectionQuality;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f31988a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[BusinessLine.values().length];
        try {
            iArr[BusinessLine.HOME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BusinessLine.Food.ordinal()] = 2;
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
        try {
            iArr[BusinessLine.Instamart.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[BusinessLine.Gifting.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[BusinessLine.DigitalMenu.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[BusinessLine.Invalid.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f31988a = iArr;
        int[] iArr2 = new int[ConnectionQuality.values().length];
        try {
            iArr2[ConnectionQuality.POOR.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[ConnectionQuality.MODERATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[ConnectionQuality.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[ConnectionQuality.GOOD.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[ConnectionQuality.EXCELLENT.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        b = iArr2;
    }
}

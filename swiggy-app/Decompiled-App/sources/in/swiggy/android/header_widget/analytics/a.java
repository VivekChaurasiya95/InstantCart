package in.swiggy.android.header_widget.analytics;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51753a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[PmmHeaderAnalyticsEvent$Interaction.values().length];
        try {
            iArr[PmmHeaderAnalyticsEvent$Interaction.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PmmHeaderAnalyticsEvent$Interaction.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f51753a = iArr;
        int[] iArr2 = new int[BusinessLine.values().length];
        try {
            iArr2[BusinessLine.Food.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[BusinessLine.Instamart.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[BusinessLine.Dineout.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[BusinessLine.Events.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[BusinessLine.Gifting.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[BusinessLine.HOME.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[BusinessLine.DigitalMenu.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[BusinessLine.Invalid.ordinal()] = 8;
        } catch (NoSuchFieldError unused10) {
        }
        b = iArr2;
    }
}

package in.swiggy.android.feature.web.viewmodel;

import in.swiggy.android.apputils.web.CallerContext;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50686a;

    static {
        int[] iArr = new int[CallerContext.values().length];
        try {
            iArr[CallerContext.NPS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CallerContext.WEBLINK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CallerContext.DELIVERY_INSTRUCTIONS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[CallerContext.SUPER_LANDING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[CallerContext.SUPER_PLAN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[CallerContext.MENU_HYGIENE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[CallerContext.MENU_STORY.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[CallerContext.SWIGGY_PWA.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[CallerContext.SWIGGY_PAY.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[CallerContext.GAMIFICATION.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[CallerContext.RESTAURANT_INFO.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[CallerContext.OTHER.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[CallerContext.LAZYPAY.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        f50686a = iArr;
    }
}

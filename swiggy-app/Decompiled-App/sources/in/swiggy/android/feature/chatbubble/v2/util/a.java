package in.swiggy.android.feature.chatbubble.v2.util;

import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsFeature.utils.FloatyOrderType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f47957a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[FloatyOrderType.values().length];
        try {
            iArr[FloatyOrderType.INSTAMART.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FloatyOrderType.SNACC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FloatyOrderType.TOING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FloatyOrderType.FOOD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[FloatyOrderType.HELP.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[FloatyOrderType.DEFAULT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f47957a = iArr;
        int[] iArr2 = new int[AppType.values().length];
        try {
            iArr2[AppType.Swiggy.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[AppType.Instamart.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[AppType.Toing.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        b = iArr2;
    }
}

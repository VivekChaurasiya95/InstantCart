package in.swiggy.android.fragments.quickoverlay;

import in.swiggy.android.activities.PDPLaunchType;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.utils.VegClassifier;
import in.swiggy.android.instamart_overlay_kit.util.PDPType;
import in.swiggy.android.listingkit.model.im.EventType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f51497a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f51498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f51499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int[] f51500e;

    static {
        int[] iArr = new int[PDPType.values().length];
        try {
            iArr[PDPType.GIFTING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f51497a = iArr;
        int[] iArr2 = new int[PDPLaunchType.values().length];
        try {
            iArr2[PDPLaunchType.FULL_SCREEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[PDPLaunchType.HALFCARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[PDPLaunchType.HALFCARD_WITH_TRANSITION.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[PDPLaunchType.INVALID.ordinal()] = 4;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[VegClassifier.values().length];
        try {
            iArr3[VegClassifier.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[VegClassifier.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        f51498c = iArr3;
        int[] iArr4 = new int[BadgeType.values().length];
        try {
            iArr4[BadgeType.BADGE_TYPE_HANDPICKED.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr4[BadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr4[BadgeType.BADGE_TYPE_SOURCE.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr4[BadgeType.BADGE_TYPE_GOURMET.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[BadgeType.BADGE_TYPE_GIFTING.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
        f51499d = iArr4;
        int[] iArr5 = new int[EventType.values().length];
        try {
            iArr5[EventType.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr5[EventType.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        f51500e = iArr5;
    }
}

package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.feature.DisplayStyle;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f52932a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f52933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f52934d;

    static {
        int[] iArr = new int[DisplayStyle.values().length];
        try {
            iArr[DisplayStyle.DISPLAY_STYLE_WITH_TEXT_AND_PRICE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DisplayStyle.DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f52932a = iArr;
        int[] iArr2 = new int[BadgeType.values().length];
        try {
            iArr2[BadgeType.BADGE_TYPE_HANDPICKED.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[BadgeType.BADGE_TYPE_GOURMET.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[BadgeType.BADGE_TYPE_INSTA_UPGRADE.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[BadgeType.BADGE_TYPE_TRENDING.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[MediaPlaybackIntent.values().length];
        try {
            iArr3[MediaPlaybackIntent.AUTOMATIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[MediaPlaybackIntent.USER_INITIATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        f52933c = iArr3;
        int[] iArr4 = new int[EventType.values().length];
        try {
            iArr4[EventType.IMPRESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr4[EventType.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr4[EventType.CLICK_DEC.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        f52934d = iArr4;
    }
}

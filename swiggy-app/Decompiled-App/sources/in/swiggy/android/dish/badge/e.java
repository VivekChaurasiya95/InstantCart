package in.swiggy.android.dish.badge;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f43350a;

    static {
        int[] iArr = new int[HalfCardDishBadgeSlotProvider$BadgePosition.values().length];
        try {
            iArr[HalfCardDishBadgeSlotProvider$BadgePosition.ABOVE_TITLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HalfCardDishBadgeSlotProvider$BadgePosition.IMAGE_TOP_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[HalfCardDishBadgeSlotProvider$BadgePosition.IMAGE_TOP_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[HalfCardDishBadgeSlotProvider$BadgePosition.BELOW_DISH_RATING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[HalfCardDishBadgeSlotProvider$BadgePosition.ABOVE_DESCRIPTION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f43350a = iArr;
    }
}

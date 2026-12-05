package in.swiggy.android.dish.badge;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f43342a;

    static {
        int[] iArr = new int[DigitalMenuDishBadgeSlotProvider$BadgePosition.values().length];
        try {
            iArr[DigitalMenuDishBadgeSlotProvider$BadgePosition.ABOVE_TITLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DigitalMenuDishBadgeSlotProvider$BadgePosition.BELOW_DISH_TITLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DigitalMenuDishBadgeSlotProvider$BadgePosition.ABOVE_DESCRIPTION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f43342a = iArr;
    }
}

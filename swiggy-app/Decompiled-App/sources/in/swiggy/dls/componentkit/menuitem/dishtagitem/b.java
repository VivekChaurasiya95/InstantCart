package in.swiggy.dls.componentkit.menuitem.dishtagitem;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f81040a;

    static {
        int[] iArr = new int[BadgeViewTypeVariant.values().length];
        try {
            iArr[BadgeViewTypeVariant.Dish.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BadgeViewTypeVariant.Srp.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BadgeViewTypeVariant.Reorder.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BadgeViewTypeVariant.EnlargedDish.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[BadgeViewTypeVariant.Pdp.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f81040a = iArr;
    }
}

package in.swiggy.android.widget.quick.item.compose;

import in.swiggy.android.widget.quick.item.compose.kit.QuickDishDietaryType;
import in.swiggy.android.widget.quick.item.compose.kit.QuickOneBadge;
import in.swiggy.android.widget.quick.item.compose.kit.QuickRestaurantCommsKind;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76495a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f76496c;

    static {
        int[] iArr = new int[QuickRestaurantCommsKind.values().length];
        try {
            iArr[QuickRestaurantCommsKind.ORDERABILITY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[QuickRestaurantCommsKind.OFFER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[QuickRestaurantCommsKind.FLASH_DEAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[QuickRestaurantCommsKind.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f76495a = iArr;
        int[] iArr2 = new int[QuickOneBadge.values().length];
        try {
            iArr2[QuickOneBadge.ONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[QuickOneBadge.ONE_LITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[QuickOneBadge.ONE_BLACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[QuickOneBadge.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        b = iArr2;
        int[] iArr3 = new int[QuickDishDietaryType.values().length];
        try {
            iArr3[QuickDishDietaryType.VEG.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[QuickDishDietaryType.NON_VEG.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[QuickDishDietaryType.EGG.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[QuickDishDietaryType.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        f76496c = iArr3;
    }
}

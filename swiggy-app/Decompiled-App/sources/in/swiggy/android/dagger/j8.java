package in.swiggy.android.dagger;

import in.swiggy.android.widget.dish.compose.kit.DishCartMutation;
import in.swiggy.android.widget.dish.compose.kit.MenuComboCartMutation;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class j8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f39814a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[DishCartMutation.values().length];
        try {
            iArr[DishCartMutation.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DishCartMutation.INCREMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DishCartMutation.DECREMENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f39814a = iArr;
        int[] iArr2 = new int[MenuComboCartMutation.values().length];
        try {
            iArr2[MenuComboCartMutation.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[MenuComboCartMutation.INCREMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[MenuComboCartMutation.DECREMENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}

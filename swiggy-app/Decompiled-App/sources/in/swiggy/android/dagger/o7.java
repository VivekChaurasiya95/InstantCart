package in.swiggy.android.dagger;

import in.swiggy.android.widget.meals.compose.kit.MealCartMutation;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class o7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f40082a;

    static {
        int[] iArr = new int[MealCartMutation.values().length];
        try {
            iArr[MealCartMutation.ADD_OR_INCREMENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[MealCartMutation.DECREMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f40082a = iArr;
    }
}

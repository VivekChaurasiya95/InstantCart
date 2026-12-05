package in.swiggy.android.dagger;

import in.swiggy.android.widget.dish.compose.kit.DishFirstCartMutation;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class s6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f40288a;

    static {
        int[] iArr = new int[DishFirstCartMutation.values().length];
        try {
            iArr[DishFirstCartMutation.ADD_OR_INCREMENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DishFirstCartMutation.DECREMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f40288a = iArr;
    }
}

package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardExplicitSignalAction;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77490a;

    static {
        int[] iArr = new int[RigRestaurantCardExplicitSignalAction.values().length];
        try {
            iArr[RigRestaurantCardExplicitSignalAction.FAVORITE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RigRestaurantCardExplicitSignalAction.UNFAVORITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RigRestaurantCardExplicitSignalAction.HIDE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RigRestaurantCardExplicitSignalAction.UNHIDE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RigRestaurantCardExplicitSignalAction.SHOW_MORE_LIKE_THIS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f77490a = iArr;
    }
}

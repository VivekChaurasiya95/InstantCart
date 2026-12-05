package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.GroupUserType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f35311a;

    static {
        int[] iArr = new int[GroupUserType.values().length];
        try {
            iArr[GroupUserType.HOST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GroupUserType.GUEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f35311a = iArr;
    }
}

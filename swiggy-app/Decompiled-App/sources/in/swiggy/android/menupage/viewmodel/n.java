package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.GroupUserType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f56925a;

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
        f56925a = iArr;
    }
}

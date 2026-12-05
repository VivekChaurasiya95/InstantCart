package in.swiggy.android.apputils;

import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f30388a;

    static {
        int[] iArr = new int[MenuItemOfferCategory.values().length];
        try {
            iArr[MenuItemOfferCategory.DEALRUSH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f30388a = iArr;
    }
}

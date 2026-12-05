package in.swiggy.android.widget.rxcards.viewmodels.item;

import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77972a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[OfferType.values().length];
        try {
            iArr[OfferType.NEXT_ORDER_BENEFIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f77972a = iArr;
        int[] iArr2 = new int[HeaderTypeV2.values().length];
        try {
            iArr2[HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        b = iArr2;
    }
}

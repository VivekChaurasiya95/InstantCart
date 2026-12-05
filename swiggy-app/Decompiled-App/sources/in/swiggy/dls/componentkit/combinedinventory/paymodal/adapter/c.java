package in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter;

import in.swiggy.dls.componentkit.util.PaybillOfferUtil$ListType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f80258a;

    static {
        int[] iArr = new int[PaybillOfferUtil$ListType.values().length];
        try {
            iArr[PaybillOfferUtil$ListType.NEW_LIST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PaybillOfferUtil$ListType.NEW_NEXT_BEST_OFFER_LIST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f80258a = iArr;
    }
}

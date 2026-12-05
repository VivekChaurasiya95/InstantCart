package in.swiggy.android.tejas.oldapi.models.cart;

/* JADX INFO: loaded from: classes.dex */
public enum CartType {
    REGULAR("regular"),
    CAFE(in.swiggy.android.tejas.commons.oldapi.models.reorder.a.CAFE_ORDER);

    private final String cartTypeString;

    CartType(String str) {
        this.cartTypeString = str;
    }

    public String getValue() {
        return this.cartTypeString;
    }
}

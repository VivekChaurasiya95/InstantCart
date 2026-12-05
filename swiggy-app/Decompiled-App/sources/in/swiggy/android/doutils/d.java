package in.swiggy.android.doutils;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/doutils/d;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "tableReservationCart", "b", "billPaymentCart", "successPage", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("table_reservation_cart")
    @NotNull
    private final String tableReservationCart;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("bill_payment_cart")
    @NotNull
    private final String billPaymentCart;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("success_page")
    @NotNull
    private final String successPage;

    public d(int i2) {
        this.tableReservationCart = "https://payments.swiggy.com/?flow=dineoutcart&state=TABLE_RESERVATION_CART";
        this.billPaymentCart = "https://payments.swiggy.com/?flow=dineoutcart&state=BILL_PAYMENT_CART";
        this.successPage = "https://payments.swiggy.com/dineout/success";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBillPaymentCart() {
        return this.billPaymentCart;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSuccessPage() {
        return this.successPage;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTableReservationCart() {
        return this.tableReservationCart;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.tableReservationCart, dVar.tableReservationCart) && Intrinsics.e(this.billPaymentCart, dVar.billPaymentCart) && Intrinsics.e(this.successPage, dVar.successPage);
    }

    public final int hashCode() {
        return this.successPage.hashCode() + w.b(this.tableReservationCart.hashCode() * 31, 31, this.billPaymentCart);
    }

    public final String toString() {
        String str = this.tableReservationCart;
        String str2 = this.billPaymentCart;
        return androidx.camera.camera2.internal.l.v(w.w("DineoutCartWebviewUrlsConfig(tableReservationCart=", str, ", billPaymentCart=", str2, ", successPage="), this.successPage, ")");
    }

    public d() {
        this(0);
    }
}

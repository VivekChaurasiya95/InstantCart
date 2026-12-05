package in.swiggy.android.payment;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/payment/CartObject;", "Ljava/io/Serializable;", "payments"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CartObject implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f61726a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f61732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f61733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f61734j;

    public CartObject(double d2, double d3, String str, String str2, int i2, String str3, String str4, String str5, String str6, String str7) {
        str5.getClass();
        this.f61726a = d2;
        this.b = d3;
        this.f61727c = str;
        this.f61728d = str2;
        this.f61729e = i2;
        this.f61730f = str3;
        this.f61731g = str4;
        this.f61732h = str5;
        this.f61733i = str6;
        this.f61734j = str7;
    }

    public final void a(String str) {
        str.getClass();
        this.f61732h = str;
    }

    public final void b(String str) {
        this.f61733i = str;
    }

    public final void c(String str) {
        this.f61734j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartObject)) {
            return false;
        }
        CartObject cartObject = (CartObject) obj;
        return Double.compare(this.f61726a, cartObject.f61726a) == 0 && Double.compare(this.b, cartObject.b) == 0 && Intrinsics.e(this.f61727c, cartObject.f61727c) && Intrinsics.e(this.f61728d, cartObject.f61728d) && this.f61729e == cartObject.f61729e && Intrinsics.e(this.f61730f, cartObject.f61730f) && Intrinsics.e(this.f61731g, cartObject.f61731g) && Intrinsics.e(this.f61732h, cartObject.f61732h) && this.f61733i.equals(cartObject.f61733i) && this.f61734j.equals(cartObject.f61734j);
    }

    public final int hashCode() {
        int iB = a1.b(this.b, Double.hashCode(this.f61726a) * 31, 31);
        String str = this.f61727c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61728d;
        int iB2 = l.b(this.f61729e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f61730f;
        int iHashCode2 = (iB2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f61731g;
        return this.f61734j.hashCode() + w.b(w.b((iHashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.f61732h), 31, this.f61733i);
    }

    public final String toString() {
        String str = this.f61732h;
        String str2 = this.f61733i;
        String str3 = this.f61734j;
        StringBuilder sbP = a1.p("CartObject(totalCartAmount=", ", totalWithoutDiscount=", this.f61726a);
        sbP.append(this.b);
        sbP.append(", cartType=");
        sbP.append(this.f61727c);
        sbP.append(", addressId=");
        sbP.append(this.f61728d);
        sbP.append(", totalItemCountInCart=");
        sbP.append(this.f61729e);
        androidx.compose.ui.unit.a.z(sbP, ", orderComments=", this.f61730f, ", deliveryAddress=", this.f61731g);
        androidx.compose.ui.unit.a.z(sbP, ", customerId=", str, ", email=", str2);
        return w.p(sbP, ", phoneNumber=", str3, ")");
    }
}

package in.swiggy.android.track.v4.data.orderdetailssummarywidget.model;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66530a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66532d;

    public a(String str, String str2, String str3, boolean z) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f66530a = str;
        this.b = str2;
        this.f66531c = str3;
        this.f66532d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66530a, aVar.f66530a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66531c, aVar.f66531c) && this.f66532d == aVar.f66532d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66532d) + w.b(w.b(this.f66530a.hashCode() * 31, 31, this.b), 31, this.f66531c);
    }

    public final String toString() {
        return x0.n(w.w("OrderItemEntity(iconId=", this.f66530a, ", itemText=", this.b, ", priceText="), this.f66531c, ", isStrikeThrough=", this.f66532d, ")");
    }
}

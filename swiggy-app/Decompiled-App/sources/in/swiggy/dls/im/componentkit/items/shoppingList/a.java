package in.swiggy.dls.im.componentkit.items.shoppingList;

import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84007a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f84009d;

    public a(String str, String str2, int i2) {
        boolean z = (i2 & 4) == 0;
        boolean z2 = (i2 & 8) == 0;
        this.f84007a = str;
        this.b = str2;
        this.f84008c = z;
        this.f84009d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f84007a.equals(aVar.f84007a) && Intrinsics.e(this.b, aVar.b) && this.f84008c == aVar.f84008c && this.f84009d == aVar.f84009d;
    }

    public final int hashCode() {
        int iHashCode = this.f84007a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f84009d) + w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f84008c);
    }

    public final String toString() {
        return k.k(w.w("PriceDataModel(actualPrice=", this.f84007a, ", finalPrice=", this.b, ", isMaxSaverApplicable="), this.f84008c, ", isFlashSaleApplicable=", this.f84009d, ")");
    }
}

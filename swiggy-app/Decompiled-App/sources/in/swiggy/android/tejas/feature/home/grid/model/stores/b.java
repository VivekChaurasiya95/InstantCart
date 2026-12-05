package in.swiggy.android.tejas.feature.home.grid.model.stores;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final List<a> discounts;

    @NotNull
    private final String header;

    public b(String str, ArrayList arrayList) {
        str.getClass();
        this.header = str;
        this.discounts = arrayList;
    }

    public final List a() {
        return this.discounts;
    }

    public final String b() {
        return this.header;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.header, bVar.header) && Intrinsics.e(this.discounts, bVar.discounts);
    }

    public final int hashCode() {
        return this.discounts.hashCode() + (this.header.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("DiscountInfo(header=", this.header, ", discounts=", this.discounts, ")");
    }
}

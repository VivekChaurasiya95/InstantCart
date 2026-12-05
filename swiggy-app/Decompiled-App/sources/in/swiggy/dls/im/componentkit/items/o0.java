package in.swiggy.dls.im.componentkit.items;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f83927a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f83928c;

    public /* synthetic */ o0(Integer num, boolean z, int i2) {
        this((i2 & 1) != 0 ? null : num, (String) null, (i2 & 4) != 0 ? true : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return Intrinsics.e(this.f83927a, o0Var.f83927a) && Intrinsics.e(this.b, o0Var.b) && this.f83928c == o0Var.f83928c;
    }

    public final int hashCode() {
        Integer num = this.f83927a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return Boolean.hashCode(this.f83928c) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PassPriceDataModel(passPrice=");
        sb.append(this.f83927a);
        sb.append(", salePricePpu=");
        sb.append(this.b);
        sb.append(", isAvailable=");
        return defpackage.w.q(sb, this.f83928c, ")");
    }

    public o0(Integer num, String str, boolean z) {
        this.f83927a = num;
        this.b = str;
        this.f83928c = z;
    }
}

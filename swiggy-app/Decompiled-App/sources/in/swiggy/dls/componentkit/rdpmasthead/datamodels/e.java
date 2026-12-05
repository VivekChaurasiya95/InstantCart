package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import in.swiggy.dls.common_component_kit.model.CornerRadius;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CornerRadius f81633a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f81634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f81635d;

    public e(CornerRadius cornerRadius, String str, Integer num, Integer num2, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        num = (i2 & 4) != 0 ? null : num;
        num2 = (i2 & 8) != 0 ? null : num2;
        this.f81633a = cornerRadius;
        this.b = str;
        this.f81634c = num;
        this.f81635d = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f81633a.equals(eVar.f81633a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f81634c, eVar.f81634c) && Intrinsics.e(this.f81635d, eVar.f81635d);
    }

    public final int hashCode() {
        int iHashCode = this.f81633a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f81634c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f81635d;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "RxShortInfoStyle(cornerRadius=" + this.f81633a + ", backgroundColor=" + this.b + ", width=" + this.f81634c + ", height=" + this.f81635d + ")";
    }
}

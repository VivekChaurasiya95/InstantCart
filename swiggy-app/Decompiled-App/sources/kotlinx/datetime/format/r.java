package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements kotlinx.datetime.internal.format.parser.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f88339a;
    public Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f88340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f88341d;

    public r(Boolean bool, Integer num, Integer num2, Integer num3) {
        this.f88339a = bool;
        this.b = num;
        this.f88340c = num2;
        this.f88341d = num3;
    }

    @Override // kotlinx.datetime.internal.format.parser.b
    public final Object copy() {
        return new r(this.f88339a, this.b, this.f88340c, this.f88341d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f88339a, rVar.f88339a) && Intrinsics.e(this.b, rVar.b) && Intrinsics.e(this.f88340c, rVar.f88340c) && Intrinsics.e(this.f88341d, rVar.f88341d);
    }

    public final int hashCode() {
        Boolean bool = this.f88339a;
        int iHashCode = bool != null ? bool.hashCode() : 0;
        Integer num = this.b;
        int iHashCode2 = iHashCode + (num != null ? num.hashCode() : 0);
        Integer num2 = this.f88340c;
        int iHashCode3 = iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        Integer num3 = this.f88341d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        Boolean bool = this.f88339a;
        if (bool != null) {
            str = bool.booleanValue() ? "-" : "+";
        } else {
            str = " ";
        }
        sb.append(str);
        Object obj = this.b;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj2 = this.f88340c;
        if (obj2 == null) {
            obj2 = "??";
        }
        sb.append(obj2);
        sb.append(':');
        Integer num = this.f88341d;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }
}

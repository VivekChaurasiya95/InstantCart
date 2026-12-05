package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements q0, kotlinx.datetime.internal.format.parser.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f88343a;
    public Integer b;

    public s(Integer num, Integer num2) {
        this.f88343a = num;
        this.b = num2;
    }

    @Override // kotlinx.datetime.internal.format.parser.b
    public final Object copy() {
        return new s(this.f88343a, this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f88343a, sVar.f88343a) && Intrinsics.e(this.b, sVar.b);
    }

    public final int hashCode() {
        Integer num = this.f88343a;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @Override // kotlinx.datetime.format.q0
    public final void n(Integer num) {
        this.b = num;
    }

    @Override // kotlinx.datetime.format.q0
    public final Integer q() {
        return this.f88343a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Object obj = this.f88343a;
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append('-');
        Integer num = this.b;
        sb.append(num != null ? num : "??");
        return sb.toString();
    }

    @Override // kotlinx.datetime.format.q0
    public final void u(Integer num) {
        this.f88343a = num;
    }

    @Override // kotlinx.datetime.format.q0
    public final Integer v() {
        return this.b;
    }
}

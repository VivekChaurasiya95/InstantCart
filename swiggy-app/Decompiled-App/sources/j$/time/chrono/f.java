package j$.time.chrono;

import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements TemporalAmount, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f86996e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f86997a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86999d;

    static {
        j$.time.c.c(new Object[]{j$.time.temporal.a.YEARS, j$.time.temporal.a.MONTHS, j$.time.temporal.a.DAYS});
    }

    public f(j jVar, int i2, int i3, int i4) {
        this.f86997a = jVar;
        this.b = i2;
        this.f86998c = i3;
        this.f86999d = i4;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.b == fVar.b && this.f86998c == fVar.f86998c && this.f86999d == fVar.f86999d && this.f86997a.equals(fVar.f86997a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f86997a.hashCode() ^ (Integer.rotateLeft(this.f86999d, 16) + (Integer.rotateLeft(this.f86998c, 8) + this.b));
    }

    @Override // j$.time.temporal.TemporalAmount
    public final Temporal p(Temporal temporal) {
        j jVar = (j) temporal.d(j$.time.temporal.n.b);
        if (jVar != null && !this.f86997a.equals(jVar)) {
            j$.time.g.f("Chronology mismatch, expected: ", this.f86997a.getId(), ", actual: ", jVar.getId());
            return null;
        }
        if (this.f86998c == 0) {
            int i2 = this.b;
            if (i2 != 0) {
                temporal = temporal.b(i2, j$.time.temporal.a.YEARS);
            }
        } else {
            j$.time.temporal.q qVarW = this.f86997a.w(ChronoField.MONTH_OF_YEAR);
            long j2 = (qVarW.f87164a == qVarW.b && qVarW.f87165c == qVarW.f87166d && qVarW.d()) ? (qVarW.f87166d - qVarW.f87164a) + 1 : -1L;
            int i3 = this.b;
            if (j2 > 0) {
                temporal = temporal.b((((long) i3) * j2) + ((long) this.f86998c), j$.time.temporal.a.MONTHS);
            } else {
                if (i3 != 0) {
                    temporal = temporal.b(i3, j$.time.temporal.a.YEARS);
                }
                temporal = temporal.b(this.f86998c, j$.time.temporal.a.MONTHS);
            }
        }
        int i4 = this.f86999d;
        return i4 != 0 ? temporal.b(i4, j$.time.temporal.a.DAYS) : temporal;
    }

    public final String toString() {
        if (this.b == 0 && this.f86998c == 0 && this.f86999d == 0) {
            return this.f86997a.toString() + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f86997a.toString());
        sb.append(" P");
        int i2 = this.b;
        if (i2 != 0) {
            sb.append(i2);
            sb.append('Y');
        }
        int i3 = this.f86998c;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('M');
        }
        int i4 = this.f86999d;
        if (i4 != 0) {
            sb.append(i4);
            sb.append('D');
        }
        return sb.toString();
    }

    public Object writeReplace() {
        return new c0((byte) 9, this);
    }
}

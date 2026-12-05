package j$.time;

import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements TemporalAmount, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f87135d = new o(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87136a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87137c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        c.c(new Object[]{j$.time.temporal.a.YEARS, j$.time.temporal.a.MONTHS, j$.time.temporal.a.DAYS});
    }

    public o(int i2, int i3, int i4) {
        this.f87136a = i2;
        this.b = i3;
        this.f87137c = i4;
    }

    public static o a(int i2, int i3, int i4) {
        return ((i2 | i3) | i4) == 0 ? f87135d : new o(i2, i3, i4);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 14, this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f87136a == oVar.f87136a && this.b == oVar.b && this.f87137c == oVar.f87137c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f87137c, 16) + Integer.rotateLeft(this.b, 8) + this.f87136a;
    }

    @Override // j$.time.temporal.TemporalAmount
    public final Temporal p(Temporal temporal) {
        j$.time.chrono.j jVar = (j$.time.chrono.j) temporal.d(j$.time.temporal.n.b);
        if (jVar != null && !j$.time.chrono.q.f87023c.equals(jVar)) {
            throw new DateTimeException("Chronology mismatch, expected: ISO, actual: " + jVar.getId());
        }
        int i2 = this.b;
        int i3 = this.f87136a;
        if (i2 != 0) {
            long j2 = (((long) i3) * 12) + ((long) i2);
            if (j2 != 0) {
                temporal = temporal.b(j2, j$.time.temporal.a.MONTHS);
            }
        } else if (i3 != 0) {
            temporal = temporal.b(i3, j$.time.temporal.a.YEARS);
        }
        int i4 = this.f87137c;
        return i4 != 0 ? temporal.b(i4, j$.time.temporal.a.DAYS) : temporal;
    }

    public final String toString() {
        if (this == f87135d) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i2 = this.f87136a;
        if (i2 != 0) {
            sb.append(i2);
            sb.append('Y');
        }
        int i3 = this.b;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('M');
        }
        int i4 = this.f87137c;
        if (i4 != 0) {
            sb.append(i4);
            sb.append('D');
        }
        return sb.toString();
    }
}

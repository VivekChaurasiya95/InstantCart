package j$.time.temporal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87164a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f87165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f87166d;

    public q(long j2, long j3, long j4, long j5) {
        this.f87164a = j2;
        this.b = j3;
        this.f87165c = j4;
        this.f87166d = j5;
    }

    public static q f(long j2, long j3) {
        if (j2 <= j3) {
            return new q(j2, j2, j3, j3);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    public static q g(long j2, long j3, long j4) {
        if (j2 > 1) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j3 > j4) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 <= j4) {
            return new q(j2, 1L, j3, j4);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j2 = this.f87164a;
        long j3 = this.b;
        if (j2 > j3) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j4 = this.f87165c;
        long j5 = this.f87166d;
        if (j4 > j5) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j3 > j5) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final int a(long j2, TemporalField temporalField) {
        if (d() && e(j2)) {
            return (int) j2;
        }
        j$.time.g.a(c(j2, temporalField));
        return 0;
    }

    public final void b(long j2, TemporalField temporalField) {
        if (e(j2)) {
            return;
        }
        j$.time.g.a(c(j2, temporalField));
    }

    public final String c(long j2, TemporalField temporalField) {
        if (temporalField == null) {
            return "Invalid value (valid values " + this + "): " + j2;
        }
        return "Invalid value for " + temporalField + " (valid values " + this + "): " + j2;
    }

    public final boolean d() {
        return this.f87164a >= -2147483648L && this.f87166d <= 2147483647L;
    }

    public final boolean e(long j2) {
        return j2 >= this.f87164a && j2 <= this.f87166d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f87164a == qVar.f87164a && this.b == qVar.b && this.f87165c == qVar.f87165c && this.f87166d == qVar.f87166d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f87164a;
        long j3 = this.b;
        long j4 = j2 + (j3 << 16) + (j3 >> 48);
        long j5 = this.f87165c;
        long j6 = j4 + (j5 << 32) + (j5 >> 32);
        long j7 = this.f87166d;
        long j8 = j6 + (j7 << 48) + (j7 >> 16);
        return (int) (j8 ^ (j8 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f87164a);
        if (this.f87164a != this.b) {
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb.append(this.b);
        }
        sb.append(" - ");
        sb.append(this.f87165c);
        if (this.f87165c != this.f87166d) {
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb.append(this.f87166d);
        }
        return sb.toString();
    }
}

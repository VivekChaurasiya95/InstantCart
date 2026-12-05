package j$.time;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.internal.MathMethodsKt;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalTime implements Temporal, j$.time.temporal.l, Comparable<LocalTime>, Serializable {
    public static final LocalTime MAX;
    public static final LocalTime MIN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LocalTime f86966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LocalTime[] f86967f = new LocalTime[24];
    private static final long serialVersionUID = 6414437269572265201L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f86968a;
    public final byte b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte f86969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86970d;

    static {
        int i2 = 0;
        while (true) {
            LocalTime[] localTimeArr = f86967f;
            if (i2 >= localTimeArr.length) {
                LocalTime localTime = localTimeArr[0];
                f86966e = localTime;
                LocalTime localTime2 = localTimeArr[12];
                MIN = localTime;
                MAX = new LocalTime(23, 59, 59, 999999999);
                return;
            }
            localTimeArr[i2] = new LocalTime(i2, 0, 0, 0);
            i2++;
        }
    }

    public LocalTime(int i2, int i3, int i4, int i5) {
        this.f86968a = (byte) i2;
        this.b = (byte) i3;
        this.f86969c = (byte) i4;
        this.f86970d = i5;
    }

    public static LocalTime S(DataInput dataInput) throws IOException {
        int i2;
        int i3;
        int i4 = dataInput.readByte();
        int i5 = 0;
        if (i4 < 0) {
            i4 = ~i4;
            i3 = 0;
            i2 = 0;
        } else {
            byte b = dataInput.readByte();
            if (b < 0) {
                int i6 = ~b;
                i2 = 0;
                i5 = i6;
                i3 = 0;
            } else {
                byte b2 = dataInput.readByte();
                if (b2 < 0) {
                    i3 = ~b2;
                    i2 = 0;
                    i5 = b;
                } else {
                    i2 = dataInput.readInt();
                    i5 = b;
                    i3 = b2;
                }
            }
        }
        return of(i4, i5, i3, i2);
    }

    public static LocalTime of(int i2, int i3, int i4, int i5) {
        ChronoField.HOUR_OF_DAY.P(i2);
        ChronoField.MINUTE_OF_HOUR.P(i3);
        ChronoField.SECOND_OF_MINUTE.P(i4);
        ChronoField.NANO_OF_SECOND.P(i5);
        return p(i2, i3, i4, i5);
    }

    public static LocalTime ofNanoOfDay(long j2) {
        ChronoField.NANO_OF_DAY.P(j2);
        int i2 = (int) (j2 / 3600000000000L);
        long j3 = j2 - (((long) i2) * 3600000000000L);
        int i3 = (int) (j3 / 60000000000L);
        long j4 = j3 - (((long) i3) * 60000000000L);
        int i4 = (int) (j4 / MathMethodsKt.NANOS_PER_SECOND);
        return p(i2, i3, i4, (int) (j4 - (((long) i4) * MathMethodsKt.NANOS_PER_SECOND)));
    }

    public static LocalTime p(int i2, int i3, int i4, int i5) {
        return ((i3 | i4) | i5) == 0 ? f86967f[i2] : new LocalTime(i2, i3, i4, i5);
    }

    public static LocalTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.f87041g;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalTime) dateTimeFormatter.parse(charSequence, new e(2));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 4, this);
    }

    public static LocalTime y(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalTime localTime = (LocalTime) temporalAccessor.d(j$.time.temporal.n.f87163g);
        if (localTime != null) {
            return localTime;
        }
        g.f("Unable to obtain LocalTime from TemporalAccessor: ", temporalAccessor, " of type ", temporalAccessor.getClass().getName());
        return null;
    }

    public final int C(TemporalField temporalField) {
        switch (i.f87128a[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.f86970d;
            case 2:
                throw new j$.time.temporal.p("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.f86970d / 1000;
            case 4:
                throw new j$.time.temporal.p("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.f86970d / 1000000;
            case 6:
                return (int) (toNanoOfDay() / Constants.Network.MAX_PAYLOAD_SIZE);
            case 7:
                return this.f86969c;
            case 8:
                return T();
            case 9:
                return this.b;
            case 10:
                return (this.f86968a * 60) + this.b;
            case 11:
                return this.f86968a % 12;
            case 12:
                int i2 = this.f86968a % 12;
                if (i2 % 12 == 0) {
                    return 12;
                }
                return i2;
            case 13:
                return this.f86968a;
            case 14:
                byte b = this.f86968a;
                if (b == 0) {
                    return 24;
                }
                return b;
            case 15:
                return this.f86968a / 12;
            default:
                throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
        }
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final LocalTime b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (LocalTime) oVar.y(this, j2);
        }
        switch (i.b[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return Q(j2);
            case 2:
                return Q((j2 % 86400000000L) * 1000);
            case 3:
                return Q((j2 % 86400000) * Constants.Network.MAX_PAYLOAD_SIZE);
            case 4:
                return R(j2);
            case 5:
                return P(j2);
            case 6:
                return N(j2);
            case 7:
                return N((j2 % 2) * 12);
            default:
                g.d("Unsupported unit: ", oVar);
                return null;
        }
    }

    public final LocalTime N(long j2) {
        return j2 == 0 ? this : p(((((int) (j2 % 24)) + this.f86968a) + 24) % 24, this.b, this.f86969c, this.f86970d);
    }

    public final LocalTime P(long j2) {
        if (j2 != 0) {
            int i2 = (this.f86968a * 60) + this.b;
            int i3 = ((((int) (j2 % 1440)) + i2) + 1440) % 1440;
            if (i2 != i3) {
                return p(i3 / 60, i3 % 60, this.f86969c, this.f86970d);
            }
        }
        return this;
    }

    public final LocalTime Q(long j2) {
        if (j2 != 0) {
            long nanoOfDay = toNanoOfDay();
            long j3 = (((j2 % 86400000000000L) + nanoOfDay) + 86400000000000L) % 86400000000000L;
            if (nanoOfDay != j3) {
                return p((int) (j3 / 3600000000000L), (int) ((j3 / 60000000000L) % 60), (int) ((j3 / MathMethodsKt.NANOS_PER_SECOND) % 60), (int) (j3 % MathMethodsKt.NANOS_PER_SECOND));
            }
        }
        return this;
    }

    public final LocalTime R(long j2) {
        if (j2 != 0) {
            int i2 = (this.b * 60) + (this.f86968a * 3600) + this.f86969c;
            int i3 = ((((int) (j2 % 86400)) + i2) + 86400) % 86400;
            if (i2 != i3) {
                return p(i3 / 3600, (i3 / 60) % 60, i3 % 60, this.f86970d);
            }
        }
        return this;
    }

    public final int T() {
        return (this.b * 60) + (this.f86968a * 3600) + this.f86969c;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final LocalTime a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (LocalTime) temporalField.N(this, j2);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.P(j2);
        switch (i.f87128a[chronoField.ordinal()]) {
            case 1:
                return V((int) j2);
            case 2:
                return ofNanoOfDay(j2);
            case 3:
                return V(((int) j2) * 1000);
            case 4:
                return ofNanoOfDay(j2 * 1000);
            case 5:
                return V(((int) j2) * 1000000);
            case 6:
                return ofNanoOfDay(j2 * Constants.Network.MAX_PAYLOAD_SIZE);
            case 7:
                int i2 = (int) j2;
                if (this.f86969c != i2) {
                    ChronoField.SECOND_OF_MINUTE.P(i2);
                    return p(this.f86968a, this.b, i2, this.f86970d);
                }
                return this;
            case 8:
                return R(j2 - ((long) T()));
            case 9:
                int i3 = (int) j2;
                if (this.b != i3) {
                    ChronoField.MINUTE_OF_HOUR.P(i3);
                    return p(this.f86968a, i3, this.f86969c, this.f86970d);
                }
                return this;
            case 10:
                return P(j2 - ((long) ((this.f86968a * 60) + this.b)));
            case 11:
                return N(j2 - ((long) (this.f86968a % 12)));
            case 12:
                if (j2 == 12) {
                    j2 = 0;
                }
                return N(j2 - ((long) (this.f86968a % 12)));
            case 13:
                int i4 = (int) j2;
                if (this.f86968a != i4) {
                    ChronoField.HOUR_OF_DAY.P(i4);
                    return p(i4, this.b, this.f86969c, this.f86970d);
                }
                return this;
            case 14:
                if (j2 == 24) {
                    j2 = 0;
                }
                int i5 = (int) j2;
                if (this.f86968a != i5) {
                    ChronoField.HOUR_OF_DAY.P(i5);
                    return p(i5, this.b, this.f86969c, this.f86970d);
                }
                return this;
            case 15:
                return N((j2 - ((long) (this.f86968a / 12))) * 12);
            default:
                throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
        }
    }

    public final LocalTime V(int i2) {
        if (this.f86970d == i2) {
            return this;
        }
        ChronoField.NANO_OF_SECOND.P(i2);
        return p(this.f86968a, this.b, this.f86969c, i2);
    }

    public final void W(DataOutput dataOutput) {
        if (this.f86970d != 0) {
            dataOutput.writeByte(this.f86968a);
            dataOutput.writeByte(this.b);
            dataOutput.writeByte(this.f86969c);
            dataOutput.writeInt(this.f86970d);
            return;
        }
        if (this.f86969c != 0) {
            dataOutput.writeByte(this.f86968a);
            dataOutput.writeByte(this.b);
            dataOutput.writeByte(~this.f86969c);
            return;
        }
        byte b = this.b;
        byte b2 = this.f86968a;
        if (b == 0) {
            dataOutput.writeByte(~b2);
        } else {
            dataOutput.writeByte(b2);
            dataOutput.writeByte(~this.b);
        }
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j2, j$.time.temporal.o oVar) {
        long j3;
        if (j2 == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, oVar);
            j3 = 1;
        } else {
            j3 = -j2;
        }
        return this.b(j3, oVar);
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalTime localTime) {
        int iCompare = Integer.compare(this.f86968a, localTime.f86968a);
        return (iCompare == 0 && (iCompare = Integer.compare(this.b, localTime.b)) == 0 && (iCompare = Integer.compare(this.f86969c, localTime.f86969c)) == 0) ? Integer.compare(this.f86970d, localTime.f86970d) : iCompare;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.b || temporalQuery == j$.time.temporal.n.f87158a || temporalQuery == j$.time.temporal.n.f87161e || temporalQuery == j$.time.temporal.n.f87160d) {
            return null;
        }
        if (temporalQuery == j$.time.temporal.n.f87163g) {
            return this;
        }
        if (temporalQuery == j$.time.temporal.n.f87162f) {
            return null;
        }
        return temporalQuery == j$.time.temporal.n.f87159c ? j$.time.temporal.a.NANOS : temporalQuery.queryFrom(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return (LocalTime) localDate.f(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.f86968a == localTime.f86968a && this.b == localTime.b && this.f86969c == localTime.f86969c && this.f86970d == localTime.f86970d) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(toNanoOfDay(), ChronoField.NANO_OF_DAY);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? C(temporalField) : super.g(temporalField);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).Q();
        }
        return temporalField != null && temporalField.p(this);
    }

    public int hashCode() {
        long nanoOfDay = toNanoOfDay();
        return (int) (nanoOfDay ^ (nanoOfDay >>> 32));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        if (temporalField == ChronoField.NANO_OF_DAY) {
            return toNanoOfDay();
        }
        return temporalField == ChronoField.MICRO_OF_DAY ? toNanoOfDay() / 1000 : C(temporalField);
    }

    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        LocalTime localTimeY = y(temporal);
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.p(this, localTimeY);
        }
        long nanoOfDay = localTimeY.toNanoOfDay() - toNanoOfDay();
        switch (i.b[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return nanoOfDay;
            case 2:
                return nanoOfDay / 1000;
            case 3:
                return nanoOfDay / Constants.Network.MAX_PAYLOAD_SIZE;
            case 4:
                return nanoOfDay / MathMethodsKt.NANOS_PER_SECOND;
            case 5:
                return nanoOfDay / 60000000000L;
            case 6:
                return nanoOfDay / 3600000000000L;
            case 7:
                return nanoOfDay / 43200000000000L;
            default:
                g.d("Unsupported unit: ", oVar);
                return 0L;
        }
    }

    public long toNanoOfDay() {
        return (((long) this.f86969c) * MathMethodsKt.NANOS_PER_SECOND) + (((long) this.b) * 60000000000L) + (((long) this.f86968a) * 3600000000000L) + ((long) this.f86970d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b = this.f86968a;
        byte b2 = this.b;
        byte b3 = this.f86969c;
        int i2 = this.f86970d;
        sb.append(b < 10 ? "0" : "");
        sb.append((int) b);
        sb.append(b2 < 10 ? ":0" : ":");
        sb.append((int) b2);
        if (b3 > 0 || i2 > 0) {
            sb.append(b3 < 10 ? ":0" : ":");
            sb.append((int) b3);
            if (i2 > 0) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                if (i2 % 1000000 == 0) {
                    sb.append(Integer.toString((i2 / 1000000) + 1000).substring(1));
                } else if (i2 % 1000 == 0) {
                    sb.append(Integer.toString((i2 / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i2 + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }
}

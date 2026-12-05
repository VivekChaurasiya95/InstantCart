package j$.time;

import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import j$.time.zone.ZoneRules;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class ZoneOffset extends ZoneId implements TemporalAccessor, j$.time.temporal.l, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient String f86983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentMap f86979d = new ConcurrentHashMap(16, 0.75f, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentMap f86980e = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = ofTotalSeconds(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ZoneOffset f86981f = ofTotalSeconds(-64800);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ZoneOffset f86982g = ofTotalSeconds(64800);

    public ZoneOffset(int i2) {
        String string;
        this.b = i2;
        if (i2 == 0) {
            string = "Z";
        } else {
            int iAbs = Math.abs(i2);
            StringBuilder sb = new StringBuilder();
            int i3 = iAbs / 3600;
            int i4 = (iAbs / 60) % 60;
            sb.append(i2 < 0 ? "-" : "+");
            sb.append(i3 < 10 ? "0" : "");
            sb.append(i3);
            sb.append(i4 < 10 ? ":0" : ":");
            sb.append(i4);
            int i5 = iAbs % 60;
            if (i5 != 0) {
                sb.append(i5 < 10 ? ":0" : ":");
                sb.append(i5);
            }
            string = sb.toString();
        }
        this.f86983c = string;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    public static ZoneOffset P(String str) {
        int iQ;
        int iQ2;
        int iQ3;
        char cCharAt;
        Objects.requireNonNull(str, "offsetId");
        ZoneOffset zoneOffset = (ZoneOffset) ((ConcurrentHashMap) f86980e).get(str);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        int length = str.length();
        if (length != 2) {
            if (length != 3) {
                if (length == 5) {
                    iQ = Q(str, 1, false);
                    iQ2 = Q(str, 3, false);
                } else if (length == 6) {
                    iQ = Q(str, 1, false);
                    iQ2 = Q(str, 4, true);
                } else if (length == 7) {
                    iQ = Q(str, 1, false);
                    iQ2 = Q(str, 3, false);
                    iQ3 = Q(str, 5, false);
                } else {
                    if (length != 9) {
                        g.a("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                        return null;
                    }
                    iQ = Q(str, 1, false);
                    iQ2 = Q(str, 4, true);
                    iQ3 = Q(str, 7, true);
                }
                iQ3 = 0;
            }
            cCharAt = str.charAt(0);
            if (cCharAt != '+' || cCharAt == '-') {
                return cCharAt == '-' ? ofHoursMinutesSeconds(-iQ, -iQ2, -iQ3) : ofHoursMinutesSeconds(iQ, iQ2, iQ3);
            }
            g.a("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
            return null;
        }
        str = str.charAt(0) + "0" + str.charAt(1);
        iQ = Q(str, 1, false);
        iQ2 = 0;
        iQ3 = 0;
        cCharAt = str.charAt(0);
        if (cCharAt != '+') {
        }
        if (cCharAt == '-') {
        }
    }

    public static int Q(CharSequence charSequence, int i2, boolean z) {
        if (z) {
            String str = (String) charSequence;
            if (str.charAt(i2 - 1) != ':') {
                g.i("Invalid ID for ZoneOffset, colon not found when expected: ", str);
                return 0;
            }
        }
        String str2 = (String) charSequence;
        char cCharAt = str2.charAt(i2);
        char cCharAt2 = str2.charAt(i2 + 1);
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9') {
            g.i("Invalid ID for ZoneOffset, non numeric characters found: ", str2);
            return 0;
        }
        return (cCharAt2 - '0') + ((cCharAt - '0') * 10);
    }

    public static ZoneOffset R(DataInput dataInput) {
        byte b = dataInput.readByte();
        return b == 127 ? ofTotalSeconds(dataInput.readInt()) : ofTotalSeconds(b * 900);
    }

    public static ZoneOffset from(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        ZoneOffset zoneOffset = (ZoneOffset) temporalAccessor.d(j$.time.temporal.n.f87160d);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        g.f("Unable to obtain ZoneOffset from TemporalAccessor: ", temporalAccessor, " of type ", temporalAccessor.getClass().getName());
        return null;
    }

    public static ZoneOffset ofHoursMinutesSeconds(int i2, int i3, int i4) {
        if (i2 < -18 || i2 > 18) {
            g.c("Zone offset hours not in valid range: value ", i2, " is not in the range -18 to 18");
            return null;
        }
        if (i2 > 0) {
            if (i3 < 0 || i4 < 0) {
                g.a("Zone offset minutes and seconds must be positive because hours is positive");
                return null;
            }
        } else if (i2 < 0) {
            if (i3 > 0 || i4 > 0) {
                g.a("Zone offset minutes and seconds must be negative because hours is negative");
                return null;
            }
        } else if ((i3 > 0 && i4 < 0) || (i3 < 0 && i4 > 0)) {
            g.a("Zone offset minutes and seconds must have the same sign");
            return null;
        }
        if (i3 < -59 || i3 > 59) {
            g.c("Zone offset minutes not in valid range: value ", i3, " is not in the range -59 to 59");
            return null;
        }
        if (i4 < -59 || i4 > 59) {
            g.c("Zone offset seconds not in valid range: value ", i4, " is not in the range -59 to 59");
            return null;
        }
        if (Math.abs(i2) != 18 || (i3 | i4) == 0) {
            return ofTotalSeconds((i3 * 60) + (i2 * 3600) + i4);
        }
        g.a("Zone offset not in valid range: -18:00 to +18:00");
        return null;
    }

    public static ZoneOffset ofTotalSeconds(int i2) {
        if (i2 < -64800 || i2 > 64800) {
            g.a("Zone offset not in valid range: -18:00 to +18:00");
            return null;
        }
        if (i2 % 900 != 0) {
            return new ZoneOffset(i2);
        }
        Integer numValueOf = Integer.valueOf(i2);
        ConcurrentMap concurrentMap = f86979d;
        ZoneOffset zoneOffset = (ZoneOffset) ((ConcurrentHashMap) concurrentMap).get(numValueOf);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        ((ConcurrentHashMap) concurrentMap).putIfAbsent(numValueOf, new ZoneOffset(i2));
        ZoneOffset zoneOffset2 = (ZoneOffset) ((ConcurrentHashMap) concurrentMap).get(numValueOf);
        ((ConcurrentHashMap) f86980e).putIfAbsent(zoneOffset2.f86983c, zoneOffset2);
        return zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 8, this);
    }

    @Override // j$.time.ZoneId
    public final void N(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(8);
        S(dataOutput);
    }

    public final void S(DataOutput dataOutput) {
        int i2 = this.b;
        int i3 = i2 % 900 == 0 ? i2 / 900 : 127;
        dataOutput.writeByte(i3);
        if (i3 == 127) {
            dataOutput.writeInt(i2);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.b - this.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        return (temporalQuery == j$.time.temporal.n.f87160d || temporalQuery == j$.time.temporal.n.f87161e) ? this : super.d(temporalQuery);
    }

    @Override // j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZoneOffset) && this.b == ((ZoneOffset) obj).b;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(this.b, ChronoField.OFFSET_SECONDS);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        if (temporalField == ChronoField.OFFSET_SECONDS) {
            return this.b;
        }
        if (temporalField instanceof ChronoField) {
            throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
        }
        return super.k(temporalField).a(j(temporalField), temporalField);
    }

    @Override // j$.time.ZoneId
    public final String getId() {
        return this.f86983c;
    }

    @Override // j$.time.ZoneId
    public final ZoneRules getRules() {
        return new ZoneRules(this);
    }

    public int getTotalSeconds() {
        return this.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField == ChronoField.OFFSET_SECONDS;
        }
        return temporalField != null && temporalField.p(this);
    }

    @Override // j$.time.ZoneId
    public int hashCode() {
        return this.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (temporalField == ChronoField.OFFSET_SECONDS) {
            return this.b;
        }
        if (temporalField instanceof ChronoField) {
            throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
        }
        return temporalField.H(this);
    }

    @Override // j$.time.ZoneId
    public String toString() {
        return this.f86983c;
    }
}

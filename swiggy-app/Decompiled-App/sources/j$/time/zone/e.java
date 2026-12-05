package j$.time.zone;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import j$.time.DayOfWeek;
import j$.time.LocalTime;
import j$.time.Month;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoField;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f87201a;
    public final byte b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DayOfWeek f87202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LocalTime f87203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f87204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f87205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ZoneOffset f87206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ZoneOffset f87207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ZoneOffset f87208i;

    public e(Month month, int i2, DayOfWeek dayOfWeek, LocalTime localTime, boolean z, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f87201a = month;
        this.b = (byte) i2;
        this.f87202c = dayOfWeek;
        this.f87203d = localTime;
        this.f87204e = z;
        this.f87205f = dVar;
        this.f87206g = zoneOffset;
        this.f87207h = zoneOffset2;
        this.f87208i = zoneOffset3;
    }

    public static e a(DataInput dataInput) {
        LocalTime localTimeP;
        int totalSeconds;
        int totalSeconds2;
        int i2 = dataInput.readInt();
        Month monthH = Month.H(i2 >>> 28);
        int i3 = ((264241152 & i2) >>> 22) - 32;
        int i4 = (3670016 & i2) >>> 19;
        DayOfWeek dayOfWeekP = i4 == 0 ? null : DayOfWeek.p(i4);
        int i5 = (507904 & i2) >>> 14;
        d dVar = d.values()[(i2 & 12288) >>> 12];
        int i6 = (i2 & 4080) >>> 4;
        int i7 = (i2 & 12) >>> 2;
        int i8 = i2 & 3;
        if (i5 == 31) {
            long j2 = dataInput.readInt();
            LocalTime localTime = LocalTime.MIN;
            ChronoField.SECOND_OF_DAY.P(j2);
            int i9 = (int) (j2 / 3600);
            long j3 = j2 - ((long) (i9 * 3600));
            int i10 = (int) (j3 / 60);
            localTimeP = LocalTime.p(i9, i10, (int) (j3 - ((long) (i10 * 60))), 0);
        } else {
            int i11 = i5 % 24;
            LocalTime localTime2 = LocalTime.MIN;
            ChronoField.HOUR_OF_DAY.P(i11);
            localTimeP = LocalTime.f86967f[i11];
        }
        ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(i6 == 255 ? dataInput.readInt() : (i6 - 128) * 900);
        if (i7 == 3) {
            totalSeconds = dataInput.readInt();
        } else {
            totalSeconds = (i7 * 1800) + zoneOffsetOfTotalSeconds.getTotalSeconds();
        }
        ZoneOffset zoneOffsetOfTotalSeconds2 = ZoneOffset.ofTotalSeconds(totalSeconds);
        if (i8 == 3) {
            totalSeconds2 = dataInput.readInt();
        } else {
            totalSeconds2 = (i8 * 1800) + zoneOffsetOfTotalSeconds.getTotalSeconds();
        }
        ZoneOffset zoneOffsetOfTotalSeconds3 = ZoneOffset.ofTotalSeconds(totalSeconds2);
        boolean z = i5 == 24;
        Objects.requireNonNull(monthH, EntityTileTextContainer.MONTH);
        Objects.requireNonNull(localTimeP, "time");
        Objects.requireNonNull(dVar, "timeDefnition");
        Objects.requireNonNull(zoneOffsetOfTotalSeconds, "standardOffset");
        Objects.requireNonNull(zoneOffsetOfTotalSeconds2, "offsetBefore");
        Objects.requireNonNull(zoneOffsetOfTotalSeconds3, "offsetAfter");
        if (i3 < -28 || i3 > 31 || i3 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z && !localTimeP.equals(LocalTime.f86966e)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (localTimeP.f86970d == 0) {
            return new e(monthH, i3, dayOfWeekP, localTimeP, z, dVar, zoneOffsetOfTotalSeconds, zoneOffsetOfTotalSeconds2, zoneOffsetOfTotalSeconds3);
        }
        throw new IllegalArgumentException("Time's nano-of-second must be zero");
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final void b(DataOutput dataOutput) {
        byte b;
        int iT = this.f87204e ? 86400 : this.f87203d.T();
        int totalSeconds = this.f87206g.getTotalSeconds();
        int totalSeconds2 = this.f87207h.getTotalSeconds() - totalSeconds;
        int totalSeconds3 = this.f87208i.getTotalSeconds() - totalSeconds;
        if (iT % 3600 == 0) {
            b = this.f87204e ? (byte) 24 : this.f87203d.f86968a;
        } else {
            b = 31;
        }
        int i2 = totalSeconds % 900 == 0 ? (totalSeconds / 900) + 128 : 255;
        int i3 = (totalSeconds2 == 0 || totalSeconds2 == 1800 || totalSeconds2 == 3600) ? totalSeconds2 / 1800 : 3;
        int i4 = (totalSeconds3 == 0 || totalSeconds3 == 1800 || totalSeconds3 == 3600) ? totalSeconds3 / 1800 : 3;
        DayOfWeek dayOfWeek = this.f87202c;
        dataOutput.writeInt((this.f87201a.getValue() << 28) + ((this.b + 32) << 22) + ((dayOfWeek == null ? 0 : dayOfWeek.getValue()) << 19) + (b << 14) + (this.f87205f.ordinal() << 12) + (i2 << 4) + (i3 << 2) + i4);
        if (b == 31) {
            dataOutput.writeInt(iT);
        }
        if (i2 == 255) {
            dataOutput.writeInt(totalSeconds);
        }
        if (i3 == 3) {
            dataOutput.writeInt(this.f87207h.getTotalSeconds());
        }
        if (i4 == 3) {
            dataOutput.writeInt(this.f87208i.getTotalSeconds());
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f87201a == eVar.f87201a && this.b == eVar.b && this.f87202c == eVar.f87202c && this.f87205f == eVar.f87205f && this.f87203d.equals(eVar.f87203d) && this.f87204e == eVar.f87204e && this.f87206g.equals(eVar.f87206g) && this.f87207h.equals(eVar.f87207h) && this.f87208i.equals(eVar.f87208i);
    }

    public final int hashCode() {
        int iT = ((this.f87203d.T() + (this.f87204e ? 1 : 0)) << 15) + (this.f87201a.ordinal() << 11) + ((this.b + 32) << 5);
        DayOfWeek dayOfWeek = this.f87202c;
        return this.f87208i.hashCode() ^ ((this.f87206g.hashCode() ^ (this.f87205f.ordinal() + (iT + ((dayOfWeek == null ? 7 : dayOfWeek.ordinal()) << 2)))) ^ this.f87207h.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        sb.append(this.f87208i.b - this.f87207h.b > 0 ? "Gap " : "Overlap ");
        sb.append(this.f87207h);
        sb.append(" to ");
        sb.append(this.f87208i);
        sb.append(", ");
        DayOfWeek dayOfWeek = this.f87202c;
        if (dayOfWeek != null) {
            byte b = this.b;
            if (b == -1) {
                sb.append(dayOfWeek.name());
                sb.append(" on or before last day of ");
                sb.append(this.f87201a.name());
            } else if (b < 0) {
                sb.append(dayOfWeek.name());
                sb.append(" on or before last day minus ");
                sb.append((-this.b) - 1);
                sb.append(" of ");
                sb.append(this.f87201a.name());
            } else {
                sb.append(dayOfWeek.name());
                sb.append(" on or after ");
                sb.append(this.f87201a.name());
                sb.append(SafeJsonPrimitive.NULL_CHAR);
                sb.append((int) this.b);
            }
        } else {
            sb.append(this.f87201a.name());
            sb.append(SafeJsonPrimitive.NULL_CHAR);
            sb.append((int) this.b);
        }
        sb.append(" at ");
        sb.append(this.f87204e ? "24:00" : this.f87203d.toString());
        sb.append(" ");
        sb.append(this.f87205f);
        sb.append(", standard offset ");
        sb.append(this.f87206g);
        sb.append(']');
        return sb.toString();
    }
}

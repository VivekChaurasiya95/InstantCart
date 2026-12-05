package j$.time;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoField;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f87138a;
    public Object b;

    public p(byte b, Object obj) {
        this.f87138a = b;
        this.b = obj;
    }

    public static Object a(byte b, ObjectInput objectInput) throws IOException {
        switch (b) {
            case 1:
                Duration duration = Duration.ZERO;
                return Duration.ofSeconds(objectInput.readLong(), objectInput.readInt());
            case 2:
                Instant instant = Instant.EPOCH;
                return Instant.ofEpochSecond(objectInput.readLong(), objectInput.readInt());
            case 3:
                LocalDate localDate = LocalDate.MIN;
                return LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return LocalTime.S(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.MIN;
                LocalDate localDate2 = LocalDate.MIN;
                return LocalDateTime.of(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.S(objectInput));
            case 6:
                LocalDateTime localDateTime2 = LocalDateTime.MIN;
                LocalDate localDate3 = LocalDate.MIN;
                LocalDateTime localDateTimeOf = LocalDateTime.of(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.S(objectInput));
                ZoneOffset zoneOffsetR = ZoneOffset.R(objectInput);
                ZoneId zoneId = (ZoneId) a(objectInput.readByte(), objectInput);
                Objects.requireNonNull(localDateTimeOf, "localDateTime");
                Objects.requireNonNull(zoneOffsetR, "offset");
                Objects.requireNonNull(zoneId, "zone");
                if (!(zoneId instanceof ZoneOffset) || zoneOffsetR.equals(zoneId)) {
                    return new ZonedDateTime(localDateTimeOf, zoneId, zoneOffsetR);
                }
                throw new IllegalArgumentException("ZoneId must match ZoneOffset");
            case 7:
                int i2 = t.f87142d;
                return ZoneId.y(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.R(objectInput);
            case 9:
                int i3 = OffsetTime.f86974c;
                return new OffsetTime(LocalTime.S(objectInput), ZoneOffset.R(objectInput));
            case 10:
                int i4 = OffsetDateTime.f86972c;
                LocalDate localDate4 = LocalDate.MIN;
                return new OffsetDateTime(LocalDateTime.of(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.S(objectInput)), ZoneOffset.R(objectInput));
            case 11:
                int i5 = r.b;
                return r.p(objectInput.readInt());
            case 12:
                DateTimeFormatter dateTimeFormatter = YearMonth.f86976c;
                return YearMonth.of(objectInput.readInt(), objectInput.readByte());
            case 13:
                int i6 = l.f87131c;
                byte b2 = objectInput.readByte();
                byte b3 = objectInput.readByte();
                Month monthH = Month.H(b2);
                Objects.requireNonNull(monthH, EntityTileTextContainer.MONTH);
                ChronoField.DAY_OF_MONTH.P(b3);
                if (b3 <= monthH.C()) {
                    return new l(monthH.getValue(), b3);
                }
                throw new DateTimeException("Illegal value for DayOfMonth field, value " + ((int) b3) + " is not valid for month " + monthH.name());
            case 14:
                o oVar = o.f87135d;
                return o.a(objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte b = objectInput.readByte();
        this.f87138a = b;
        this.b = a(b, objectInput);
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b = this.f87138a;
        Object obj = this.b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                Duration duration = (Duration) obj;
                objectOutput.writeLong(duration.f86961a);
                objectOutput.writeInt(duration.b);
                return;
            case 2:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.f86962a);
                objectOutput.writeInt(instant.b);
                return;
            case 3:
                LocalDate localDate = (LocalDate) obj;
                objectOutput.writeInt(localDate.f86963a);
                objectOutput.writeByte(localDate.b);
                objectOutput.writeByte(localDate.f86964c);
                return;
            case 4:
                ((LocalTime) obj).W(objectOutput);
                return;
            case 5:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                LocalDate localDate2 = localDateTime.f86965a;
                objectOutput.writeInt(localDate2.f86963a);
                objectOutput.writeByte(localDate2.b);
                objectOutput.writeByte(localDate2.f86964c);
                localDateTime.b.W(objectOutput);
                return;
            case 6:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                LocalDateTime localDateTime2 = zonedDateTime.f86984a;
                LocalDate localDate3 = localDateTime2.f86965a;
                objectOutput.writeInt(localDate3.f86963a);
                objectOutput.writeByte(localDate3.b);
                objectOutput.writeByte(localDate3.f86964c);
                localDateTime2.b.W(objectOutput);
                zonedDateTime.b.S(objectOutput);
                zonedDateTime.f86985c.N(objectOutput);
                return;
            case 7:
                objectOutput.writeUTF(((t) obj).b);
                return;
            case 8:
                ((ZoneOffset) obj).S(objectOutput);
                return;
            case 9:
                OffsetTime offsetTime = (OffsetTime) obj;
                offsetTime.f86975a.W(objectOutput);
                offsetTime.b.S(objectOutput);
                return;
            case 10:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                LocalDateTime localDateTime3 = offsetDateTime.f86973a;
                LocalDate localDate4 = localDateTime3.f86965a;
                objectOutput.writeInt(localDate4.f86963a);
                objectOutput.writeByte(localDate4.b);
                objectOutput.writeByte(localDate4.f86964c);
                localDateTime3.b.W(objectOutput);
                offsetDateTime.b.S(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((r) obj).f87140a);
                return;
            case 12:
                YearMonth yearMonth = (YearMonth) obj;
                objectOutput.writeInt(yearMonth.f86977a);
                objectOutput.writeByte(yearMonth.b);
                return;
            case 13:
                l lVar = (l) obj;
                objectOutput.writeByte(lVar.f87132a);
                objectOutput.writeByte(lVar.b);
                return;
            case 14:
                o oVar = (o) obj;
                objectOutput.writeInt(oVar.f87136a);
                objectOutput.writeInt(oVar.b);
                objectOutput.writeInt(oVar.f87137c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    public p() {
    }
}

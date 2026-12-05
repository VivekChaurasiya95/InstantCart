package kotlinx.datetime;

import j$.time.DateTimeException;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/datetime/Ser;", "Ljava/io/Externalizable;", "", "readResolve", "()Ljava/lang/Object;", "kotlinx-datetime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Ser implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f88300a;
    public Serializable b;

    public Ser(int i2, Serializable serializable) {
        this.f88300a = i2;
        this.b = serializable;
    }

    private final Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Serializable localDate;
        objectInput.getClass();
        byte b = objectInput.readByte();
        this.f88300a = b;
        if (b == 2) {
            j$.time.LocalDate localDateOfEpochDay = j$.time.LocalDate.ofEpochDay(objectInput.readLong());
            localDateOfEpochDay.getClass();
            localDate = new LocalDate(localDateOfEpochDay);
        } else if (b == 3) {
            r rVar = LocalTime.Companion;
            long j2 = objectInput.readLong();
            rVar.getClass();
            try {
                localDate = new LocalTime(j$.time.LocalTime.ofNanoOfDay(j2));
            } catch (DateTimeException e2) {
                com.google.gson.internal.c.q(e2);
                return;
            }
        } else if (b == 4) {
            j$.time.LocalDate localDateOfEpochDay2 = j$.time.LocalDate.ofEpochDay(objectInput.readLong());
            localDateOfEpochDay2.getClass();
            LocalDate localDate2 = new LocalDate(localDateOfEpochDay2);
            r rVar2 = LocalTime.Companion;
            long j3 = objectInput.readLong();
            rVar2.getClass();
            try {
                localDate = new LocalDateTime(localDate2, new LocalTime(j$.time.LocalTime.ofNanoOfDay(j3)));
            } catch (DateTimeException e3) {
                com.google.gson.internal.c.q(e3);
                return;
            }
        } else if (b == 10) {
            localDate = x.a(null, null, Integer.valueOf(objectInput.readInt()));
        } else {
            if (b != 11) {
                com.google.gson.internal.c.r(this.f88300a, "Unknown type tag: ");
                return;
            }
            y yVar = YearMonth.Companion;
            long j4 = objectInput.readLong();
            Lazy lazy = z.f88430a;
            yVar.getClass();
            long j5 = j4 / 12;
            if ((j4 ^ 12) < 0 && j5 * 12 != j4) {
                j5--;
            }
            long j6 = j4 % 12;
            localDate = new YearMonth((int) (j5 + 1970), ((int) (j6 + (12 & (((j6 ^ 12) & ((-j6) | j6)) >> 63)))) + 1);
        }
        this.b = localDate;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeByte(this.f88300a);
        Serializable serializable = this.b;
        int i2 = this.f88300a;
        if (i2 == 2) {
            objectOutput.writeLong(((LocalDate) serializable).f88297a.toEpochDay());
            return;
        }
        if (i2 == 3) {
            objectOutput.writeLong(((LocalTime) serializable).f88299a.toNanoOfDay());
            return;
        }
        if (i2 != 4) {
            if (i2 == 10) {
                objectOutput.writeInt(((UtcOffset) serializable).f88301a.getTotalSeconds());
                return;
            } else {
                if (i2 != 11) {
                    in.swiggy.android.widget.dish.compose.factory.d.d(" for value: ", serializable, "Unknown type tag: ", this.f88300a);
                    return;
                }
                j$.time.YearMonth yearMonth = ((YearMonth) serializable).f88302a;
                Lazy lazy = z.f88430a;
                objectOutput.writeLong((((((long) yearMonth.getYear()) - 1970) * 12) + ((long) yearMonth.getMonthValue())) - 1);
                return;
            }
        }
        j$.time.LocalDateTime localDateTime = ((LocalDateTime) serializable).f88298a;
        j$.time.LocalDate localDate = localDateTime.toLocalDate();
        localDate.getClass();
        new LocalDate(localDate);
        objectOutput.writeLong(localDate.toEpochDay());
        j$.time.LocalTime localTime = localDateTime.toLocalTime();
        localTime.getClass();
        new LocalTime(localTime);
        objectOutput.writeLong(localTime.toNanoOfDay());
    }
}

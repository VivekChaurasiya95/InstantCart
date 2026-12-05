package kotlinx.datetime.format;

import androidx.appcompat.widget.a1;
import j$.time.DateTimeException;
import j$.time.DayOfWeek;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeArithmeticException;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.Month;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements q0, f, kotlinx.datetime.internal.format.parser.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f88328a;
    public Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f88329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f88330d;

    public o(s sVar, Integer num, Integer num2, Integer num3) {
        this.f88328a = sVar;
        this.b = num;
        this.f88329c = num2;
        this.f88330d = num3;
    }

    public final LocalDate a() throws Exception {
        LocalDate localDate;
        s sVar = this.f88328a;
        Integer num = sVar.f88343a;
        u0.a(num, "year");
        int iIntValue = num.intValue();
        Integer num2 = this.f88330d;
        if (num2 == null) {
            Integer num3 = sVar.b;
            u0.a(num3, "monthNumber");
            int iIntValue2 = num3.intValue();
            Integer num4 = this.b;
            u0.a(num4, "day");
            localDate = new LocalDate(iIntValue, iIntValue2, num4.intValue());
        } else {
            LocalDate localDate2 = new LocalDate(iIntValue, 1, 1);
            int iIntValue3 = num2.intValue() - 1;
            kotlinx.datetime.j.Companion.getClass();
            kotlinx.datetime.e eVar = kotlinx.datetime.j.f88409a;
            eVar.getClass();
            long j2 = iIntValue3;
            int i2 = kotlinx.datetime.o.f88412c;
            try {
                long jAddExact = Math.addExact(localDate2.f88297a.toEpochDay(), Math.multiplyExact(j2, eVar.b));
                long j3 = kotlinx.datetime.o.f88411a;
                if (jAddExact > kotlinx.datetime.o.b || j3 > jAddExact) {
                    throw new DateTimeException("The resulting day " + jAddExact + " is out of supported LocalDate range.");
                }
                j$.time.LocalDate localDateOfEpochDay = j$.time.LocalDate.ofEpochDay(jAddExact);
                localDateOfEpochDay.getClass();
                LocalDate localDate3 = new LocalDate(localDateOfEpochDay);
                if (localDateOfEpochDay.getYear() != iIntValue) {
                    throw new DateTimeFormatException("Can not create a LocalDate from the given input: the day of year is " + num2 + ", which is not a valid day of year for the year " + iIntValue);
                }
                if (sVar.b != null) {
                    Month monthA = localDate3.a();
                    monthA.getClass();
                    int iOrdinal = monthA.ordinal() + 1;
                    Integer num5 = sVar.b;
                    if (num5 == null || iOrdinal != num5.intValue()) {
                        StringBuilder sb = new StringBuilder("Can not create a LocalDate from the given input: the day of year is ");
                        sb.append(num2);
                        sb.append(", which is ");
                        sb.append(localDate3.a());
                        sb.append(", but ");
                        throw new DateTimeFormatException(a1.l(sb, sVar.b, " was specified as the month number"));
                    }
                }
                if (this.b != null) {
                    int dayOfMonth = localDateOfEpochDay.getDayOfMonth();
                    Integer num6 = this.b;
                    if (num6 == null || dayOfMonth != num6.intValue()) {
                        StringBuilder sb2 = new StringBuilder("Can not create a LocalDate from the given input: the day of year is ");
                        sb2.append(num2);
                        sb2.append(", which is the day ");
                        sb2.append(localDateOfEpochDay.getDayOfMonth());
                        sb2.append(" of ");
                        sb2.append(localDate3.a());
                        sb2.append(", but ");
                        throw new DateTimeFormatException(a1.l(sb2, this.b, " was specified as the day of month"));
                    }
                }
                localDate = localDate3;
            } catch (Exception e2) {
                if (!(e2 instanceof DateTimeException) && !(e2 instanceof ArithmeticException)) {
                    throw e2;
                }
                throw new DateTimeArithmeticException("The result of adding " + j2 + " of " + eVar + " to " + localDate2 + " is out of LocalDate range.", e2);
            }
        }
        Integer num7 = this.f88329c;
        if (num7 != null) {
            int iIntValue4 = num7.intValue();
            j$.time.LocalDate localDate4 = localDate.f88297a;
            DayOfWeek dayOfWeek = localDate4.getDayOfWeek();
            dayOfWeek.getClass();
            kotlinx.datetime.DayOfWeek dayOfWeek2 = (kotlinx.datetime.DayOfWeek) kotlinx.datetime.DayOfWeek.getEntries().get(dayOfWeek.getValue() - 1);
            dayOfWeek2.getClass();
            if (iIntValue4 != dayOfWeek2.ordinal() + 1) {
                StringBuilder sb3 = new StringBuilder("Can not create a LocalDate from the given input: the day of week is ");
                if (1 > iIntValue4 || iIntValue4 >= 8) {
                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(iIntValue4, "Expected ISO day-of-week number in 1..7, got "));
                    return null;
                }
                sb3.append((kotlinx.datetime.DayOfWeek) kotlinx.datetime.DayOfWeek.getEntries().get(iIntValue4 - 1));
                sb3.append(" but the date is ");
                sb3.append(localDate);
                sb3.append(", which is a ");
                DayOfWeek dayOfWeek3 = localDate4.getDayOfWeek();
                dayOfWeek3.getClass();
                sb3.append((kotlinx.datetime.DayOfWeek) kotlinx.datetime.DayOfWeek.getEntries().get(dayOfWeek3.getValue() - 1));
                throw new DateTimeFormatException(sb3.toString());
            }
        }
        return localDate;
    }

    @Override // kotlinx.datetime.format.f
    public final Integer b() {
        return this.f88329c;
    }

    @Override // kotlinx.datetime.internal.format.parser.b
    public final Object copy() {
        s sVar = this.f88328a;
        return new o(new s(sVar.f88343a, sVar.b), this.b, this.f88329c, this.f88330d);
    }

    @Override // kotlinx.datetime.format.f
    public final void e(Integer num) {
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f88328a, oVar.f88328a) && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f88329c, oVar.f88329c) && Intrinsics.e(this.f88330d, oVar.f88330d);
    }

    @Override // kotlinx.datetime.format.f
    public final void f(Integer num) {
        this.f88329c = num;
    }

    public final int hashCode() {
        int iHashCode = this.f88328a.hashCode() * 29791;
        Integer num = this.b;
        int iHashCode2 = ((num != null ? num.hashCode() : 0) * 961) + iHashCode;
        Integer num2 = this.f88329c;
        int iHashCode3 = ((num2 != null ? num2.hashCode() : 0) * 31) + iHashCode2;
        Integer num3 = this.f88330d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // kotlinx.datetime.format.f
    public final void j(Integer num) {
        this.f88330d = num;
    }

    @Override // kotlinx.datetime.format.q0
    public final void n(Integer num) {
        this.f88328a.b = num;
    }

    @Override // kotlinx.datetime.format.q0
    public final Integer q() {
        return this.f88328a.f88343a;
    }

    @Override // kotlinx.datetime.format.f
    public final Integer s() {
        return this.b;
    }

    @Override // kotlinx.datetime.format.f
    public final Integer t() {
        return this.f88330d;
    }

    public final String toString() {
        Integer num = this.f88330d;
        s sVar = this.f88328a;
        if (num == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(sVar);
            sb.append('-');
            Object obj = this.b;
            if (obj == null) {
                obj = "??";
            }
            sb.append(obj);
            sb.append(" (day of week is ");
            Integer num2 = this.f88329c;
            return androidx.camera.camera2.internal.l.s(sb, num2 != null ? num2 : "??", ')');
        }
        if (this.b == null && sVar.b == null) {
            StringBuilder sb2 = new StringBuilder("(");
            Object obj2 = sVar.f88343a;
            if (obj2 == null) {
                obj2 = "??";
            }
            sb2.append(obj2);
            sb2.append(")-");
            sb2.append(this.f88330d);
            sb2.append(" (day of week is ");
            Integer num3 = this.f88329c;
            return androidx.camera.camera2.internal.l.s(sb2, num3 != null ? num3 : "??", ')');
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sVar);
        sb3.append('-');
        Object obj3 = this.b;
        if (obj3 == null) {
            obj3 = "??";
        }
        sb3.append(obj3);
        sb3.append(" (day of week is ");
        Integer num4 = this.f88329c;
        sb3.append(num4 != null ? num4 : "??");
        sb3.append(", day of year is ");
        sb3.append(this.f88330d);
        sb3.append(')');
        return sb3.toString();
    }

    @Override // kotlinx.datetime.format.q0
    public final void u(Integer num) {
        this.f88328a.f88343a = num;
    }

    @Override // kotlinx.datetime.format.q0
    public final Integer v() {
        return this.f88328a.b;
    }

    public /* synthetic */ o() {
        this(new s(null, null), null, null, null);
    }
}

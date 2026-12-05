package j$.time.format;

import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements e {
    @Override // j$.time.format.e
    public final boolean p(w wVar, StringBuilder sb) {
        Long lA = wVar.a(ChronoField.INSTANT_SECONDS);
        TemporalAccessor temporalAccessor = wVar.f87122a;
        ChronoField chronoField = ChronoField.NANO_OF_SECOND;
        Long lValueOf = temporalAccessor.h(chronoField) ? Long.valueOf(temporalAccessor.j(chronoField)) : null;
        int i2 = 0;
        if (lA == null) {
            return false;
        }
        long jLongValue = lA.longValue();
        int iA = chronoField.b.a(lValueOf != null ? lValueOf.longValue() : 0L, chronoField);
        if (jLongValue >= -62167219200L) {
            long j2 = jLongValue - 253402300800L;
            long jFloorDiv = Math.floorDiv(j2, 315569520000L) + 1;
            LocalDateTime localDateTimeH = LocalDateTime.H(Math.floorMod(j2, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
            if (jFloorDiv > 0) {
                sb.append('+');
                sb.append(jFloorDiv);
            }
            sb.append(localDateTimeH);
            if (localDateTimeH.b.f86969c == 0) {
                sb.append(":00");
            }
        } else {
            long j3 = jLongValue + 62167219200L;
            long j4 = j3 / 315569520000L;
            long j5 = j3 % 315569520000L;
            LocalDateTime localDateTimeH2 = LocalDateTime.H(j5 - 62167219200L, 0, ZoneOffset.UTC);
            int length = sb.length();
            sb.append(localDateTimeH2);
            if (localDateTimeH2.b.f86969c == 0) {
                sb.append(":00");
            }
            if (j4 < 0) {
                if (localDateTimeH2.f86965a.getYear() == -10000) {
                    sb.replace(length, length + 2, Long.toString(j4 - 1));
                } else if (j5 == 0) {
                    sb.insert(length, j4);
                } else {
                    sb.insert(length + 1, Math.abs(j4));
                }
            }
        }
        if (iA > 0) {
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            int i3 = 100000000;
            while (true) {
                if (iA <= 0 && i2 % 3 == 0 && i2 >= -2) {
                    break;
                }
                int i4 = iA / i3;
                sb.append((char) (i4 + 48));
                iA -= i4 * i3;
                i3 /= 10;
                i2++;
            }
        }
        sb.append('Z');
        return true;
    }

    public final String toString() {
        return "Instant()";
    }

    @Override // j$.time.format.e
    public final int y(u uVar, CharSequence charSequence, int i2) {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.a(DateTimeFormatter.ISO_LOCAL_DATE);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral = dateTimeFormatterBuilder.appendLiteral('T');
        ChronoField chronoField = ChronoField.HOUR_OF_DAY;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral2 = dateTimeFormatterBuilderAppendLiteral.appendValue(chronoField, 2).appendLiteral(':');
        ChronoField chronoField2 = ChronoField.MINUTE_OF_HOUR;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral3 = dateTimeFormatterBuilderAppendLiteral2.appendValue(chronoField2, 2).appendLiteral(':');
        ChronoField chronoField3 = ChronoField.SECOND_OF_MINUTE;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue = dateTimeFormatterBuilderAppendLiteral3.appendValue(chronoField3, 2);
        ChronoField chronoField4 = ChronoField.NANO_OF_SECOND;
        int i3 = 1;
        dateTimeFormatterBuilderAppendValue.b(chronoField4, 0, 9, true);
        d dVar = dateTimeFormatterBuilderAppendValue.appendLiteral('Z').toFormatter().f87043a;
        if (dVar.b) {
            dVar = new d(dVar.f87069a, false);
        }
        u uVar2 = new u(uVar.f87115a);
        uVar2.b = uVar.b;
        uVar2.f87116c = uVar.f87116c;
        int iY = dVar.y(uVar2, charSequence, i2);
        if (iY < 0) {
            return iY;
        }
        long jLongValue = uVar2.d(ChronoField.YEAR).longValue();
        int iIntValue = uVar2.d(ChronoField.MONTH_OF_YEAR).intValue();
        int iIntValue2 = uVar2.d(ChronoField.DAY_OF_MONTH).intValue();
        int iIntValue3 = uVar2.d(chronoField).intValue();
        int iIntValue4 = uVar2.d(chronoField2).intValue();
        Long lD = uVar2.d(chronoField3);
        Long lD2 = uVar2.d(chronoField4);
        int iIntValue5 = lD != null ? lD.intValue() : 0;
        int iIntValue6 = lD2 != null ? lD2.intValue() : 0;
        if (iIntValue3 == 24 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0) {
            iIntValue3 = 0;
        } else if (iIntValue3 == 23 && iIntValue4 == 59 && iIntValue5 == 60) {
            uVar.c().f87062d = true;
            i3 = 0;
            iIntValue5 = 59;
        } else {
            i3 = 0;
        }
        int i4 = ((int) jLongValue) % 10000;
        try {
            LocalDateTime localDateTime = LocalDateTime.MIN;
            return uVar.f(chronoField4, iIntValue6, i2, uVar.f(ChronoField.INSTANT_SECONDS, new LocalDateTime(LocalDate.of(i4, iIntValue, iIntValue2), LocalTime.of(iIntValue3, iIntValue4, iIntValue5, 0)).P(i3).u(ZoneOffset.UTC) + Math.multiplyExact(jLongValue / 10000, 315569520000L), i2, iY));
        } catch (RuntimeException unused) {
            return ~i2;
        }
    }
}

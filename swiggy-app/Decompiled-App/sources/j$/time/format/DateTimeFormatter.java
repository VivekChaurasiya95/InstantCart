package j$.time.format;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter ISO_INSTANT;
    public static final DateTimeFormatter ISO_LOCAL_DATE;
    public static final DateTimeFormatter ISO_OFFSET_DATE_TIME;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DateTimeFormatter f87041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DateTimeFormatter f87042h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f87043a;
    public final Locale b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f87044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f87045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j$.time.chrono.j f87046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ZoneId f87047f;

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        ChronoField chronoField = ChronoField.YEAR;
        SignStyle signStyle = SignStyle.EXCEEDS_PAD;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral = dateTimeFormatterBuilder.appendValue(chronoField, 4, 10, signStyle).appendLiteral('-');
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral2 = dateTimeFormatterBuilderAppendLiteral.appendValue(chronoField2, 2).appendLiteral('-');
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue = dateTimeFormatterBuilderAppendLiteral2.appendValue(chronoField3, 2);
        c0 c0Var = c0.STRICT;
        j$.time.chrono.q qVar = j$.time.chrono.q.f87023c;
        DateTimeFormatter dateTimeFormatterL = dateTimeFormatterBuilderAppendValue.l(c0Var, qVar);
        ISO_LOCAL_DATE = dateTimeFormatterL;
        DateTimeFormatterBuilder caseInsensitive = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive.a(dateTimeFormatterL);
        caseInsensitive.appendOffsetId().l(c0Var, qVar);
        DateTimeFormatterBuilder caseInsensitive2 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive2.a(dateTimeFormatterL);
        caseInsensitive2.k();
        caseInsensitive2.appendOffsetId().l(c0Var, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = new DateTimeFormatterBuilder();
        ChronoField chronoField4 = ChronoField.HOUR_OF_DAY;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral3 = dateTimeFormatterBuilder2.appendValue(chronoField4, 2).appendLiteral(':');
        ChronoField chronoField5 = ChronoField.MINUTE_OF_HOUR;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue2 = dateTimeFormatterBuilderAppendLiteral3.appendValue(chronoField5, 2);
        dateTimeFormatterBuilderAppendValue2.k();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral4 = dateTimeFormatterBuilderAppendValue2.appendLiteral(':');
        ChronoField chronoField6 = ChronoField.SECOND_OF_MINUTE;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue3 = dateTimeFormatterBuilderAppendLiteral4.appendValue(chronoField6, 2);
        dateTimeFormatterBuilderAppendValue3.k();
        dateTimeFormatterBuilderAppendValue3.b(ChronoField.NANO_OF_SECOND, 0, 9, true);
        DateTimeFormatter dateTimeFormatterL2 = dateTimeFormatterBuilderAppendValue3.l(c0Var, null);
        f87041g = dateTimeFormatterL2;
        DateTimeFormatterBuilder caseInsensitive3 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive3.a(dateTimeFormatterL2);
        caseInsensitive3.appendOffsetId().l(c0Var, null);
        DateTimeFormatterBuilder caseInsensitive4 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive4.a(dateTimeFormatterL2);
        caseInsensitive4.k();
        caseInsensitive4.appendOffsetId().l(c0Var, null);
        DateTimeFormatterBuilder caseInsensitive5 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive5.a(dateTimeFormatterL);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral5 = caseInsensitive5.appendLiteral('T');
        dateTimeFormatterBuilderAppendLiteral5.a(dateTimeFormatterL2);
        DateTimeFormatter dateTimeFormatterL3 = dateTimeFormatterBuilderAppendLiteral5.l(c0Var, qVar);
        f87042h = dateTimeFormatterL3;
        DateTimeFormatterBuilder caseInsensitive6 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive6.a(dateTimeFormatterL3);
        p pVar = p.LENIENT;
        caseInsensitive6.c(pVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendOffsetId = caseInsensitive6.appendOffsetId();
        p pVar2 = p.STRICT;
        dateTimeFormatterBuilderAppendOffsetId.c(pVar2);
        DateTimeFormatter dateTimeFormatterL4 = dateTimeFormatterBuilderAppendOffsetId.l(c0Var, qVar);
        ISO_OFFSET_DATE_TIME = dateTimeFormatterL4;
        DateTimeFormatterBuilder dateTimeFormatterBuilder3 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder3.a(dateTimeFormatterL4);
        dateTimeFormatterBuilder3.k();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral6 = dateTimeFormatterBuilder3.appendLiteral('[');
        p pVar3 = p.SENSITIVE;
        dateTimeFormatterBuilderAppendLiteral6.c(pVar3);
        j$.time.e eVar = DateTimeFormatterBuilder.f87048h;
        dateTimeFormatterBuilderAppendLiteral6.c(new s(eVar, "ZoneRegionId()"));
        dateTimeFormatterBuilderAppendLiteral6.appendLiteral(']').l(c0Var, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilder4 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder4.a(dateTimeFormatterL3);
        dateTimeFormatterBuilder4.k();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendOffsetId2 = dateTimeFormatterBuilder4.appendOffsetId();
        dateTimeFormatterBuilderAppendOffsetId2.k();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral7 = dateTimeFormatterBuilderAppendOffsetId2.appendLiteral('[');
        dateTimeFormatterBuilderAppendLiteral7.c(pVar3);
        dateTimeFormatterBuilderAppendLiteral7.c(new s(eVar, "ZoneRegionId()"));
        dateTimeFormatterBuilderAppendLiteral7.appendLiteral(']').l(c0Var, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue4 = new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(chronoField, 4, 10, signStyle).appendLiteral('-').appendValue(ChronoField.DAY_OF_YEAR, 3);
        dateTimeFormatterBuilderAppendValue4.k();
        dateTimeFormatterBuilderAppendValue4.appendOffsetId().l(c0Var, qVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue5 = new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(j$.time.temporal.i.f87151c, 4, 10, signStyle);
        dateTimeFormatterBuilderAppendValue5.d("-W");
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral8 = dateTimeFormatterBuilderAppendValue5.appendValue(j$.time.temporal.i.b, 2).appendLiteral('-');
        ChronoField chronoField7 = ChronoField.DAY_OF_WEEK;
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue6 = dateTimeFormatterBuilderAppendLiteral8.appendValue(chronoField7, 1);
        dateTimeFormatterBuilderAppendValue6.k();
        dateTimeFormatterBuilderAppendValue6.appendOffsetId().l(c0Var, qVar);
        DateTimeFormatterBuilder caseInsensitive7 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive7.getClass();
        caseInsensitive7.c(new g());
        ISO_INSTANT = caseInsensitive7.l(c0Var, null);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue7 = new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(chronoField, 4).appendValue(chronoField2, 2).appendValue(chronoField3, 2);
        dateTimeFormatterBuilderAppendValue7.k();
        dateTimeFormatterBuilderAppendValue7.c(pVar);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendOffset = dateTimeFormatterBuilderAppendValue7.appendOffset("+HHMMss", "Z");
        dateTimeFormatterBuilderAppendOffset.c(pVar2);
        dateTimeFormatterBuilderAppendOffset.l(c0Var, qVar);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        DateTimeFormatterBuilder caseInsensitive8 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive8.c(pVar);
        caseInsensitive8.k();
        caseInsensitive8.f(chronoField7, map);
        caseInsensitive8.d(", ");
        caseInsensitive8.j();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendLiteral9 = caseInsensitive8.appendValue(chronoField3, 1, 2, SignStyle.NOT_NEGATIVE).appendLiteral(SafeJsonPrimitive.NULL_CHAR);
        dateTimeFormatterBuilderAppendLiteral9.f(chronoField2, map2);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue8 = dateTimeFormatterBuilderAppendLiteral9.appendLiteral(SafeJsonPrimitive.NULL_CHAR).appendValue(chronoField, 4).appendLiteral(SafeJsonPrimitive.NULL_CHAR).appendValue(chronoField4, 2).appendLiteral(':').appendValue(chronoField5, 2);
        dateTimeFormatterBuilderAppendValue8.k();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendValue9 = dateTimeFormatterBuilderAppendValue8.appendLiteral(':').appendValue(chronoField6, 2);
        dateTimeFormatterBuilderAppendValue9.j();
        dateTimeFormatterBuilderAppendValue9.appendLiteral(SafeJsonPrimitive.NULL_CHAR).appendOffset("+HHMM", "GMT").l(c0.SMART, qVar);
    }

    public DateTimeFormatter(d dVar, Locale locale, a0 a0Var, c0 c0Var, j$.time.chrono.j jVar, ZoneId zoneId) {
        Objects.requireNonNull(dVar, "printerParser");
        this.f87043a = dVar;
        Objects.requireNonNull(locale, "locale");
        this.b = locale;
        Objects.requireNonNull(a0Var, "decimalStyle");
        this.f87044c = a0Var;
        Objects.requireNonNull(c0Var, "resolverStyle");
        this.f87045d = c0Var;
        this.f87046e = jVar;
        this.f87047f = zoneId;
    }

    public static DateTimeParseException a(CharSequence charSequence, RuntimeException runtimeException) {
        String string;
        if (charSequence.length() > 64) {
            string = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            string = charSequence.toString();
        }
        DateTimeParseException dateTimeParseException = new DateTimeParseException("Text '" + string + "' could not be parsed: " + runtimeException.getMessage(), runtimeException);
        charSequence.toString();
        return dateTimeParseException;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0187  */
    /* JADX WARN: Code duplicated, block: B:110:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x018e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0207  */
    /* JADX WARN: Code duplicated, block: B:249:0x0370  */
    /* JADX WARN: Code duplicated, block: B:251:0x037a  */
    /* JADX WARN: Code duplicated, block: B:252:0x037e  */
    /* JADX WARN: Code duplicated, block: B:285:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0389 A[SYNTHETIC] */
    public static DateTimeFormatter ofPattern(String str) {
        String strSubstring;
        boolean z;
        int i2;
        int i3;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        Objects.requireNonNull(str, "pattern");
        int i4 = 0;
        while (i4 < str.length()) {
            char cCharAt = str.charAt(i4);
            if ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= 'a' && cCharAt <= 'z')) {
                int i5 = i4 + 1;
                while (i5 < str.length() && str.charAt(i5) == cCharAt) {
                    i5++;
                }
                int i6 = i5 - i4;
                if (cCharAt == 'p') {
                    if (i5 >= str.length() || (((cCharAt = str.charAt(i5)) < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z'))) {
                        i2 = i5;
                        i3 = i6;
                        i6 = 0;
                    } else {
                        i2 = i5 + 1;
                        while (i2 < str.length() && str.charAt(i2) == cCharAt) {
                            i2++;
                        }
                        i3 = i2 - i5;
                    }
                    if (i6 == 0) {
                        throw new IllegalArgumentException("Pad letter 'p' must be followed by valid pad pattern: ".concat(str));
                    }
                    if (i6 < 1) {
                        j$.time.g.k("The pad width must be at least one but was ", i6);
                        return null;
                    }
                    DateTimeFormatterBuilder dateTimeFormatterBuilder2 = dateTimeFormatterBuilder.f87050a;
                    dateTimeFormatterBuilder2.f87053e = i6;
                    dateTimeFormatterBuilder2.f87054f = SafeJsonPrimitive.NULL_CHAR;
                    dateTimeFormatterBuilder2.f87055g = -1;
                    i6 = i3;
                    i5 = i2;
                }
                TemporalField temporalField = (TemporalField) ((HashMap) DateTimeFormatterBuilder.f87049i).get(Character.valueOf(cCharAt));
                if (temporalField != null) {
                    if (cCharAt == 'A') {
                        dateTimeFormatterBuilder.appendValue(temporalField, i6, 19, SignStyle.NOT_NEGATIVE);
                    } else {
                        if (cCharAt == 'Q') {
                            z = false;
                        } else if (cCharAt == 'S') {
                            dateTimeFormatterBuilder.b(ChronoField.NANO_OF_SECOND, i6, i6, false);
                        } else if (cCharAt == 'a') {
                            if (i6 != 1) {
                                j$.time.g.h("Too many pattern letters: ", cCharAt);
                                return null;
                            }
                            dateTimeFormatterBuilder.g(temporalField, d0.SHORT);
                        } else if (cCharAt == 'k') {
                            if (i6 == 1) {
                                dateTimeFormatterBuilder.i(temporalField);
                            } else {
                                if (i6 == 2) {
                                    j$.time.g.h("Too many pattern letters: ", cCharAt);
                                    return null;
                                }
                                dateTimeFormatterBuilder.appendValue(temporalField, i6);
                            }
                        } else if (cCharAt == 'q') {
                            z = true;
                        } else if (cCharAt == 's') {
                            if (i6 == 1) {
                                dateTimeFormatterBuilder.i(temporalField);
                            } else {
                                if (i6 == 2) {
                                    j$.time.g.h("Too many pattern letters: ", cCharAt);
                                    return null;
                                }
                                dateTimeFormatterBuilder.appendValue(temporalField, i6);
                            }
                        } else if (cCharAt == 'u' || cCharAt == 'y') {
                            if (i6 == 2) {
                                LocalDate localDate = o.f87099h;
                                Objects.requireNonNull(localDate, "baseDate");
                                dateTimeFormatterBuilder.h(new o(temporalField, 2, 2, localDate, 0));
                            } else if (i6 < 4) {
                                dateTimeFormatterBuilder.appendValue(temporalField, i6, 19, SignStyle.NORMAL);
                            } else {
                                dateTimeFormatterBuilder.appendValue(temporalField, i6, 19, SignStyle.EXCEEDS_PAD);
                            }
                        } else if (cCharAt == 'g') {
                            dateTimeFormatterBuilder.appendValue(temporalField, i6, 19, SignStyle.NORMAL);
                        } else if (cCharAt == 'h' || cCharAt == 'm') {
                            if (i6 == 1) {
                                dateTimeFormatterBuilder.i(temporalField);
                            } else {
                                if (i6 == 2) {
                                    j$.time.g.h("Too many pattern letters: ", cCharAt);
                                    return null;
                                }
                                dateTimeFormatterBuilder.appendValue(temporalField, i6);
                            }
                        } else if (cCharAt != 'n') {
                            switch (cCharAt) {
                                case 'D':
                                    if (i6 == 1) {
                                        dateTimeFormatterBuilder.i(temporalField);
                                    } else {
                                        if (i6 != 2 && i6 != 3) {
                                            j$.time.g.h("Too many pattern letters: ", cCharAt);
                                            return null;
                                        }
                                        dateTimeFormatterBuilder.appendValue(temporalField, i6, 3, SignStyle.NOT_NEGATIVE);
                                    }
                                    break;
                                case 'E':
                                    z = false;
                                    break;
                                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                                    if (i6 != 1) {
                                        j$.time.g.h("Too many pattern letters: ", cCharAt);
                                        return null;
                                    }
                                    dateTimeFormatterBuilder.i(temporalField);
                                    break;
                                    break;
                                case 'G':
                                    if (i6 == 1 || i6 == 2 || i6 == 3) {
                                        dateTimeFormatterBuilder.g(temporalField, d0.SHORT);
                                    } else if (i6 == 4) {
                                        dateTimeFormatterBuilder.g(temporalField, d0.FULL);
                                    } else {
                                        if (i6 != 5) {
                                            j$.time.g.h("Too many pattern letters: ", cCharAt);
                                            return null;
                                        }
                                        dateTimeFormatterBuilder.g(temporalField, d0.NARROW);
                                    }
                                    break;
                                default:
                                    switch (cCharAt) {
                                        case 'K':
                                            break;
                                        case 'L':
                                            z = true;
                                            break;
                                        case 'M':
                                            z = false;
                                            break;
                                        case 'N':
                                            dateTimeFormatterBuilder.appendValue(temporalField, i6, 19, SignStyle.NOT_NEGATIVE);
                                            break;
                                        default:
                                            switch (cCharAt) {
                                                case 'c':
                                                    if (i6 == 1) {
                                                        int i7 = i6;
                                                        dateTimeFormatterBuilder.h(new r(cCharAt, i7, i7, i7, 0));
                                                    } else {
                                                        if (i6 == 2) {
                                                            throw new IllegalArgumentException("Invalid pattern \"cc\"");
                                                        }
                                                        z = true;
                                                    }
                                                    break;
                                                case 'd':
                                                    break;
                                                case 'e':
                                                    z = false;
                                                    break;
                                                default:
                                                    if (i6 != 1) {
                                                        dateTimeFormatterBuilder.appendValue(temporalField, i6);
                                                    } else {
                                                        dateTimeFormatterBuilder.i(temporalField);
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                case 'H':
                                    if (i6 == 1) {
                                        dateTimeFormatterBuilder.i(temporalField);
                                    } else {
                                        if (i6 == 2) {
                                            j$.time.g.h("Too many pattern letters: ", cCharAt);
                                            return null;
                                        }
                                        dateTimeFormatterBuilder.appendValue(temporalField, i6);
                                    }
                                    break;
                            }
                        } else {
                            dateTimeFormatterBuilder.appendValue(temporalField, i6, 19, SignStyle.NOT_NEGATIVE);
                        }
                        if (i6 == 1 || i6 == 2) {
                            if (cCharAt == 'e') {
                                int i8 = i6;
                                dateTimeFormatterBuilder.h(new r(cCharAt, i8, i8, i8, 0));
                            } else if (cCharAt == 'E') {
                                dateTimeFormatterBuilder.g(temporalField, d0.SHORT);
                            } else if (i6 == 1) {
                                dateTimeFormatterBuilder.i(temporalField);
                            } else {
                                dateTimeFormatterBuilder.appendValue(temporalField, 2);
                            }
                        } else if (i6 == 3) {
                            dateTimeFormatterBuilder.g(temporalField, z ? d0.SHORT_STANDALONE : d0.SHORT);
                        } else if (i6 == 4) {
                            dateTimeFormatterBuilder.g(temporalField, z ? d0.FULL_STANDALONE : d0.FULL);
                        } else {
                            if (i6 != 5) {
                                j$.time.g.h("Too many pattern letters: ", cCharAt);
                                return null;
                            }
                            dateTimeFormatterBuilder.g(temporalField, z ? d0.NARROW_STANDALONE : d0.NARROW);
                        }
                    }
                } else if (cCharAt == 'z') {
                    if (i6 > 4) {
                        j$.time.g.h("Too many pattern letters: ", cCharAt);
                        return null;
                    }
                    if (i6 == 4) {
                        dateTimeFormatterBuilder.c(new t(d0.FULL, false));
                    } else {
                        dateTimeFormatterBuilder.c(new t(d0.SHORT, false));
                    }
                } else if (cCharAt == 'V') {
                    if (i6 != 2) {
                        j$.time.g.h("Pattern letter count must be 2: ", cCharAt);
                        return null;
                    }
                    dateTimeFormatterBuilder.c(new s(j$.time.temporal.n.f87158a, "ZoneId()"));
                } else if (cCharAt != 'v') {
                    String str2 = "+0000";
                    if (cCharAt == 'Z') {
                        if (i6 < 4) {
                            dateTimeFormatterBuilder.appendOffset("+HHMM", "+0000");
                        } else if (i6 == 4) {
                            dateTimeFormatterBuilder.e(d0.FULL);
                        } else {
                            if (i6 != 5) {
                                j$.time.g.h("Too many pattern letters: ", cCharAt);
                                return null;
                            }
                            dateTimeFormatterBuilder.appendOffset("+HH:MM:ss", "Z");
                        }
                    } else if (cCharAt == 'O') {
                        if (i6 == 1) {
                            dateTimeFormatterBuilder.e(d0.SHORT);
                        } else {
                            if (i6 != 4) {
                                j$.time.g.h("Pattern letter count must be 1 or 4: ", cCharAt);
                                return null;
                            }
                            dateTimeFormatterBuilder.e(d0.FULL);
                        }
                    } else if (cCharAt == 'X') {
                        if (i6 > 5) {
                            j$.time.g.h("Too many pattern letters: ", cCharAt);
                            return null;
                        }
                        dateTimeFormatterBuilder.appendOffset(j.f87084d[i6 + (i6 == 1 ? 0 : 1)], "Z");
                    } else if (cCharAt == 'x') {
                        if (i6 > 5) {
                            j$.time.g.h("Too many pattern letters: ", cCharAt);
                            return null;
                        }
                        if (i6 == 1) {
                            str2 = "+00";
                        } else if (i6 % 2 != 0) {
                            str2 = "+00:00";
                        }
                        dateTimeFormatterBuilder.appendOffset(j.f87084d[i6 + (i6 == 1 ? 0 : 1)], str2);
                    } else if (cCharAt != 'W') {
                        int i9 = i6;
                        if (cCharAt == 'w') {
                            if (i9 > 2) {
                                j$.time.g.h("Too many pattern letters: ", cCharAt);
                                return null;
                            }
                            dateTimeFormatterBuilder.h(new r(cCharAt, i9, i9, 2, 0));
                        } else {
                            if (cCharAt != 'Y') {
                                j$.time.g.h("Unknown pattern letter: ", cCharAt);
                                return null;
                            }
                            if (i9 == 2) {
                                dateTimeFormatterBuilder.h(new r(cCharAt, i9, i9, 2, 0));
                            } else {
                                dateTimeFormatterBuilder.h(new r(cCharAt, i9, i9, 19, 0));
                            }
                        }
                    } else {
                        if (i6 > 1) {
                            j$.time.g.h("Too many pattern letters: ", cCharAt);
                            return null;
                        }
                        int i10 = i6;
                        dateTimeFormatterBuilder.h(new r(cCharAt, i10, i10, i10, 0));
                    }
                } else if (i6 == 1) {
                    dateTimeFormatterBuilder.c(new t(d0.SHORT, true));
                } else {
                    if (i6 != 4) {
                        j$.time.g.h("Wrong number of  pattern letters: ", cCharAt);
                        return null;
                    }
                    dateTimeFormatterBuilder.c(new t(d0.FULL, true));
                }
                i4 = i5 - 1;
            } else if (cCharAt == '\'') {
                int i11 = i4 + 1;
                int i12 = i11;
                while (i12 < str.length()) {
                    if (str.charAt(i12) == '\'') {
                        int i13 = i12 + 1;
                        if (i13 < str.length() && str.charAt(i13) == '\'') {
                            i12 = i13;
                        } else {
                            if (i12 < str.length()) {
                                throw new IllegalArgumentException("Pattern ends with an incomplete string literal: ".concat(str));
                            }
                            strSubstring = str.substring(i11, i12);
                            if (strSubstring.isEmpty()) {
                                dateTimeFormatterBuilder.appendLiteral('\'');
                            } else {
                                dateTimeFormatterBuilder.d(strSubstring.replace("''", "'"));
                            }
                            i4 = i12;
                        }
                    }
                    i12++;
                }
                if (i12 < str.length()) {
                    throw new IllegalArgumentException("Pattern ends with an incomplete string literal: ".concat(str));
                }
                strSubstring = str.substring(i11, i12);
                if (strSubstring.isEmpty()) {
                    dateTimeFormatterBuilder.appendLiteral('\'');
                } else {
                    dateTimeFormatterBuilder.d(strSubstring.replace("''", "'"));
                }
                i4 = i12;
            } else if (cCharAt == '[') {
                dateTimeFormatterBuilder.k();
            } else if (cCharAt == ']') {
                if (dateTimeFormatterBuilder.f87050a.b == null) {
                    throw new IllegalArgumentException("Pattern invalid as it contains ] without previous [");
                }
                dateTimeFormatterBuilder.j();
            } else {
                if (cCharAt == '{' || cCharAt == '}' || cCharAt == '#') {
                    throw new IllegalArgumentException("Pattern includes reserved character: '" + cCharAt + "'");
                }
                dateTimeFormatterBuilder.appendLiteral(cCharAt);
            }
            i4++;
        }
        return dateTimeFormatterBuilder.toFormatter();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x027d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0314  */
    /* JADX WARN: Code duplicated, block: B:134:0x0322  */
    /* JADX WARN: Code duplicated, block: B:135:0x034d  */
    /* JADX WARN: Code duplicated, block: B:169:0x028d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0259  */
    public final b0 b(CharSequence charSequence) {
        TemporalField temporalField;
        ChronoField chronoField;
        ChronoField chronoField2;
        boolean zContainsKey;
        Map map;
        TemporalField temporalField2;
        int i2 = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        u uVar = new u(this);
        int iY = this.f87043a.y(uVar, charSequence, parsePosition.getIndex());
        if (iY < 0) {
            parsePosition.setErrorIndex(~iY);
            uVar = null;
        } else {
            parsePosition.setIndex(iY);
        }
        if (uVar != null) {
            DateTimeFormatter dateTimeFormatter = uVar.f87115a;
            if (parsePosition.getErrorIndex() < 0 && parsePosition.getIndex() >= charSequence.length()) {
                b0 b0VarC = uVar.c();
                j$.time.chrono.j jVar = uVar.c().f87061c;
                if (jVar == null && (jVar = dateTimeFormatter.f87046e) == null) {
                    jVar = j$.time.chrono.q.f87023c;
                }
                b0VarC.f87061c = jVar;
                ZoneId zoneId = b0VarC.b;
                if (zoneId == null) {
                    zoneId = dateTimeFormatter.f87047f;
                }
                b0VarC.b = zoneId;
                b0VarC.f87063e = this.f87045d;
                b0VarC.o();
                b0VarC.w(b0VarC.f87061c.K(b0VarC.f87060a, b0VarC.f87063e));
                b0VarC.s();
                if (((HashMap) b0VarC.f87060a).size() > 0) {
                    loop0: while (i2 < 50) {
                        Iterator it = ((HashMap) b0VarC.f87060a).entrySet().iterator();
                        do {
                            if (!it.hasNext()) {
                                break loop0;
                            }
                            temporalField2 = (TemporalField) ((Map.Entry) it.next()).getKey();
                            TemporalAccessor temporalAccessorC = temporalField2.C(b0VarC.f87060a, b0VarC, b0VarC.f87063e);
                            if (temporalAccessorC != null) {
                                if (temporalAccessorC instanceof ChronoZonedDateTime) {
                                    ChronoZonedDateTime chronoZonedDateTime = (ChronoZonedDateTime) temporalAccessorC;
                                    ZoneId zoneId2 = b0VarC.b;
                                    if (zoneId2 == null) {
                                        b0VarC.b = chronoZonedDateTime.getZone();
                                    } else if (!zoneId2.equals(chronoZonedDateTime.getZone())) {
                                        throw new DateTimeException("ChronoZonedDateTime must use the effective parsed zone: " + b0VarC.b);
                                    }
                                    temporalAccessorC = chronoZonedDateTime.toLocalDateTime();
                                }
                                if (temporalAccessorC instanceof ChronoLocalDateTime) {
                                    ChronoLocalDateTime chronoLocalDateTime = (ChronoLocalDateTime) temporalAccessorC;
                                    b0VarC.t(chronoLocalDateTime.toLocalTime(), j$.time.o.f87135d);
                                    b0VarC.w(chronoLocalDateTime.toLocalDate());
                                    break;
                                }
                                if (temporalAccessorC instanceof ChronoLocalDate) {
                                    b0VarC.w((ChronoLocalDate) temporalAccessorC);
                                    break;
                                }
                                if (temporalAccessorC instanceof LocalTime) {
                                    b0VarC.t((LocalTime) temporalAccessorC, j$.time.o.f87135d);
                                    break;
                                }
                                j$.time.g.a("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");
                                return null;
                            }
                        } while (((HashMap) b0VarC.f87060a).containsKey(temporalField2));
                        i2++;
                    }
                    if (i2 == 50) {
                        j$.time.g.a("One of the parsed fields has an incorrectly implemented resolve method");
                        return null;
                    }
                    if (i2 > 0) {
                        b0VarC.o();
                        b0VarC.w(b0VarC.f87061c.K(b0VarC.f87060a, b0VarC.f87063e));
                        b0VarC.s();
                    }
                }
                LocalTime localTime = b0VarC.f87065g;
                long j2 = Constants.Network.MAX_PAYLOAD_SIZE;
                if (localTime == null) {
                    Map map2 = b0VarC.f87060a;
                    ChronoField chronoField3 = ChronoField.MILLI_OF_SECOND;
                    boolean zContainsKey2 = ((HashMap) map2).containsKey(chronoField3);
                    Map map3 = b0VarC.f87060a;
                    if (zContainsKey2) {
                        long jLongValue = ((Long) ((HashMap) map3).remove(chronoField3)).longValue();
                        Map map4 = b0VarC.f87060a;
                        ChronoField chronoField4 = ChronoField.MICRO_OF_SECOND;
                        boolean zContainsKey3 = ((HashMap) map4).containsKey(chronoField4);
                        Map map5 = b0VarC.f87060a;
                        if (zContainsKey3) {
                            long jLongValue2 = (((Long) ((HashMap) map5).get(chronoField4)).longValue() % 1000) + (jLongValue * 1000);
                            b0VarC.x(chronoField3, chronoField4, Long.valueOf(jLongValue2));
                            ((HashMap) b0VarC.f87060a).remove(chronoField4);
                            ((HashMap) b0VarC.f87060a).put(ChronoField.NANO_OF_SECOND, Long.valueOf(jLongValue2 * 1000));
                        } else {
                            ((HashMap) map5).put(ChronoField.NANO_OF_SECOND, Long.valueOf(jLongValue * Constants.Network.MAX_PAYLOAD_SIZE));
                        }
                    } else {
                        ChronoField chronoField5 = ChronoField.MICRO_OF_SECOND;
                        if (((HashMap) map3).containsKey(chronoField5)) {
                            ((HashMap) b0VarC.f87060a).put(ChronoField.NANO_OF_SECOND, Long.valueOf(((Long) ((HashMap) b0VarC.f87060a).remove(chronoField5)).longValue() * 1000));
                        }
                    }
                    Map map6 = b0VarC.f87060a;
                    ChronoField chronoField6 = ChronoField.HOUR_OF_DAY;
                    Long l2 = (Long) ((HashMap) map6).get(chronoField6);
                    if (l2 != null) {
                        Map map7 = b0VarC.f87060a;
                        ChronoField chronoField7 = ChronoField.MINUTE_OF_HOUR;
                        Long l3 = (Long) ((HashMap) map7).get(chronoField7);
                        Map map8 = b0VarC.f87060a;
                        ChronoField chronoField8 = ChronoField.SECOND_OF_MINUTE;
                        Long l4 = (Long) ((HashMap) map8).get(chronoField8);
                        Map map9 = b0VarC.f87060a;
                        ChronoField chronoField9 = ChronoField.NANO_OF_SECOND;
                        Long l5 = (Long) ((HashMap) map9).get(chronoField9);
                        if ((l3 != null || (l4 == null && l5 == null)) && (l3 == null || l4 != null || l5 == null)) {
                            b0VarC.r(l2.longValue(), l3 != null ? l3.longValue() : 0L, l4 != null ? l4.longValue() : 0L, l5 != null ? l5.longValue() : 0L);
                            ((HashMap) b0VarC.f87060a).remove(chronoField6);
                            ((HashMap) b0VarC.f87060a).remove(chronoField7);
                            ((HashMap) b0VarC.f87060a).remove(chronoField8);
                            ((HashMap) b0VarC.f87060a).remove(chronoField9);
                        } else {
                            j2 = 1000000;
                        }
                    }
                    if (b0VarC.f87063e != c0.LENIENT && ((HashMap) b0VarC.f87060a).size() > 0) {
                        for (Map.Entry entry : ((HashMap) b0VarC.f87060a).entrySet()) {
                            temporalField = (TemporalField) entry.getKey();
                            if (temporalField instanceof ChronoField) {
                                chronoField = (ChronoField) temporalField;
                                if (chronoField.Q()) {
                                    chronoField.P(((Long) entry.getValue()).longValue());
                                }
                            }
                        }
                    }
                } else if (b0VarC.f87063e != c0.LENIENT) {
                    while (r0.hasNext()) {
                        temporalField = (TemporalField) entry.getKey();
                        if (temporalField instanceof ChronoField) {
                            chronoField = (ChronoField) temporalField;
                            if (chronoField.Q()) {
                                chronoField.P(((Long) entry.getValue()).longValue());
                            }
                        }
                    }
                }
                ChronoLocalDate chronoLocalDate = b0VarC.f87064f;
                if (chronoLocalDate != null) {
                    b0VarC.n(chronoLocalDate);
                }
                LocalTime localTime2 = b0VarC.f87065g;
                if (localTime2 != null) {
                    b0VarC.n(localTime2);
                    if (b0VarC.f87064f != null && ((HashMap) b0VarC.f87060a).size() > 0) {
                        b0VarC.n(b0VarC.f87064f.atTime(b0VarC.f87065g));
                    }
                }
                if (b0VarC.f87064f != null && b0VarC.f87065g != null) {
                    j$.time.o oVar = b0VarC.f87066h;
                    oVar.getClass();
                    j$.time.o oVar2 = j$.time.o.f87135d;
                    if (oVar != oVar2) {
                        b0VarC.f87064f = b0VarC.f87064f.J(b0VarC.f87066h);
                        b0VarC.f87066h = oVar2;
                    }
                }
                if (b0VarC.f87065g == null) {
                    if (((HashMap) b0VarC.f87060a).containsKey(ChronoField.INSTANT_SECONDS)) {
                        Map map10 = b0VarC.f87060a;
                        chronoField2 = ChronoField.NANO_OF_SECOND;
                        zContainsKey = ((HashMap) map10).containsKey(chronoField2);
                        map = b0VarC.f87060a;
                        if (zContainsKey) {
                            long jLongValue3 = ((Long) ((HashMap) map).get(chronoField2)).longValue();
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue3 / 1000));
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue3 / j2));
                        } else {
                            ((HashMap) map).put(chronoField2, 0L);
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MICRO_OF_SECOND, 0L);
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MILLI_OF_SECOND, 0L);
                        }
                    } else if (((HashMap) b0VarC.f87060a).containsKey(ChronoField.SECOND_OF_DAY)) {
                        Map map11 = b0VarC.f87060a;
                        chronoField2 = ChronoField.NANO_OF_SECOND;
                        zContainsKey = ((HashMap) map11).containsKey(chronoField2);
                        map = b0VarC.f87060a;
                        if (zContainsKey) {
                            long jLongValue4 = ((Long) ((HashMap) map).get(chronoField2)).longValue();
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue4 / 1000));
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue4 / j2));
                        } else {
                            ((HashMap) map).put(chronoField2, 0L);
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MICRO_OF_SECOND, 0L);
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MILLI_OF_SECOND, 0L);
                        }
                    } else if (((HashMap) b0VarC.f87060a).containsKey(ChronoField.SECOND_OF_MINUTE)) {
                        Map map12 = b0VarC.f87060a;
                        chronoField2 = ChronoField.NANO_OF_SECOND;
                        zContainsKey = ((HashMap) map12).containsKey(chronoField2);
                        map = b0VarC.f87060a;
                        if (zContainsKey) {
                            long jLongValue5 = ((Long) ((HashMap) map).get(chronoField2)).longValue();
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue5 / 1000));
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue5 / j2));
                        } else {
                            ((HashMap) map).put(chronoField2, 0L);
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MICRO_OF_SECOND, 0L);
                            ((HashMap) b0VarC.f87060a).put(ChronoField.MILLI_OF_SECOND, 0L);
                        }
                    }
                }
                if (b0VarC.f87064f != null && b0VarC.f87065g != null) {
                    Long l6 = (Long) ((HashMap) b0VarC.f87060a).get(ChronoField.OFFSET_SECONDS);
                    if (l6 != null) {
                        ((HashMap) b0VarC.f87060a).put(ChronoField.INSTANT_SECONDS, Long.valueOf(b0VarC.f87064f.atTime(b0VarC.f87065g).atZone(ZoneOffset.ofTotalSeconds(l6.intValue())).toEpochSecond()));
                        return b0VarC;
                    }
                    if (b0VarC.b != null) {
                        ((HashMap) b0VarC.f87060a).put(ChronoField.INSTANT_SECONDS, Long.valueOf(b0VarC.f87064f.atTime(b0VarC.f87065g).atZone(b0VarC.b).toEpochSecond()));
                    }
                }
                return b0VarC;
            }
        }
        String string = charSequence.length() > 64 ? charSequence.subSequence(0, 64).toString() + "..." : charSequence.toString();
        if (parsePosition.getErrorIndex() >= 0) {
            String str = "Text '" + string + "' could not be parsed at index " + parsePosition.getErrorIndex();
            parsePosition.getErrorIndex();
            throw new DateTimeParseException(str, charSequence);
        }
        String str2 = "Text '" + string + "' could not be parsed, unparsed text found at index " + parsePosition.getIndex();
        parsePosition.getIndex();
        throw new DateTimeParseException(str2, charSequence);
    }

    public String format(TemporalAccessor temporalAccessor) {
        StringBuilder sb = new StringBuilder(32);
        d dVar = this.f87043a;
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            dVar.p(new w(temporalAccessor, this), sb);
            return sb.toString();
        } catch (IOException e2) {
            throw new DateTimeException(e2.getMessage(), e2);
        }
    }

    public <T> T parse(CharSequence charSequence, TemporalQuery<T> temporalQuery) {
        Objects.requireNonNull(charSequence, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Objects.requireNonNull(temporalQuery, "query");
        try {
            return (T) b(charSequence).d(temporalQuery);
        } catch (DateTimeParseException e2) {
            throw e2;
        } catch (RuntimeException e3) {
            throw a(charSequence, e3);
        }
    }

    public final String toString() {
        String string = this.f87043a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }

    public DateTimeFormatter withZone(ZoneId zoneId) {
        if (Objects.equals(this.f87047f, zoneId)) {
            return this;
        }
        return new DateTimeFormatter(this.f87043a, this.b, this.f87044c, this.f87045d, this.f87046e, zoneId);
    }

    public TemporalAccessor parse(CharSequence charSequence) {
        Objects.requireNonNull(charSequence, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        try {
            return b(charSequence);
        } catch (DateTimeParseException e2) {
            throw e2;
        } catch (RuntimeException e3) {
            throw a(charSequence, e3);
        }
    }
}

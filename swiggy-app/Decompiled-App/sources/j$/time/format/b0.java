package j$.time.format;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.internal.MathMethodsKt;
import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements TemporalAccessor {
    public ZoneId b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j$.time.chrono.j f87061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f87062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c0 f87063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ChronoLocalDate f87064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LocalTime f87065g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f87060a = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j$.time.o f87066h = j$.time.o.f87135d;

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.f87158a) {
            return this.b;
        }
        if (temporalQuery == j$.time.temporal.n.b) {
            return this.f87061c;
        }
        if (temporalQuery == j$.time.temporal.n.f87162f) {
            ChronoLocalDate chronoLocalDate = this.f87064f;
            if (chronoLocalDate != null) {
                return LocalDate.C(chronoLocalDate);
            }
            return null;
        }
        if (temporalQuery == j$.time.temporal.n.f87163g) {
            return this.f87065g;
        }
        if (temporalQuery == j$.time.temporal.n.f87160d) {
            Long l2 = (Long) ((HashMap) this.f87060a).get(ChronoField.OFFSET_SECONDS);
            if (l2 != null) {
                return ZoneOffset.ofTotalSeconds(l2.intValue());
            }
            ZoneId zoneId = this.b;
            return zoneId instanceof ZoneOffset ? zoneId : temporalQuery.queryFrom(this);
        }
        if (temporalQuery == j$.time.temporal.n.f87161e) {
            return temporalQuery.queryFrom(this);
        }
        if (temporalQuery == j$.time.temporal.n.f87159c) {
            return null;
        }
        return temporalQuery.queryFrom(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (((HashMap) this.f87060a).containsKey(temporalField)) {
            return true;
        }
        ChronoLocalDate chronoLocalDate = this.f87064f;
        if (chronoLocalDate != null && chronoLocalDate.h(temporalField)) {
            return true;
        }
        LocalTime localTime = this.f87065g;
        if (localTime == null || !localTime.h(temporalField)) {
            return (temporalField == null || (temporalField instanceof ChronoField) || !temporalField.p(this)) ? false : true;
        }
        return true;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        Objects.requireNonNull(temporalField, "field");
        Long l2 = (Long) ((HashMap) this.f87060a).get(temporalField);
        if (l2 != null) {
            return l2.longValue();
        }
        ChronoLocalDate chronoLocalDate = this.f87064f;
        if (chronoLocalDate != null && chronoLocalDate.h(temporalField)) {
            return this.f87064f.j(temporalField);
        }
        LocalTime localTime = this.f87065g;
        if (localTime != null && localTime.h(temporalField)) {
            return this.f87065g.j(temporalField);
        }
        if (temporalField instanceof ChronoField) {
            throw new j$.time.temporal.p(j$.time.b.a("Unsupported field: ", temporalField));
        }
        return temporalField.H(this);
    }

    public final void n(TemporalAccessor temporalAccessor) {
        Iterator it = ((HashMap) this.f87060a).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            TemporalField temporalField = (TemporalField) entry.getKey();
            if (temporalAccessor.h(temporalField)) {
                try {
                    long j2 = temporalAccessor.j(temporalField);
                    long jLongValue = ((Long) entry.getValue()).longValue();
                    if (j2 != jLongValue) {
                        throw new DateTimeException("Conflict found: Field " + temporalField + " " + j2 + " differs from " + temporalField + " " + jLongValue + " derived from " + temporalAccessor);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    public final void o() {
        if (((HashMap) this.f87060a).containsKey(ChronoField.INSTANT_SECONDS)) {
            ZoneId zoneId = this.b;
            if (zoneId != null) {
                p(zoneId);
                return;
            }
            Long l2 = (Long) ((HashMap) this.f87060a).get(ChronoField.OFFSET_SECONDS);
            if (l2 != null) {
                p(ZoneOffset.ofTotalSeconds(l2.intValue()));
            }
        }
    }

    public final void p(ZoneId zoneId) {
        Map map = this.f87060a;
        ChronoField chronoField = ChronoField.INSTANT_SECONDS;
        ChronoZonedDateTime chronoZonedDateTimeL = this.f87061c.L(Instant.p(((Long) ((HashMap) map).remove(chronoField)).longValue(), 0), zoneId);
        w(chronoZonedDateTimeL.toLocalDate());
        x(chronoField, ChronoField.SECOND_OF_DAY, Long.valueOf(chronoZonedDateTimeL.toLocalTime().T()));
    }

    public final void r(long j2, long j3, long j4, long j5) {
        if (this.f87063e == c0.LENIENT) {
            long jAddExact = Math.addExact(Math.addExact(Math.addExact(Math.multiplyExact(j2, 3600000000000L), Math.multiplyExact(j3, 60000000000L)), Math.multiplyExact(j4, MathMethodsKt.NANOS_PER_SECOND)), j5);
            t(LocalTime.ofNanoOfDay(Math.floorMod(jAddExact, 86400000000000L)), j$.time.o.a(0, 0, (int) Math.floorDiv(jAddExact, 86400000000000L)));
            return;
        }
        ChronoField chronoField = ChronoField.MINUTE_OF_HOUR;
        int iA = chronoField.b.a(j3, chronoField);
        ChronoField chronoField2 = ChronoField.NANO_OF_SECOND;
        int iA2 = chronoField2.b.a(j5, chronoField2);
        if (this.f87063e == c0.SMART && j2 == 24 && iA == 0 && j4 == 0 && iA2 == 0) {
            t(LocalTime.f86966e, j$.time.o.a(0, 0, 1));
            return;
        }
        ChronoField chronoField3 = ChronoField.HOUR_OF_DAY;
        int iA3 = chronoField3.b.a(j2, chronoField3);
        ChronoField chronoField4 = ChronoField.SECOND_OF_MINUTE;
        t(LocalTime.of(iA3, iA, chronoField4.b.a(j4, chronoField4), iA2), j$.time.o.f87135d);
    }

    public final void s() {
        Map map = this.f87060a;
        ChronoField chronoField = ChronoField.CLOCK_HOUR_OF_DAY;
        if (((HashMap) map).containsKey(chronoField)) {
            long jLongValue = ((Long) ((HashMap) this.f87060a).remove(chronoField)).longValue();
            c0 c0Var = this.f87063e;
            if (c0Var == c0.STRICT || (c0Var == c0.SMART && jLongValue != 0)) {
                chronoField.P(jLongValue);
            }
            ChronoField chronoField2 = ChronoField.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            x(chronoField, chronoField2, Long.valueOf(jLongValue));
        }
        Map map2 = this.f87060a;
        ChronoField chronoField3 = ChronoField.CLOCK_HOUR_OF_AMPM;
        if (((HashMap) map2).containsKey(chronoField3)) {
            long jLongValue2 = ((Long) ((HashMap) this.f87060a).remove(chronoField3)).longValue();
            c0 c0Var2 = this.f87063e;
            if (c0Var2 == c0.STRICT || (c0Var2 == c0.SMART && jLongValue2 != 0)) {
                chronoField3.P(jLongValue2);
            }
            x(chronoField3, ChronoField.HOUR_OF_AMPM, Long.valueOf(jLongValue2 != 12 ? jLongValue2 : 0L));
        }
        Map map3 = this.f87060a;
        ChronoField chronoField4 = ChronoField.AMPM_OF_DAY;
        if (((HashMap) map3).containsKey(chronoField4)) {
            Map map4 = this.f87060a;
            ChronoField chronoField5 = ChronoField.HOUR_OF_AMPM;
            if (((HashMap) map4).containsKey(chronoField5)) {
                long jLongValue3 = ((Long) ((HashMap) this.f87060a).remove(chronoField4)).longValue();
                long jLongValue4 = ((Long) ((HashMap) this.f87060a).remove(chronoField5)).longValue();
                if (this.f87063e == c0.LENIENT) {
                    x(chronoField4, ChronoField.HOUR_OF_DAY, Long.valueOf(Math.addExact(Math.multiplyExact(jLongValue3, 12L), jLongValue4)));
                } else {
                    chronoField4.P(jLongValue3);
                    chronoField5.P(jLongValue3);
                    x(chronoField4, ChronoField.HOUR_OF_DAY, Long.valueOf((jLongValue3 * 12) + jLongValue4));
                }
            }
        }
        Map map5 = this.f87060a;
        ChronoField chronoField6 = ChronoField.NANO_OF_DAY;
        if (((HashMap) map5).containsKey(chronoField6)) {
            long jLongValue5 = ((Long) ((HashMap) this.f87060a).remove(chronoField6)).longValue();
            if (this.f87063e != c0.LENIENT) {
                chronoField6.P(jLongValue5);
            }
            x(chronoField6, ChronoField.HOUR_OF_DAY, Long.valueOf(jLongValue5 / 3600000000000L));
            x(chronoField6, ChronoField.MINUTE_OF_HOUR, Long.valueOf((jLongValue5 / 60000000000L) % 60));
            x(chronoField6, ChronoField.SECOND_OF_MINUTE, Long.valueOf((jLongValue5 / MathMethodsKt.NANOS_PER_SECOND) % 60));
            x(chronoField6, ChronoField.NANO_OF_SECOND, Long.valueOf(jLongValue5 % MathMethodsKt.NANOS_PER_SECOND));
        }
        Map map6 = this.f87060a;
        ChronoField chronoField7 = ChronoField.MICRO_OF_DAY;
        if (((HashMap) map6).containsKey(chronoField7)) {
            long jLongValue6 = ((Long) ((HashMap) this.f87060a).remove(chronoField7)).longValue();
            if (this.f87063e != c0.LENIENT) {
                chronoField7.P(jLongValue6);
            }
            x(chronoField7, ChronoField.SECOND_OF_DAY, Long.valueOf(jLongValue6 / Constants.Network.MAX_PAYLOAD_SIZE));
            x(chronoField7, ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue6 % Constants.Network.MAX_PAYLOAD_SIZE));
        }
        Map map7 = this.f87060a;
        ChronoField chronoField8 = ChronoField.MILLI_OF_DAY;
        if (((HashMap) map7).containsKey(chronoField8)) {
            long jLongValue7 = ((Long) ((HashMap) this.f87060a).remove(chronoField8)).longValue();
            if (this.f87063e != c0.LENIENT) {
                chronoField8.P(jLongValue7);
            }
            x(chronoField8, ChronoField.SECOND_OF_DAY, Long.valueOf(jLongValue7 / 1000));
            x(chronoField8, ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue7 % 1000));
        }
        Map map8 = this.f87060a;
        ChronoField chronoField9 = ChronoField.SECOND_OF_DAY;
        if (((HashMap) map8).containsKey(chronoField9)) {
            long jLongValue8 = ((Long) ((HashMap) this.f87060a).remove(chronoField9)).longValue();
            if (this.f87063e != c0.LENIENT) {
                chronoField9.P(jLongValue8);
            }
            x(chronoField9, ChronoField.HOUR_OF_DAY, Long.valueOf(jLongValue8 / 3600));
            x(chronoField9, ChronoField.MINUTE_OF_HOUR, Long.valueOf((jLongValue8 / 60) % 60));
            x(chronoField9, ChronoField.SECOND_OF_MINUTE, Long.valueOf(jLongValue8 % 60));
        }
        Map map9 = this.f87060a;
        ChronoField chronoField10 = ChronoField.MINUTE_OF_DAY;
        if (((HashMap) map9).containsKey(chronoField10)) {
            long jLongValue9 = ((Long) ((HashMap) this.f87060a).remove(chronoField10)).longValue();
            if (this.f87063e != c0.LENIENT) {
                chronoField10.P(jLongValue9);
            }
            x(chronoField10, ChronoField.HOUR_OF_DAY, Long.valueOf(jLongValue9 / 60));
            x(chronoField10, ChronoField.MINUTE_OF_HOUR, Long.valueOf(jLongValue9 % 60));
        }
        Map map10 = this.f87060a;
        ChronoField chronoField11 = ChronoField.NANO_OF_SECOND;
        if (((HashMap) map10).containsKey(chronoField11)) {
            long jLongValue10 = ((Long) ((HashMap) this.f87060a).get(chronoField11)).longValue();
            c0 c0Var3 = this.f87063e;
            c0 c0Var4 = c0.LENIENT;
            if (c0Var3 != c0Var4) {
                chronoField11.P(jLongValue10);
            }
            Map map11 = this.f87060a;
            ChronoField chronoField12 = ChronoField.MICRO_OF_SECOND;
            if (((HashMap) map11).containsKey(chronoField12)) {
                long jLongValue11 = ((Long) ((HashMap) this.f87060a).remove(chronoField12)).longValue();
                if (this.f87063e != c0Var4) {
                    chronoField12.P(jLongValue11);
                }
                jLongValue10 = (jLongValue10 % 1000) + (jLongValue11 * 1000);
                x(chronoField12, chronoField11, Long.valueOf(jLongValue10));
            }
            Map map12 = this.f87060a;
            ChronoField chronoField13 = ChronoField.MILLI_OF_SECOND;
            if (((HashMap) map12).containsKey(chronoField13)) {
                long jLongValue12 = ((Long) ((HashMap) this.f87060a).remove(chronoField13)).longValue();
                if (this.f87063e != c0Var4) {
                    chronoField13.P(jLongValue12);
                }
                x(chronoField13, chronoField11, Long.valueOf((jLongValue10 % Constants.Network.MAX_PAYLOAD_SIZE) + (jLongValue12 * Constants.Network.MAX_PAYLOAD_SIZE)));
            }
        }
        Map map13 = this.f87060a;
        ChronoField chronoField14 = ChronoField.HOUR_OF_DAY;
        if (((HashMap) map13).containsKey(chronoField14)) {
            Map map14 = this.f87060a;
            ChronoField chronoField15 = ChronoField.MINUTE_OF_HOUR;
            if (((HashMap) map14).containsKey(chronoField15)) {
                Map map15 = this.f87060a;
                ChronoField chronoField16 = ChronoField.SECOND_OF_MINUTE;
                if (((HashMap) map15).containsKey(chronoField16) && ((HashMap) this.f87060a).containsKey(chronoField11)) {
                    r(((Long) ((HashMap) this.f87060a).remove(chronoField14)).longValue(), ((Long) ((HashMap) this.f87060a).remove(chronoField15)).longValue(), ((Long) ((HashMap) this.f87060a).remove(chronoField16)).longValue(), ((Long) ((HashMap) this.f87060a).remove(chronoField11)).longValue());
                }
            }
        }
    }

    public final void t(LocalTime localTime, j$.time.o oVar) {
        LocalTime localTime2 = this.f87065g;
        if (localTime2 == null) {
            this.f87065g = localTime;
            this.f87066h = oVar;
            return;
        }
        if (!localTime2.equals(localTime)) {
            j$.time.g.f("Conflict found: Fields resolved to different times: ", this.f87065g, " ", localTime);
            return;
        }
        j$.time.o oVar2 = this.f87066h;
        oVar2.getClass();
        j$.time.o oVar3 = j$.time.o.f87135d;
        if (oVar2 == oVar3 || oVar == oVar3 || this.f87066h.equals(oVar)) {
            this.f87066h = oVar;
        } else {
            j$.time.g.f("Conflict found: Fields resolved to different excess periods: ", this.f87066h, " ", oVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(this.f87060a);
        sb.append(',');
        sb.append(this.f87061c);
        if (this.b != null) {
            sb.append(',');
            sb.append(this.b);
        }
        if (this.f87064f != null || this.f87065g != null) {
            sb.append(" resolved to ");
            ChronoLocalDate chronoLocalDate = this.f87064f;
            if (chronoLocalDate != null) {
                sb.append(chronoLocalDate);
                if (this.f87065g != null) {
                    sb.append('T');
                    sb.append(this.f87065g);
                }
            } else {
                sb.append(this.f87065g);
            }
        }
        return sb.toString();
    }

    public final void w(ChronoLocalDate chronoLocalDate) {
        ChronoLocalDate chronoLocalDate2 = this.f87064f;
        if (chronoLocalDate2 != null) {
            if (chronoLocalDate == null || chronoLocalDate2.equals(chronoLocalDate)) {
                return;
            }
            j$.time.g.f("Conflict found: Fields resolved to two different dates: ", this.f87064f, " ", chronoLocalDate);
            return;
        }
        if (chronoLocalDate != null) {
            if (this.f87061c.equals(chronoLocalDate.getChronology())) {
                this.f87064f = chronoLocalDate;
                return;
            }
            throw new DateTimeException("ChronoLocalDate must use the effective parsed chronology: " + this.f87061c);
        }
    }

    public final void x(TemporalField temporalField, ChronoField chronoField, Long l2) {
        Long l3 = (Long) ((HashMap) this.f87060a).put(chronoField, l2);
        if (l3 == null || l3.longValue() == l2.longValue()) {
            return;
        }
        throw new DateTimeException("Conflict found: " + chronoField + " " + l3 + " differs from " + chronoField + " " + l2 + " while resolving  " + temporalField);
    }
}
